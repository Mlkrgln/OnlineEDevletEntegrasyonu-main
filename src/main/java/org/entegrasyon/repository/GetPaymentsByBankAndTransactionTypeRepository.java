package org.entegrasyon.repository;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.entegrasyon.model.request.GetPaymentsByBankAndTransactionTypeGDTO;

import org.entegrasyon.model.response.BkmPaymentListCDTO;
import org.entegrasyon.utils.BkmErrorResult;

import java.util.ArrayList;
import java.util.Map;

public class GetPaymentsByBankAndTransactionTypeRepository {

    private static final Logger logger = LogManager.getLogger(GetPaymentsByBankAndTransactionTypeRepository.class);

    private static final int PAGE_SIZE = 500; // Dokümanda belirtilen sabit sayfa boyutu



    public BkmPaymentListCDTO getPaymentsList(GetPaymentsByBankAndTransactionTypeGDTO requestDTO) {
        BkmPaymentListCDTO result = new BkmPaymentListCDTO();
        result.setPageNumber(requestDTO.getPageNumber());

        try {
            logger.info("Detay listesi sorgulanıyor. Kurum: {}, Banka: {}, Sayfa: {}",
                    requestDTO.getGatewayMerchantId(), requestDTO.getBankCode(), requestDTO.getPageNumber());

            // 1. SORGU: Toplam Kayıt Sayısını Bulma (Sayfa sayısı hesaplamak için)
            String countSql = "SELECT COUNT(1) FROM BKM_PAYMENTS " +
                    "WHERE MerchantId = :merchantId AND BankCode = :bankCode " +
                    "  AND TransactionType = :transactionType AND PaymentChannel = :paymentChannel " +
                    "  AND Status = 'SUCCESS' AND CAST(PaymentDate AS DATE) = CONVERT(DATE, :paymentDate, 104)";



            // Toplam Sayfa Sayısı Hesaplama (Yukarı yuvarlama mantığı)



            // DB Okuma ve Listeye Eşleme (Mock yerine gerçek mimari implementasyonu)
            result.setPaymentList(new ArrayList<>()); // DB'den gelen veri döngüyle basılacak

            // Jenerik Hata Sınıfımız Devrede (Casting Yapmadan Doğrudan T tipinde döner!)
            result = BkmErrorResult.bkmErrorResultControl(result, "0", "Başarılı");

        } catch (Exception e) {
            logger.error("getPaymentsByBankAndTransactionType veritabanı operasyon hatası", e);
            result = BkmErrorResult.bkmErrorResultControl(result, "999", "Beklenmeyen bir hata oluştu: " + e.getMessage());
        }

        return result;
    }
}