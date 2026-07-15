package org.entegrasyon.utils;

import org.entegrasyon.model.response.BkmIslemSonucDTO;

public class BkmErrorResult {

    /**
     * BKM Entegrasyonu için hata, uyarı ve başarı durum kodlarını merkezi yönetir.
     * * @param <T>  BkmIslemSonucDTO sınıfından türemiş (extends) herhangi bir DTO tipi
     * @param res  Hata kodları set edilecek olan çocuk DTO nesnesi (Örn: BkmReconciliationCDTO)
     * @param code Dokümandaki durum kodu (Örn: "0", "1", "21", "999")
     * @param msg  Arayüze/Kullanıcıya dönülecek açıklama mesajı
     * @return     Parametre olarak girilen çocuk DTO nesnesini kendi orijinal tipinde geri döner.
     */
    public static <T extends BkmIslemSonucDTO> T bkmErrorResultControl(T res, String code, String msg) {
        if (res == null) {
            return null;
        }

        res.setReturnCode(code);
        res.setReturnMessage(msg);

        return res;
    }
}