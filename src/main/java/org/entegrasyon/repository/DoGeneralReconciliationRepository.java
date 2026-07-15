package org.entegrasyon.repository;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.entegrasyon.model.GunSonuYekunDTO;
import org.entegrasyon.model.MutabakatLogDTO;
import org.entegrasyon.model.request.DoGeneralReconciliationGDTO;
import org.entegrasyon.model.response.BkmReconciliationCDTO;
import org.entegrasyon.utils.BkmErrorResult;

public class DoGeneralReconciliationRepository {

    private static final Logger logger = LogManager.getLogger(DoGeneralReconciliationRepository.class);
    private final GunSonuYekunRepository gunSonuYekunRepository;
    private final MutabakatRepository mutabakatRepository;

    public DoGeneralReconciliationRepository(GunSonuYekunRepository gunSonuYekunRepository, MutabakatRepository mutabakatRepository) {
        this.gunSonuYekunRepository = gunSonuYekunRepository;
        this.mutabakatRepository = mutabakatRepository;
    }

    /**
     * Genel Mutabakat veritabanı kontrol süreçlerini yürütür.
     */
    public BkmReconciliationCDTO doGeneralReconciliation(DoGeneralReconciliationGDTO requestDTO) {
        BkmReconciliationCDTO result = new BkmReconciliationCDTO();

        // QueryParameterDTO'dan kalıtımla gelen doğru metoda (getGatewayMerchantId) bağlandı
        String tarih = requestDTO.getDate();
        String merchantId = requestDTO.getGatewayMerchantId();

        try {
            // 1. KURAL: Gün sonu saati kontrolü (Kod: 21)
            if (!mutabakatRepository.isEndOfDayReached()) {
                logger.warn("Gün sonu saati henüz gelmedi. Ara mutabakat toplamları dönülüyor. Tarih: {}", tarih);

                GunSonuYekunDTO currentTotals = gunSonuYekunRepository.getGunSonuYekun(tarih, merchantId);
                result.setMerchantTotalCount(String.valueOf(currentTotals.getMerchantTotalCount()));
                result.setMerchantTotalAmount(currentTotals.getMerchantTotalAmount().toString());

                return BkmErrorResult.bkmErrorResultControl(result, "21", "Günsonu değil");
            }

            // 2. KURAL: Mükerrer Kontrolü (Kod: 999 - Eski kod engeli)
            if (mutabakatRepository.isAlreadyReconciled(tarih, merchantId)) {
                logger.warn("Bu tarih için daha önce mutabakat onaylanmış. Tekrar yapılamaz. Tarih: {}", tarih);
                return BkmErrorResult.bkmErrorResultControl(result, "999", "Belirtmiş Olduğunuz Kriterlere Göre Mutabakat İşlemi Yapılmıştır. Tekrar Mutabakat Yapılamaz.");
            }

            // 3. ADIM: Güncel Merchant Toplamlarını Çek
            GunSonuYekunDTO merchantTotals = gunSonuYekunRepository.getGunSonuYekun(tarih, merchantId);
            result.setMerchantTotalCount(String.valueOf(merchantTotals.getMerchantTotalCount()));
            result.setMerchantTotalAmount(merchantTotals.getMerchantTotalAmount().toString());

            // 4. KURAL: Toplamların Karşılaştırılması (Kod: 1)
            if (!mutabakatRepository.compareTotals(merchantTotals, requestDTO)) {
                logger.error("Mutabakat toplamları eşleşmedi! Gateway Adet: {}, Merchant Adet: {}",
                        requestDTO.getGatewayTotalCount(), merchantTotals.getMerchantTotalCount());
                return BkmErrorResult.bkmErrorResultControl(result, "1", "Toplamlar tutmuyor");
            }

            // 5. ADIM: Her şey başarılı, Kaydet (Kod: 0)
            MutabakatLogDTO logDto = new MutabakatLogDTO();
            logDto.setGatewayMerchantId(merchantId);
            logDto.setTarih(tarih);
            logDto.setAdet(merchantTotals.getMerchantTotalCount());
            logDto.setToplam(merchantTotals.getMerchantTotalAmount());
            logDto.setOnay(true);

            mutabakatRepository.saveMutabakat(logDto);

            result = BkmErrorResult.bkmErrorResultControl(result, "0", "Başarılı");

        } catch (Exception e) {
            logger.error("Repository genel mutabakat sürecinde teknik hata oluştu!", e);
            result = BkmErrorResult.bkmErrorResultControl(result, "999", "Beklenmeyen bir hata oluştu");
        }

        return result;
    }
}