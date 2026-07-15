package org.entegrasyon.repository;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.entegrasyon.Enum.AdinaIslemYapilanTur;
import org.entegrasyon.Enum.Database;
import org.entegrasyon.config.DatabaseConfig;
import org.entegrasyon.dao.TahakkukDao;
import org.entegrasyon.entity.Tahakkuk;
import org.entegrasyon.model.request.TahakkukBilgisiSorgulamaGDTO;
import org.entegrasyon.model.response.TahakkukBilgisiDTO;
import org.entegrasyon.model.response.TahakkukBilgisiSorgulamaCDTO;
import org.entegrasyon.utils.CheckAndSetInfo;
import org.entegrasyon.utils.ErrorResult;
import org.entegrasyon.utils.JAXBMapperUtil;

import java.math.BigDecimal;
import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static com.microsoft.sqlserver.jdbc.StringUtils.isEmpty;

public class TahakkukBilgisiSorgulaRepository {
    private final TahakkukDao tahakkukDao = new TahakkukDao();
    private static final Logger logger = LogManager.getLogger(TahakkukBilgisiSorgulaRepository.class);

    public TahakkukBilgisiSorgulamaCDTO tahakkukSorgula(TahakkukBilgisiSorgulamaGDTO tahakkukKisi) {
        TahakkukBilgisiSorgulamaCDTO result = new TahakkukBilgisiSorgulamaCDTO();
        if (tahakkukKisi == null || isEmpty(tahakkukKisi.getTcKimlikNo()) || tahakkukKisi.getTcKimlikNo().trim().isEmpty()) {
            logger.error("Hatalı Parametre: TC Kimlik No eksik veya hatalı. Parametre: {}", tahakkukKisi);
            ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre: TC Kimlik No eksik veya hatalı.");
            return result;
        }
        try (Connection connection = DatabaseConfig.getConnection(Database.GENEL_TAHAKKUK)) {
            logger.info("Veritabanına bağlanılıyor.");

            String sicilNo = null;
            if (tahakkukKisi.getAdinaIslemYapilanBilgileriDTO().getAdinaIslemYapilanTur() == AdinaIslemYapilanTur.TUZEL) {
                String vkn = tahakkukKisi.getAdinaIslemYapilanBilgileriDTO()
                        .getAdinaIslemYapilanDTO()
                        .getAdinaIslemYapilanTuzelKisiBilgileri()
                        .getVergiNumarasi();
                if (vkn != null && !vkn.trim().isEmpty()) {
                    sicilNo = CheckAndSetInfo.registerVknControl(connection, vkn);
                }
            } else {
                sicilNo = CheckAndSetInfo.registerControl(connection, tahakkukKisi.getTcKimlikNo());
            }

            if (sicilNo == null || sicilNo.trim().isEmpty()) {
                logger.warn("Sicil numarası bulunamadı. TC Kimlik No: {}", tahakkukKisi.getTcKimlikNo());
                ErrorResult.errorResultControl(result, "0003", "Sonuç bulunamadı.");
                return result;
            }
            List<TahakkukBilgisiDTO> tahakkukListesi = getTahakkukList(connection, sicilNo, tahakkukKisi.getTahakkukYili());
            if (tahakkukListesi == null || tahakkukListesi.isEmpty()) {
                logger.warn("Borc bilgilerine ulaşılamadı. SicilNo: {}", sicilNo);
                ErrorResult.errorResultControl(result, "0003", "Sonuç bulunamadı.");
                return result;
            }
            result.setTahakkukListesi(tahakkukListesi);
            result.setOdemeYerleri("");
            ErrorResult.errorResultControl(result, "0000", "İşlem Başarılı.");
            logger.info("İşlem başarıyla tamamlandı.");
        } catch (SQLException e) {
            logger.error("Veritabanı hatası: {}", e.getMessage(), e);
            ErrorResult.errorResultControl(result, "0004", "Sistem Hatası.");
        }
        return result;
    }

