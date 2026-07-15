package org.entegrasyon.repository;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.entegrasyon.Enum.AdinaIslemYapilanTur;
import org.entegrasyon.Enum.Database;
import org.entegrasyon.config.DatabaseConfig;
import org.entegrasyon.dao.TahakkukDao;
import org.entegrasyon.dao.TahsilatDao;
import org.entegrasyon.entity.BTahsilat;
import org.entegrasyon.model.request.TahsilatBilgisiSorgulamaGDTO;
import org.entegrasyon.model.response.*;
import org.entegrasyon.utils.CheckAndSetInfo;
import org.entegrasyon.utils.ErrorResult;
import org.entegrasyon.utils.JAXBMapperUtil;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import static com.microsoft.sqlserver.jdbc.StringUtils.isEmpty;

public class TahsilatBilgisiSorgulaRepository {

    private final TahsilatDao tahsilatDao= new TahsilatDao();
    private final TahakkukDao tahakkukDao = new TahakkukDao();
    private static final Logger logger = LogManager.getLogger(TahsilatBilgisiSorgulaRepository.class);
    public TahsilatBilgisiSorgulamaCDTO tahsilatSorgula(TahsilatBilgisiSorgulamaGDTO tahsilatKisi){
        TahsilatBilgisiSorgulamaCDTO result = new TahsilatBilgisiSorgulamaCDTO();
        if (tahsilatKisi == null || isEmpty(tahsilatKisi.getTcKimlikNo()) || tahsilatKisi.getTcKimlikNo().trim().isEmpty()) {
            logger.error("Hatalı Parametre: TC Kimlik No eksik veya hatalı. Parametre: {}", tahsilatKisi);
            ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre: TC Kimlik No eksik veya hatalı.");
            return result;
        }
        try (Connection connection = DatabaseConfig.getConnection(Database.GENEL_TAHAKKUK)) {
            logger.info("Veritabanına bağlanılıyor.");

            String sicilNo = null;
            if (tahsilatKisi.getAdinaIslemYapilanBilgileriDTO().getAdinaIslemYapilanTur() == AdinaIslemYapilanTur.TUZEL) {
                String vkn = tahsilatKisi.getAdinaIslemYapilanBilgileriDTO()
                        .getAdinaIslemYapilanDTO()
                        .getAdinaIslemYapilanTuzelKisiBilgileri()
                        .getVergiNumarasi();
                if (vkn != null && !vkn.trim().isEmpty()) {
                    sicilNo = CheckAndSetInfo.registerVknControl(connection, vkn);
                }
            } else {
                sicilNo = CheckAndSetInfo.registerControl(connection, tahsilatKisi.getTcKimlikNo());
            }

            if (sicilNo == null || sicilNo.trim().isEmpty()) {
                logger.warn("Sicil numarası bulunamadı. TC Kimlik No: {}", tahsilatKisi.getTcKimlikNo());
                ErrorResult.errorResultControl(result, "0003", "Sonuç bulunamadı.");
                return result;
            }
            List<TahsilatBilgisiDTO> tahsilatListesi = getTahsilatList(connection, sicilNo ,tahsilatKisi.getTahsilatYili());
            if (tahsilatListesi == null || tahsilatListesi.isEmpty()) {
                logger.warn("Borc bilgilerine ulaşılamadı. SicilNo: {}", sicilNo);
                ErrorResult.errorResultControl(result, "0003", "Sonuç bulunamadı.");
                return result;
            }
            result.setTahsilatListesi(tahsilatListesi);
            ErrorResult.errorResultControl(result, "0000", "İşlem Başarılı.");
        } catch (SQLException e) {
            logger.error("Veritabanı hatası: {}", e.getMessage(), e);
            ErrorResult.errorResultControl(result, "0004", "Sistem Hatası.");
        }
        return result;
    }

    private List<TahsilatBilgisiDTO> getTahsilatList(Connection connection, String sicilNo , BigDecimal tahsilatYil) throws SQLException {
        List<TahsilatBilgisiDTO> tahsilatBilgiList = new ArrayList<>();

        BigDecimal toplamGecikmeZammi = BigDecimal.ZERO;

        List<BTahsilat> tahsilatListesi = tahsilatDao.findBySicilNoYil(connection, sicilNo, tahsilatYil);
        for (BTahsilat bTahsilat : tahsilatListesi) {
            TahsilatBilgisiDTO tahsil = new TahsilatBilgisiDTO();

            tahsil.setSicilNo(String.valueOf(bTahsilat.getSicilNo()));
            tahsil.setAdSoyadUnvan(bTahsilat.getAdi());
            tahsil.setTahsilatTarihi(JAXBMapperUtil.convertLocalDateToDate(bTahsilat.getTarih()));
            tahsil.setTahsilatNo(String.valueOf(bTahsilat.getBeyan()));
            tahsil.setTahakkukAdi(bTahsilat.getAcik());
            tahsil.setTahsilatTutar(bTahsilat.getTahsilat());
            tahsil.setGecikmeZammi(bTahsilat.getG_Faiz());
            tahsil.setMakbuzBilgisi(bTahsilat.getmSiraNo() + "-" + bTahsilat.getmSeriNo());
            tahsil.setYilDonem(bTahsilat.getDonem());
            tahsil.setTahakkukTutar(bTahsilat.getTahsilat());
            tahsil.setDekontIndirilebilirMi(false);

            tahsilatBilgiList.add(tahsil);
        }
        return  tahsilatBilgiList.isEmpty() ? null : tahsilatBilgiList;
    }
}
