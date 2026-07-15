package org.entegrasyon.mapper;

import org.entegrasyon.model.request.NotifyPaymentGDTO;
import org.entegrasyon.model.response.NotifyPaymentCDTO;
import org.entegrasyon.utils.JAXBMapperUtil;
import org.entegrasyon.wsdlOdeme.v1_0.NotifyPaymentRequestMessage;
import org.entegrasyon.wsdlOdeme.v1_0.NotifyPaymentResponseMessage;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "default", uses = JAXBMapperUtil.class)
public interface NotifyPaymentMapper {

    NotifyPaymentMapper INSTANCE =
            Mappers.getMapper(NotifyPaymentMapper.class);

    /**
     * SOAP -> DTO
     */
    @Mapping(target = "gatewayMerchantId", source = "gatewayMerchantID")
    @Mapping(target = "bankCode", source = "bankCode")
    @Mapping(target = "description", source = "description")
    @Mapping(target = "orderId", source = "orderId")
    @Mapping(target = "merchantTransactionId", source = "merchantTransactionId")
    @Mapping(target = "paymentChannel", source = "paymentChannel")
    @Mapping(target = "reconciliationDate", source = "reconciliationDate")
    @Mapping(target = "paymentDate", source = "paymentDate")
    @Mapping(target = "paymentAmount", source = "paymentAmount")
    @Mapping(target = "paymentCurrency", source = "paymentCurrency")
    @Mapping(target = "surchargeAmount", source = "surchangeAmount")
    NotifyPaymentGDTO toRequestDTO(NotifyPaymentRequestMessage soap);



    /**
     * DTO -> SOAP
     */
    @Mapping(target = "notificationReferenceNumber",
            source = "notificationReferenceNumber")
    @Mapping(target = "returnCode",
            expression = "java(Integer.parseInt(dto.getReturnCode()))")
    @Mapping(target = "returnMessage",
            source = "returnMessage")
    NotifyPaymentResponseMessage toSoapResponse(NotifyPaymentCDTO dto);


    /**
     * SOAP -> DTO
     */
    @Mapping(target = "notificationReferenceNumber",
            source = "notificationReferenceNumber")
    @Mapping(target = "returnCode",
            expression = "java(String.valueOf(soap.getReturnCode()))")
    @Mapping(target = "returnMessage",
            source = "returnMessage")
    NotifyPaymentCDTO toResponseDTO(NotifyPaymentResponseMessage soap);

}