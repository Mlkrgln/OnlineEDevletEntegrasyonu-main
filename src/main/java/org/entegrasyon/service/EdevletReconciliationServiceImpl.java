package org.entegrasyon.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.entegrasyon.mapper.BkmPaymentCMapper;
import org.entegrasyon.mapper.BkmPaymentGMapper;
import org.entegrasyon.mapper.BkmReconciliationCMapper;
import org.entegrasyon.mapper.BkmReconciliationGMapper;
import org.entegrasyon.model.request.DoBankReconciliationGDTO;
import org.entegrasyon.model.request.DoGeneralReconciliationGDTO;
import org.entegrasyon.model.request.DoTransactionTypeAndBankReconciliationGDTO; // Import eklendi
import org.entegrasyon.model.request.GetPaymentsByBankAndTransactionTypeGDTO;
import org.entegrasyon.model.response.BkmPaymentListCDTO;
import org.entegrasyon.model.response.BkmReconciliationCDTO;
import org.entegrasyon.repository.DoBankReconciliationRepository;
import org.entegrasyon.repository.DoGeneralReconciliationRepository;
import org.entegrasyon.repository.DoTransactionTypeAndBankReconciliationRepository;
import org.entegrasyon.repository.GetPaymentsByBankAndTransactionTypeRepository;
import org.entegrasyon.utils.BkmErrorResult;
import org.entegrasyon.utils.JAXBMapperUtil;
import org.entegrasyon.wsdlOdeme.v1_0.*;
import org.mapstruct.factory.Mappers;

import java.util.ArrayList;

public class EdevletReconciliationServiceImpl implements EdevletReconciliationService {

    private final DoGeneralReconciliationRepository doGeneralReconciliationRepository;
    private final DoBankReconciliationRepository doBankReconciliationRepository;
    private final DoTransactionTypeAndBankReconciliationRepository doTransactionTypeAndBankReconciliationRepository;
    private final GetPaymentsByBankAndTransactionTypeRepository getPaymentsByBankAndTransactionTypeRepository;

    private final BkmReconciliationGMapper BKM_RECONCILIATION_G_MAPPER = Mappers.getMapper(BkmReconciliationGMapper.class);
    private final BkmReconciliationCMapper BKM_RECONCILIATION_C_MAPPER = Mappers.getMapper(BkmReconciliationCMapper.class);
    private static final BkmPaymentGMapper BKM_PAYMENT_G_MAPPER =
            BkmPaymentGMapper.INSTANCE;

    private static final BkmPaymentCMapper BKM_PAYMENT_C_MAPPER =
            BkmPaymentCMapper.INSTANCE;

    private static final Logger logger = LogManager.getLogger(EdevletReconciliationServiceImpl.class);

    // DÜZELTME: Constructor parametresindeki yazım hatası (doTransactionTypeAndBankReconciliationRepositor -> repository) giderildi.
    public EdevletReconciliationServiceImpl(DoGeneralReconciliationRepository doGeneralReconciliationRepository,
                                            DoBankReconciliationRepository doBankReconciliationRepository,
                                            DoTransactionTypeAndBankReconciliationRepository doTransactionTypeAndBankReconciliationRepository,GetPaymentsByBankAndTransactionTypeRepository getPaymentsByBankAndTransactionTypeRepository) {
        this.doGeneralReconciliationRepository = doGeneralReconciliationRepository;
        this.doBankReconciliationRepository = doBankReconciliationRepository;
        this.doTransactionTypeAndBankReconciliationRepository = doTransactionTypeAndBankReconciliationRepository;
        this.getPaymentsByBankAndTransactionTypeRepository = getPaymentsByBankAndTransactionTypeRepository;
    }

    @Override
    public ReconciliationResponseMessage doGeneralReconciliation(DoGeneralReconciliationRequestMessage parameters) {
        // 1. SOAP Request → GDTO Mapping
        DoGeneralReconciliationGDTO dto = JAXBMapperUtil.measure("DoGeneralReconciliation SOAP→GDTO", () ->
                BKM_RECONCILIATION_G_MAPPER.toGeneralRequestGDTO(parameters));

        BkmReconciliationCDTO internalDto = new BkmReconciliationCDTO();

        try {
            // 2. Repository Çağrısı
            internalDto = doGeneralReconciliationRepository.doGeneralReconciliation(dto);

        } catch (Exception e) {
            logger.error("DoGeneralReconciliation Sistem Hatası", e);

            // Jenerik yapıyla hata set ediliyor
            internalDto = BkmErrorResult.bkmErrorResultControl(internalDto, "999", "Beklenmeyen bir hata oluştu: " + e.getMessage());
            internalDto.setMerchantTotalCount("0");
            internalDto.setMerchantTotalAmount("0.00");
        }

        // 3. CDTO → SOAP Response Mapping
        return BKM_RECONCILIATION_C_MAPPER.toSoapResponse(internalDto);
    }

