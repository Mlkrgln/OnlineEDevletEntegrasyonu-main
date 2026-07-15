package org.entegrasyon.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.entegrasyon.mapper.GetMerchantPaymentDetailsMapper;
import org.entegrasyon.mapper.NotifyPaymentMapper;
import org.entegrasyon.mapper.PreparePaymentMapper;
import org.entegrasyon.model.request.GetMerchantPaymentDetailsGDTO;
import org.entegrasyon.model.request.NotifyPaymentGDTO;
import org.entegrasyon.model.request.PreparePaymentOrderGDTO;
import org.entegrasyon.model.response.GetMerchantPaymentDetailsCDTO;
import org.entegrasyon.model.response.NotifyPaymentCDTO;
import org.entegrasyon.model.response.PreparePaymentOrderCDTO;
import org.entegrasyon.repository.GetMerchantPaymentDetailsRepository;
import org.entegrasyon.repository.NotifyPaymentRepository;
import org.entegrasyon.repository.PreparePaymentOrderRepository;
import org.entegrasyon.utils.CheckAndSetInfo;
import org.entegrasyon.utils.JAXBMapperUtil;
import org.entegrasyon.wsdlOdeme.v1.GetMerchantPaymentDetailsCType;
import org.entegrasyon.wsdlOdeme.v1.GetMerchantPaymentDetailsGType;
import org.entegrasyon.wsdlOdeme.v1.PreparePaymentOrderCType;
import org.entegrasyon.wsdlOdeme.v1.PreparePaymentOrderGType;
import org.entegrasyon.wsdlOdeme.v1_0.NotifyPaymentRequestMessage;
import org.entegrasyon.wsdlOdeme.v1_0.NotifyPaymentResponseMessage;
import org.mapstruct.factory.Mappers;

public class EdevletPaymentServiceImpl implements EdevletPaymentService {

    private final PreparePaymentOrderRepository preparePaymentOrderRepository;
    private final NotifyPaymentRepository notifyPaymentRepository;
    private final GetMerchantPaymentDetailsRepository getMerchantPaymentDetailsRepository;

    private static final PreparePaymentMapper PREPARE_PAYMENT_MAPPER = Mappers.getMapper(PreparePaymentMapper.class);
    private static final NotifyPaymentMapper NOTIFY_PAYMENT_MAPPER = Mappers.getMapper(NotifyPaymentMapper.class);
    private static final GetMerchantPaymentDetailsMapper GET_MERCHANT_PAYMENT_DETAILS_MAPPER = Mappers.getMapper(GetMerchantPaymentDetailsMapper.class);

    private static final Logger logger = LogManager.getLogger(EdevletPaymentServiceImpl.class);

    // Constructor: TahakkukDao ve Repository dışarıdan inject ediliyor
    public EdevletPaymentServiceImpl(PreparePaymentOrderRepository preparePaymentOrderRepository, NotifyPaymentRepository  notifyPaymentRepository, GetMerchantPaymentDetailsRepository getMerchantPaymentDetailsRepository) {
        this.preparePaymentOrderRepository = preparePaymentOrderRepository;
        this.notifyPaymentRepository = notifyPaymentRepository;
        this.getMerchantPaymentDetailsRepository = getMerchantPaymentDetailsRepository;
    }

    @Override
    public PreparePaymentOrderCType preparePaymentOrder(PreparePaymentOrderGType parameters) {
        // SOAP → DTO mapping
        PreparePaymentOrderGDTO dto = JAXBMapperUtil.measure("PreparePayment SOAP→DTO", () ->
                PREPARE_PAYMENT_MAPPER.toRequestDTO(parameters));

        PreparePaymentOrderCDTO internalDto = new PreparePaymentOrderCDTO();

        try {

            // Repository çağır (DTO tipine uygun method olmalı)
            internalDto = preparePaymentOrderRepository.preparePayment(dto);

        } catch (Exception e) {
            logger.error("PreparePayment hata", e);

            internalDto.setReturnCode("9999");
            internalDto.setReturnMessage("Sistem Hatası");
        }

        // DTO → SOAP mapping
        return PREPARE_PAYMENT_MAPPER.toSoapResponse(internalDto);
    }

    @Override
    public NotifyPaymentResponseMessage notifyPayment(NotifyPaymentRequestMessage parameters) {
        NotifyPaymentGDTO dto = JAXBMapperUtil.measure("NotifyPayment SOAP→DTO", () ->
                NOTIFY_PAYMENT_MAPPER.toRequestDTO(parameters));

        NotifyPaymentCDTO internalDto = new NotifyPaymentCDTO();

        try {

            // Repository çağır (DTO tipine uygun method olmalı)
            internalDto = notifyPaymentRepository.notifyPayment(dto);

        } catch (Exception e) {
            logger.error("NotifyPayment hata", e);

            internalDto.setReturnCode("9999");
            internalDto.setReturnMessage("Sistem Hatası");
        }

        // DTO → SOAP mapping
        return NOTIFY_PAYMENT_MAPPER.toSoapResponse(internalDto);
    }

    @Override
    public GetMerchantPaymentDetailsCType getMerchantPaymentDetails(GetMerchantPaymentDetailsGType parameters) {
        GetMerchantPaymentDetailsGDTO dto = JAXBMapperUtil.measure("GetMerchantPaymentDetails SOAP→DTO", () ->
                GET_MERCHANT_PAYMENT_DETAILS_MAPPER.toRequestDTO(parameters));

        GetMerchantPaymentDetailsCDTO internalDto = new GetMerchantPaymentDetailsCDTO();

        try {
            internalDto = getMerchantPaymentDetailsRepository.getMerchantPaymentDetails(dto);
        } catch (Exception e) {
            logger.error("GetMerchantPaymentDetails hata", e);
            internalDto.setReturnCode("9999");
            internalDto.setReturnMessage("Sistem Hatası");
        }

        return GET_MERCHANT_PAYMENT_DETAILS_MAPPER.toSoapResponse(internalDto);
    }
}