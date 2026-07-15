package org.entegrasyon.repository;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.entegrasyon.model.request.DoTransactionTypeAndBankReconciliationGDTO;
import org.entegrasyon.model.response.BkmReconciliationCDTO;
import org.entegrasyon.utils.BkmErrorResult;
import java.math.BigDecimal;
import java.util.Map;

public class DoTransactionTypeAndBankReconciliationRepository {

    private static final Logger logger = LogManager.getLogger(DoTransactionTypeAndBankReconciliationRepository.class);


    public BkmReconciliationCDTO doTransactionTypeAndBankReconciliation(DoTransactionTypeAndBankReconciliationGDTO requestDTO) {
        BkmReconciliationCDTO result = new BkmReconciliationCDTO();

        try {
            logger.info("İşlem Tipi ve Banka Mutabakatı başladı. Kurum: {}, Banka: {}, Tip: {}, Tarih: {}",
                    requestDTO.getGatewayMerchantId(), requestDTO.getBankCode(), requestDTO.getTransactionType(), requestDTO.getDate());

            // T-SQL: Filtreye TransactionType ve BankCode alanları eklendi
            String sql = "SELECT COUNT(1) AS TotalCount, ISNULL(SUM(Amount), 0) AS TotalAmount " +
                    "FROM BKM_PAYMENTS " +
                    "WHERE MerchantId = :merchantId " +
                    "  AND BankCode = :bankCode " +
                    "  AND TransactionType = :transactionType " + // İşlem Tipi Filtresi
                    "  AND PaymentChannel = :paymentChannel " +
                    "  AND Status = 'SUCCESS' " +
                    "  AND CAST(PaymentDate AS DATE) = CONVERT(DATE, :paymentDate, 104)";



            // DB Sorgusu Çalıştırılıyor (Eğer projede jdbcTemplate entegrasyonu tamamlandıysa aktif edebilirsin)
            // Map<String, Object> queryResult = jdbcTemplate.queryForMap(sql, params);
            // long dbTotalCount = ((Number) queryResult.get("TotalCount")).longValue();
            // BigDecimal dbTotalAmount = (BigDecimal) queryResult.get("TotalAmount");

            // Şimdilik test amaçlı mock verilerle besliyoruz
            long dbTotalCount = 0L;
            BigDecimal dbTotalAmount = BigDecimal.ZERO;

            result.setMerchantTotalCount(String.valueOf(dbTotalCount));
            result.setMerchantTotalAmount(dbTotalAmount.toPlainString());

            long incomingCount = Long.parseLong(requestDTO.getGatewayTotalCount());
            BigDecimal incomingAmount = new BigDecimal(requestDTO.getGatewayTotalAmount());

            // İş Kuralları Kontrolü
            boolean isGunSonuGeldi = true;
            if (!isGunSonuGeldi) {
                BkmErrorResult.bkmErrorResultControl(result, "21", "Günsonu değil");
            } else if (incomingCount == dbTotalCount && incomingAmount.compareTo(dbTotalAmount) == 0) {
                BkmErrorResult.bkmErrorResultControl(result, "0", "Başarılı");
            } else {
                BkmErrorResult.bkmErrorResultControl(result, "1", "Toplamlar tutmuyor");
            }

        } catch (Exception e) {
            logger.error("doTransactionTypeAndBankReconciliation veritabanı operasyon hatası", e);
            result.setMerchantTotalCount("0");
            result.setMerchantTotalAmount("0.00");
            BkmErrorResult.bkmErrorResultControl(result, "999", "Beklenmeyen bir hata oluştu: " + e.getMessage());
        }

        // 1. Yol standardına uygun tek çıkış kapısı
        return result;
    }
}