    @Override
    public ReconciliationResponseMessage doBankReconciliation(DoBankReconciliationRequestMessage parameters) {
        // 1. SOAP Request → GDTO Mapping
        DoBankReconciliationGDTO dto = JAXBMapperUtil.measure("DoBankReconciliation SOAP→GDTO", () ->
                BKM_RECONCILIATION_G_MAPPER.toBankRequestGDTO(parameters));

        BkmReconciliationCDTO internalDto = new BkmReconciliationCDTO();

        try {
            // 2. Banka Bazlı Repository Çağrısı
            internalDto = doBankReconciliationRepository.doBankReconciliation(dto);

        } catch (Exception e) {
            logger.error("DoBankReconciliation Sistem Hatası", e);

            // Jenerik yapıyla hata set ediliyor
            internalDto = BkmErrorResult.bkmErrorResultControl(internalDto, "999", "Beklenmeyen bir hata oluştu: " + e.getMessage());
            internalDto.setMerchantTotalCount("0");
            internalDto.setMerchantTotalAmount("0.00");
        }

        // 3. CDTO → SOAP Response Mapping
        return BKM_RECONCILIATION_C_MAPPER.toSoapResponse(internalDto);
    }

    @Override
    public ReconciliationResponseMessage doTransactionTypeAndBankReconciliation(DoTransactionTypeAndBankReconciliationRequestMessage parameters) {
        // DÜZELTME: İçi boş olan metot jenerik mimariye uygun olarak kodlandı.
        // 1. SOAP Request → GDTO Mapping
        DoTransactionTypeAndBankReconciliationGDTO dto = JAXBMapperUtil.measure("DoTxAndBankReconciliation SOAP→GDTO", () ->
                BKM_RECONCILIATION_G_MAPPER.toTxAndBankRequestGDTO(parameters));

        BkmReconciliationCDTO internalDto = new BkmReconciliationCDTO();

        try {
            // 2. İşlem Tipi ve Banka Bazlı Repository Çağrısı
            internalDto = doTransactionTypeAndBankReconciliationRepository.doTransactionTypeAndBankReconciliation(dto);

        } catch (Exception e) {
            logger.error("DoTransactionTypeAndBankReconciliation Sistem Hatası", e);

            // Jenerik yapıyla hata set ediliyor
            internalDto = BkmErrorResult.bkmErrorResultControl(internalDto, "999", "Beklenmeyen bir hata oluştu: " + e.getMessage());
            internalDto.setMerchantTotalCount("0");
            internalDto.setMerchantTotalAmount("0.00");
        }

        // 3. CDTO → SOAP Response Mapping
        return BKM_RECONCILIATION_C_MAPPER.toSoapResponse(internalDto);
    }

    @Override
    public PaymentsByBankAndTransactionTypeResponseMessage getPaymentsByBankAndTransactionType(
            PaymentsByBankAndTransactionTypeRequestMessage parameters) {

        // 1. SOAP Request -> GDTO Mapping
        GetPaymentsByBankAndTransactionTypeGDTO dto =
                JAXBMapperUtil.measure("GetPaymentsByBankAndTransactionType SOAP→GDTO", () ->
                        BKM_PAYMENT_G_MAPPER.toGetPaymentsByBankAndTransactionTypeGDTO(parameters));

        BkmPaymentListCDTO internalDto = new BkmPaymentListCDTO();

        try {
            // 2. Repository Çağrısı
            internalDto = getPaymentsByBankAndTransactionTypeRepository.getPaymentsList(dto);

        } catch (Exception e) {
            logger.error("GetPaymentsByBankAndTransactionType Sistem Hatası", e);

            internalDto = BkmErrorResult.bkmErrorResultControl(
                    internalDto,
                    "999",
                    "Beklenmeyen bir hata oluştu: " + e.getMessage());

            // Boş liste dön
            internalDto.setPaymentList(new ArrayList<>());
            internalDto.setPageNumber(dto.getPageNumber());
            internalDto.setTotalPageCount(0);
            internalDto.setTotalPaymentCount(0);
        }

        // 3. CDTO -> SOAP Response Mapping
        return BKM_PAYMENT_C_MAPPER.toPaymentsByBankAndTransactionTypeResponse(internalDto);
    }
}