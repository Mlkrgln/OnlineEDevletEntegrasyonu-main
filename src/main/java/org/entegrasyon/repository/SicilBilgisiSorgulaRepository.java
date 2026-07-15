package org.entegrasyon.repository;

import org.entegrasyon.Enum.AdinaIslemYapilanTur;
import org.entegrasyon.Enum.Database;
import org.entegrasyon.config.DatabaseConfig;
import org.entegrasyon.dao.SicilDao;
import org.entegrasyon.dao.TahakkukDao;
import org.entegrasyon.model.request.SicilBilgisiSorgulamaGDTO;
import org.entegrasyon.model.response.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.entegrasyon.utils.*;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SicilBilgisiSorgulaRepository {

    // Log4j2 Logger Tanımı
    private static final Logger logger = LogManager.getLogger(SicilBilgisiSorgulaRepository.class);
    private final SicilDao sicilDao = new SicilDao();
    public SicilSorgulamaCDTO sicilSorgula(SicilBilgisiSorgulamaGDTO sicilKisi) {
        SicilSorgulamaCDTO result = new SicilSorgulamaCDTO();

        logger.info("Başlangıç: Sicil bilgisi sorgulama");
        // 0002 - Hatalı Parametre Kontrolü
        if (sicilKisi == null ||JAXBMapperUtil.isEmpty(sicilKisi.getTcKimlikNo()) || sicilKisi.getTcKimlikNo().trim().isEmpty()) {
            logger.warn("Hatalı parametre: TC Kimlik No eksik veya hatalı.");
            ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre: TC Kimlik No eksik veya hatalı.");
            return result;
        }

        try (Connection connection = DatabaseConfig.getConnection(Database.GENEL_TAHAKKUK)) {
            logger.info("Veritabanına bağlanılıyor.");
            // İşlem türünü doğrudan enum olarak alıyoruz (DTO metodu enum döndürüyor)
            AdinaIslemYapilanTur tur = sicilKisi.getAdinaIslemYapilanBilgileriDTO().getAdinaIslemYapilanTur();  // artık String değil enum dönüyor
            boolean isGercek = (tur == AdinaIslemYapilanTur.GERCEK);

            // 1. SicilNo sorgulama
            logger.info("Sicil numarası sorgulama için TC Kimlik No: {}", sicilKisi.getTcKimlikNo());

            String sicilNo = null;
            if (sicilKisi.getAdinaIslemYapilanBilgileriDTO().getAdinaIslemYapilanTur() == AdinaIslemYapilanTur.TUZEL) {
                String vkn = sicilKisi.getAdinaIslemYapilanBilgileriDTO()
                        .getAdinaIslemYapilanDTO()
                        .getAdinaIslemYapilanTuzelKisiBilgileri()
                        .getVergiNumarasi();
                if (vkn != null && !vkn.trim().isEmpty()) {
                    sicilNo = CheckAndSetInfo.registerVknControl(connection, vkn);
                }
            } else {
                sicilNo = CheckAndSetInfo.registerControl(connection, sicilKisi.getTcKimlikNo());
            }

            if (sicilNo == null || sicilNo.trim().isEmpty()) {
                logger.warn("Sicil numarası bulunamadı. TC Kimlik No: {}", sicilKisi.getTcKimlikNo());
                ErrorResult.errorResultControl(result, "0003", "Sonuç bulunamadı.");
                return result;
            }

            // 2. Sicil detay bilgisi sorgulama
            logger.info("Sicil detay bilgileri sorgulama için Sicil No: {}", sicilNo);
            SicilBilgisiDTO sicilDto = sicilDao.querySicilDetails(connection, sicilNo);
            if (sicilDto == null) {
                logger.warn("Sicil bilgilerine ulaşılamadı.");
                ErrorResult.errorResultControl(result, "0003", "Sonuç bulunamadı.");
                return result;
            }

            // 3. Başarılı sonuç
            logger.info("İşlem başarılı. Sicil bilgileri bulundu.");
            ErrorResult.errorResultControl(result, "0000", "İşlem Başarılı.");
            logger.info("İşlem başarıyla tamamlandı.");
            // Java 8 için:
            result.setSicilListesi(Collections.singletonList(sicilDto));

        } catch (SQLException e) {
            logger.error("Veritabanı hatası: {}", e.getMessage(), e);
            ErrorResult.errorResultControl(result, "0004", "Sistem Hatası.");
        }

        return result;
    }
}