    private List<TahakkukBilgisiDTO> getTahakkukList(Connection connection, String sicilNo, BigDecimal tahakkukYil) throws SQLException {
        List<TahakkukBilgisiDTO> borcListesi = new ArrayList<>();

        BigDecimal toplamVadesiGecmisBorc = BigDecimal.ZERO;
        BigDecimal toplamGecikmeZammi = BigDecimal.ZERO;
        BigDecimal toplamVadesiGelmemisBorc = BigDecimal.ZERO;
        BigDecimal toplamBorcTutar = BigDecimal.ZERO;

        List<Tahakkuk> tahakkukListesi = tahakkukDao.findBySicilNoYil(connection, sicilNo, tahakkukYil);
        for (Tahakkuk tahakkuk : tahakkukListesi) {
            TahakkukBilgisiDTO tahakkukSet = new TahakkukBilgisiDTO();

            tahakkukSet.setSicilNo(String.valueOf(tahakkuk.getSicilNo()));
            tahakkukSet.setTahakkukTarihi(JAXBMapperUtil.convertLocalDateToDate(tahakkuk.getThkTarih())); // LocalDate → Date dönüşümü
            tahakkukSet.setTahakkukNo(String.valueOf(tahakkuk.getBeyan()));
            tahakkukSet.setTahakkukAdi(tahakkuk.getAciklama());
            tahakkukSet.setSonOdemeTarihi(JAXBMapperUtil.convertLocalDateToDate(tahakkuk.getSonTarih()));
            tahakkukSet.setYilDonem(String.valueOf(tahakkuk.getYil()));
            tahakkukSet.setTahakkukTutar(tahakkuk.getTahakkuk());
            tahakkukSet.setGecikmeZammi(tahakkuk.getFaiz());
            tahakkukSet.setToplamTutar(tahakkuk.getGenelToplam());
            tahakkukSet.setAdSoyadUnvan(tahakkuk.getAdi());
            tahakkukSet.setAdresBilgisi(tahakkuk.getAcik());
            tahakkukSet.setOdenenTutar(tahakkuk.getOdeme());
            if (tahakkukSet.getOdenenTutar() != null && tahakkukSet.getOdenenTutar().compareTo(BigDecimal.ZERO) > 0) {
                tahakkukSet.setTahakkukDurumu("ÖDENDİ");
            } else {
                tahakkukSet.setTahakkukDurumu("ÖDENMEDİ");
            }


            borcListesi.add(tahakkukSet);
        }
        return borcListesi.isEmpty() ? null : borcListesi;
    }


//    public boolean validateOwnership(Connection conn,
//                                     Integer sicilNo,
//                                     List<Integer> recordIds) throws SQLException {
//
//        String inSql = recordIds.stream()
//                .map(id -> "?")
//                .collect(Collectors.joining(","));
//
//        String sql = "SELECT COUNT(*) " +
//                "FROM Tahakkuk " +
//                "WHERE SicilNo = ? " +
//                "AND RecordId IN (" + inSql + ")";
//
//        try (PreparedStatement ps = conn.prepareStatement(sql)) {
//
//            ps.setInt(1, sicilNo);
//
//            for (int i = 0; i < recordIds.size(); i++) {
//                ps.setInt(i + 2, recordIds.get(i));
//            }
//
//            ResultSet rs = ps.executeQuery();
//
//            if (rs.next()) {
//                return rs.getInt(1) == recordIds.size();
//            }
//        }
//
//        return false;
//    }
//    public BigDecimal calculateTotal(Connection conn,
//                                     List<Integer> recordIds) throws SQLException {
//
//        String inSql = recordIds.stream()
//                .map(id -> "?")
//                .collect(Collectors.joining(","));
//
//        String sql = "SELECT SUM(Odeme) " +
//                "FROM Tahakkuk " +
//                "WHERE RecordId IN (" + inSql + ")";
//
//        try (PreparedStatement ps = conn.prepareStatement(sql)) {
//
//            for (int i = 0; i < recordIds.size(); i++) {
//                ps.setInt(i + 1, recordIds.get(i));
//            }
//
//            ResultSet rs = ps.executeQuery();
//
//            if (rs.next()) {
//                BigDecimal total = rs.getBigDecimal(1);
//                return total != null ? total : BigDecimal.ZERO;
//            }
//        }
//
//        return BigDecimal.ZERO;
//    }

}
