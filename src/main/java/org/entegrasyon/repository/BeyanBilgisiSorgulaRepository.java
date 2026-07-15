package org.entegrasyon.repository;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.entegrasyon.Enum.AdinaIslemYapilanTur;
import org.entegrasyon.dao.BeyanDao;
import org.entegrasyon.model.request.BeyanBilgisiSorgulamaGDTO;
import org.entegrasyon.model.response.BeyanBilgisiDTO;
import org.entegrasyon.model.response.BeyanBilgisiSorgulamaCDTO;
import org.entegrasyon.utils.ErrorResult;
import org.entegrasyon.utils.JAXBMapperUtil;
import org.entegrasyon.utils.CheckAndSetInfo;
import org.entegrasyon.config.DatabaseConfig;
import org.entegrasyon.Enum.Database;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BeyanBilgisiSorgulaRepository {

    private static final Logger logger = LogManager.getLogger(BeyanBilgisiSorgulaRepository.class);

    private final BeyanDao beyanDao = new BeyanDao();

    public BeyanBilgisiSorgulamaCDTO beyanSorgula(BeyanBilgisiSorgulamaGDTO beyanKisi) {
        BeyanBilgisiSorgulamaCDTO result = new BeyanBilgisiSorgulamaCDTO();

        if (isInvalidRequest(beyanKisi, result)) {
            return result;
        }

        try (Connection connection = DatabaseConfig.getConnection(Database.GENEL_TAHAKKUK)) {
            logger.info("Veritabanı bağlantısı sağlandı.");

            String sicilNo = null;
            if (beyanKisi.getAdinaIslemYapilanBilgileriDTO().getAdinaIslemYapilanTur() == AdinaIslemYapilanTur.TUZEL) {
                String vkn = beyanKisi.getAdinaIslemYapilanBilgileriDTO()
                        .getAdinaIslemYapilanDTO()
                        .getAdinaIslemYapilanTuzelKisiBilgileri()
                        .getVergiNumarasi();
                if (vkn != null && !vkn.trim().isEmpty()) {
                    sicilNo = CheckAndSetInfo.registerVknControl(connection, vkn);
                }
            } else {
                sicilNo = CheckAndSetInfo.registerControl(connection, beyanKisi.getTcKimlikNo());
            }

            if (sicilNo == null || sicilNo.trim().isEmpty()) {
                logger.warn("Sicil numarası bulunamadı. TC Kimlik No: {}", beyanKisi.getTcKimlikNo());
                ErrorResult.errorResultControl(result, "0003", "Sonuç bulunamadı.");
                return result;
            }
            logger.info("Sicil numarası bulundu: {}", sicilNo);

            List<BeyanBilgisiDTO> beyanListesi = fetchBeyanListesi(connection, sicilNo);

            if (beyanListesi.isEmpty()) {
                logger.warn("Sorgulanan sicil numarasına ait beyan kaydı bulunamadı.");
                ErrorResult.errorResultControl(result, "0003", "Sonuç bulunamadı.");
                return result;
            }

            result.setBeyanListesi(beyanListesi);
            ErrorResult.errorResultControl(result, "0000", "İşlem Başarılı.");
            logger.info("İşlem başarıyla tamamlandı. Toplam {} beyan kaydı bulundu.", beyanListesi.size());

        } catch (SQLException e) {
            logger.error("Sistem hatası meydana geldi: {}", e.getMessage(), e);
            ErrorResult.errorResultControl(result, "0004", "Sistem Hatası: ");
        }

        return result;
    }

    private boolean isInvalidRequest(BeyanBilgisiSorgulamaGDTO beyanKisi, BeyanBilgisiSorgulamaCDTO result) {
        if (beyanKisi == null || JAXBMapperUtil.isEmpty(beyanKisi.getTcKimlikNo())) {
            logger.warn("Hatalı Parametre: TC Kimlik No eksik veya hatalı.");
            ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre.");
            return true;
        }
        return false;
    }

    private List<BeyanBilgisiDTO> fetchBeyanListesi(Connection connection, String sicilNo) throws SQLException {
        List<BeyanBilgisiDTO> beyanListesi = new ArrayList<>();
        beyanListesi.addAll(beyanDao.getBeyanListesi(connection, sicilNo, "ArsaBildirim"));
        beyanListesi.addAll(beyanDao.getBeyanListesi(connection, sicilNo, "BinaBildirim"));
        beyanListesi.addAll(beyanDao.getBeyanListesi(connection, sicilNo, "AraziBildirim"));

        return beyanListesi.isEmpty() ? null : beyanListesi;
    }
}
