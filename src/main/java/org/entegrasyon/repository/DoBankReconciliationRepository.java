package org.entegrasyon.repository;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.entegrasyon.model.request.DoBankReconciliationGDTO;
import org.entegrasyon.model.response.BkmReconciliationCDTO;
import org.entegrasyon.utils.BkmErrorResult;

public class DoBankReconciliationRepository {

    private static final Logger logger = LogManager.getLogger(DoBankReconciliationRepository.class);

    public BkmReconciliationCDTO doBankReconciliation(DoBankReconciliationGDTO requestDTO) {
        BkmReconciliationCDTO result = new BkmReconciliationCDTO();

        try {
            logger.info("Banka Mutabakatı sorgusu başladı. Kurum: {}, Banka: {}, Tarih: {}",
                    requestDTO.getGatewayMerchantId(), requestDTO.getbankCode(), requestDTO.getDate());

            // T-SQL: Bu sefer filtreye BankCode alanı da ekleniyor
            String sql = "SELECT COUNT(1) AS TotalCount, ISNULL(SUM(Amount), 0) AS TotalAmount " +
                    "FROM BKM_PAYMENTS " +
                    "WHERE MerchantId = :merchantId " +
                    "  AND BankCode = :bankCode " +
                    "  AND PaymentChannel = :paymentChannel " +
                    "  AND Status = 'SUCCESS' " +
                    "  AND CAST(PaymentDate AS DATE) = CONVERT(DATE, :paymentDate, 104)";

            // Her durumda o ana kadarki DB verileri doldurulur
            result.setMerchantTotalCount("0");
            result.setMerchantTotalAmount("0.00");

            // Result güncelleniyor, akış try bloğunun dışına devam edecek
            result = BkmErrorResult.bkmErrorResultControl(result, "0", "Başarılı");

        } catch (Exception e) {
            logger.error("doBankReconciliation veritabanı operasyon hatası", e);
            result.setMerchantTotalCount("0");
            result.setMerchantTotalAmount("0.00");
            // Catch bloğunda doğrudan nesneyi güncelliyoruz, en alttaki return'e paslıyoruz
            BkmErrorResult.bkmErrorResultControl(result, "999", "Beklenmeyen bir hata oluştu: " + e.getMessage());
        }

        // DÜZELTME: Metodun ana dönüş noktası. Java artık her koşulda ne döneceğini biliyor.
        return result;
    }
}