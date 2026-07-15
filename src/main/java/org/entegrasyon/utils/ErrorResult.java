package org.entegrasyon.utils;

import org.entegrasyon.model.response.IslemSonucDTO;

public class ErrorResult {

    /**
     * Borç sorgulama ve belediye servisleri için ortak hata kontrol mekanizması.
     * Jenerik yapısı sayesinde IslemSonucDTO'dan türeyen tüm alt sınıfları cast gerektirmeden destekler.
     * * @param <T>  IslemSonucDTO sınıfından türemiş (extends) herhangi bir response tipi
     * @param res  Belediye kodu ve sonuç alanları set edilecek olan çocuk nesne
     * @param code Servis dönüş kodu (Sonuç Kodu)
     * @param msg  Servis dönüş açıklaması (Sonuç Açıklaması)
     * @return     Parametre olarak gönderilen nesneyi kendi orijinal çocuk sınıf tipinde (T) geri döner.
     */
    public static <T extends IslemSonucDTO> T errorResultControl(T res, String code, String msg) {
        if (res == null) {
            return null;
        }

        // Ata sınıftan (IslemSonucDTO) gelen alanlar merkezi olarak doldurulur
        res.setBelediyeKodu("10188");
        res.setSonucKodu(code);
        res.setSonucAciklamasi(msg);

        // Nesne kendi orijinal çocuk tipinde (T) geri döndürülür
        return res;
    }
}