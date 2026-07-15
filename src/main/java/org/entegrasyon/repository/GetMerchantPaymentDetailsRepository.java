package org.entegrasyon.repository;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.entegrasyon.Enum.Database;
import org.entegrasyon.config.DatabaseConfig;
import org.entegrasyon.dao.MerchantPaymentDao;
import org.entegrasyon.entity.BTahsilat;
import org.entegrasyon.model.MerchantPaymentResultDTO;
import org.entegrasyon.model.request.GetMerchantPaymentDetailsGDTO;
import org.entegrasyon.model.response.GetMerchantPaymentDetailsCDTO;
import org.entegrasyon.model.response.MerchantPaymentDTO;
import org.entegrasyon.utils.CheckAndSetInfo;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import static org.entegrasyon.utils.JAXBMapperUtil.isEmpty;

public class GetMerchantPaymentDetailsRepository {

    private final MerchantPaymentDao merchantPaymentDao = new MerchantPaymentDao();
    private static final Logger logger = LogManager.getLogger(GetMerchantPaymentDetailsRepository.class);

    public GetMerchantPaymentDetailsCDTO getMerchantPaymentDetails(GetMerchantPaymentDetailsGDTO requestDTO) {

        GetMerchantPaymentDetailsCDTO validation = validate(requestDTO);
        if (validation != null) {
            return validation;
        }

        try (Connection connection = DatabaseConfig.getConnection(Database.GENEL_TAHAKKUK)) {

            logger.info("Tahsilat sorgusu başladı. TCKN={}", requestDTO.getTckn());

            String sicilNo = CheckAndSetInfo.registerControl(connection, requestDTO.getTckn());

            if (sicilNo == null || sicilNo.trim().isEmpty()) {
                logger.warn("Sicil bulunamadı. TCKN={}", requestDTO.getTckn());

                return createResponse(
                        "0003",
                        "Kullanıcıya ait sicil kaydı bulunamadı.");
            }

            List<MerchantPaymentResultDTO> tahsilatlar = merchantPaymentDao.findMerchantPayments(
                    connection,
                    requestDTO.getTckn(),
                    requestDTO.getMerchantTransactionId());

            if (tahsilatlar == null || tahsilatlar.isEmpty()) {

                logger.warn("Tahsilat bulunamadı. Sicil={}", sicilNo);

                return createResponse(
                        "0003",
                        "Sorgu kriterlerine uygun tahsilat bulunamadı.");
            }

            List<MerchantPaymentDTO> dtoList =
                    mapToMerchantPaymentDTOList(tahsilatlar);

            GetMerchantPaymentDetailsCDTO response =
                    createResponse("0", "İşlem Başarılı.");

            response.setMerchantPaymentList(dtoList);

            return response;

        } catch (SQLException e) {

            logger.error("GetMerchantPaymentDetails hata oluştu.", e);

            return createResponse(
                    "0004",
                    "Sistem hatası oluştu.");
        }
    }

    /**
     * Entity (BTahsilat) listesini, e-Devlet'in beklediği 10 alanın tamamını karşılayacak
     * şekilde eksiksiz MerchantPaymentDTO listesine dönüştüren yardımcı metot.
     */


    private List<MerchantPaymentDTO> mapToMerchantPaymentDTOList(List<MerchantPaymentResultDTO> paymentList) {

        List<MerchantPaymentDTO> dtoList = new ArrayList<>();

        DateTimeFormatter paymentFormatter =
                DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");

        DateTimeFormatter reconciliationFormatter =
                DateTimeFormatter.ISO_LOCAL_DATE;

        for (MerchantPaymentResultDTO entity : paymentList) {

            MerchantPaymentDTO dto = new MerchantPaymentDTO();

            dto.setBankCode(entity.getBankCode());

            dto.setPaymentCurrency(entity.getPaymentCurrency());

            dto.setSurchangeAmount(
                    entity.getSurchargeAmount() == null
                            ? "0"
                            : entity.getSurchargeAmount().toPlainString());

            dto.setPaymentChannel(entity.getPaymentChannel());

            dto.setDescription(entity.getDescription());

            dto.setPaymentAmount(
                    entity.getPaymentAmount() == null
                            ? "0"
                            : entity.getPaymentAmount().toPlainString());

            if (entity.getPaymentDate() != null) {
                dto.setPaymentDate(
                        entity.getPaymentDate()
                                .atStartOfDay()
                                .format(paymentFormatter));
            }

            if (entity.getReconciliationDate() != null) {
                dto.setReconsillationDate(
                        entity.getReconciliationDate()
                                .format(reconciliationFormatter));
            }

            dto.setMerchantTransactionId(entity.getMerchantTransactionId());

            dto.setOrderId(entity.getOrderId());

            dtoList.add(dto);
        }

        return dtoList;
    }
    private GetMerchantPaymentDetailsCDTO createResponse(
            String returnCode,
            String returnMessage) {

        GetMerchantPaymentDetailsCDTO response =
                new GetMerchantPaymentDetailsCDTO();

        response.setReturnCode(returnCode);
        response.setReturnMessage(returnMessage);

        return response;
    }
    private GetMerchantPaymentDetailsCDTO validate(
            GetMerchantPaymentDetailsGDTO requestDTO) {

        if (requestDTO == null) {

            logger.error("Request boş.");

            return createResponse(
                    "0002",
                    "Request boş.");
        }

        if (isEmpty(requestDTO.getTckn())) {

            logger.error("TCKN boş.");

            return createResponse(
                    "0002",
                    "TCKN alanı zorunludur.");
        }

        return null;
    }
}