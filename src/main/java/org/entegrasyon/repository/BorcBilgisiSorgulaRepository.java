package org.entegrasyon.repository;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.entegrasyon.Enum.AdinaIslemYapilanTur;
import org.entegrasyon.Enum.Database;
import org.entegrasyon.config.DatabaseConfig;
import org.entegrasyon.dao.TahakkukDao;
import org.entegrasyon.entity.Tahakkuk;
import org.entegrasyon.model.request.BorcBilgisiSorgulamaGDTO;
import org.entegrasyon.model.response.*;
import org.entegrasyon.utils.CheckAndSetInfo;
import org.entegrasyon.utils.ErrorResult;
import org.entegrasyon.utils.GecikmeFaiziHesaplama;
import org.entegrasyon.utils.JAXBMapperUtil;


import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static com.microsoft.sqlserver.jdbc.StringUtils.isEmpty;

public class BorcBilgisiSorgulaRepository  {
    private final TahakkukDao tahakkukDao = new TahakkukDao();
    private static final Logger logger = LogManager.getLogger(BorcBilgisiSorgulaRepository.class);

    public BorcBilgisiSorgulamaCDTO borcSorgula(BorcBilgisiSorgulamaGDTO borcKisi) {
        BorcBilgisiSorgulamaCDTO result = new BorcBilgisiSorgulamaCDTO();

        if (borcKisi == null || isEmpty(borcKisi.getTcKimlikNo()) || borcKisi.getTcKimlikNo().trim().isEmpty()) {
            logger.error("Hatalı Parametre: TC Kimlik No eksik veya hatalı. Parametre: {}", borcKisi);
            ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre: TC Kimlik No eksik veya hatalı.");
            return result;
        }

        try (Connection connection = DatabaseConfig.getConnection(Database.GENEL_TAHAKKUK)) {
            logger.info("Veritabanına bağlanılıyor.");
            String sicilNo = null;
            if (borcKisi.getAdinaIslemYapilanBilgileriDTO().getAdinaIslemYapilanTur() == AdinaIslemYapilanTur.TUZEL) {
                String vkn = borcKisi.getAdinaIslemYapilanBilgileriDTO()
                        .getAdinaIslemYapilanDTO()
                        .getAdinaIslemYapilanTuzelKisiBilgileri()
                        .getVergiNumarasi();
                if (vkn != null && !vkn.trim().isEmpty()) {
                    sicilNo = CheckAndSetInfo.registerVknControl(connection, vkn);
                }
            } else {
                sicilNo = CheckAndSetInfo.registerControl(connection, borcKisi.getTcKimlikNo());
            }

            if (sicilNo == null || sicilNo.trim().isEmpty()) {
                logger.warn("Sicil numarası bulunamadı. TC Kimlik No: {}", borcKisi.getTcKimlikNo());
                ErrorResult.errorResultControl(result, "0003", "Sonuç bulunamadı.");
                return result;
            }


            List<BorcBilgisiDTO> borcListesi = getTahakkukList(connection, sicilNo);
            if (borcListesi == null || borcListesi.isEmpty()) {
                logger.warn("Borc bilgilerine ulaşılamadı. SicilNo: {}", sicilNo);
                ErrorResult.errorResultControl(result, "0003", "Sonuç bulunamadı.");
                return result;
            }

            OzetBorcBilgileriDTO ozet = new OzetBorcBilgileriDTO();
            for (BorcBilgisiDTO borc : borcListesi) {
                if (borc != null) {
                    ozet.setVadesiGecmisToplamBorcTutari(JAXBMapperUtil.safeBigDecimal(borc.getToplamVadesiGecmisBorc()));
                    ozet.setToplamGecikmeZammiTutari(JAXBMapperUtil.safeBigDecimal(borc.getToplamGecikmeZammi()));
                    ozet.setVadesiGelmemisBorcTutari(JAXBMapperUtil.safeBigDecimal(borc.getToplamVadesiGelmemisBorc()));
                    ozet.setToplamBorcTutari(JAXBMapperUtil.safeBigDecimal(borc.getToplamBorcTutar()));
                }
            }

            result.setOzetBorcBilgisi(ozet);
            result.setBorcListesi(borcListesi);
            result.setOdemeYerleri("-");
            ErrorResult.errorResultControl(result, "0000", "İşlem Başarılı.");
            logger.info("İşlem başarıyla tamamlandı.");

        } catch (SQLException e) {
            logger.error("Veritabanı hatası: {}", e.getMessage(), e);
            ErrorResult.errorResultControl(result, "0004", "Sistem Hatası.");
        }

        return result;
    }

    private List<BorcBilgisiDTO> getTahakkukList(Connection connection, String sicilNo) throws SQLException {
        List<BorcBilgisiDTO> borcListesi = new ArrayList<>();

        BigDecimal toplamVadesiGecmisBorc = BigDecimal.ZERO;
        BigDecimal toplamGecikmeZammi = BigDecimal.ZERO;
        BigDecimal toplamVadesiGelmemisBorc = BigDecimal.ZERO;
        BigDecimal toplamBorcTutar = BigDecimal.ZERO;


        List<Tahakkuk> tahakkukListesi = tahakkukDao.findBySicilNo(connection, sicilNo);
        if (tahakkukListesi == null) {
            logger.error("tahakkukListesi null döndü. SicilNo: " + sicilNo);
            return null;
        }

        for (Tahakkuk tahakkuk : tahakkukListesi) {
            BorcBilgisiDTO borc = new BorcBilgisiDTO();

            LocalDate thkTarih = tahakkuk.getThkTarih();
            LocalDate sonTarih = tahakkuk.getSonTarih();
            BigDecimal odeme = tahakkuk.getOdeme();

            if (thkTarih == null || sonTarih == null || odeme == null) {
                logger.error("Eksik veri bulundu. SicilNo: " + sicilNo +
                        ", thkTarih: " + thkTarih +
                        ", sonTarih: " + sonTarih +
                        ", odeme: " + odeme);
                continue; // veya throw new IllegalStateException(...);
            }
            borc.setSicilNo(String.valueOf(tahakkuk.getSicilNo()));
            borc.setTahakkukTarihi(JAXBMapperUtil.convertLocalDateToDate(tahakkuk.getThkTarih())); // LocalDate → Date dönüşümü
            borc.setTahakkukNo(String.valueOf(tahakkuk.getBeyan()));
            borc.setTahakkukAdi(tahakkuk.getAciklama());
            borc.setSonOdemeTarihi(JAXBMapperUtil.convertLocalDateToDate(tahakkuk.getSonTarih()));
            borc.setOdenecekTutar(tahakkuk.getOdeme());
            borc.setMsiraNo(JAXBMapperUtil.parseIntSafe(tahakkuk.getmSiraNo())); // String → int dönüşümü gerekiyorsa

            GecikmeFaiziSonucuDTO faiziSonuc = GecikmeFaiziHesaplama.hesaplaBorcGecikmeFaizi(borc);
            if (faiziSonuc != null) {
                toplamVadesiGecmisBorc = JAXBMapperUtil.safeAdd(toplamVadesiGecmisBorc, faiziSonuc.getVadesiGecmisBorcTutari());
                toplamGecikmeZammi = JAXBMapperUtil.safeAdd(toplamGecikmeZammi, faiziSonuc.getGecikmeZammiTutari());
                toplamVadesiGelmemisBorc = JAXBMapperUtil.safeAdd(toplamVadesiGelmemisBorc, faiziSonuc.getVadesiGelmemisBorcTutari());
                toplamBorcTutar = JAXBMapperUtil.safeAdd(toplamBorcTutar, faiziSonuc.getBorcTutar());
                borc.setGecikmeZammi(faiziSonuc.getGecikmeZammiTutari());

            }
            borc.setToplamBorcTutar(tahakkuk.getGenelToplam());
            borc.setToplamVadesiGelmemisBorc(toplamVadesiGelmemisBorc);
            borc.setToplamVadesiGecmisBorc(toplamVadesiGecmisBorc);
            borc.setToplamGecikmeZammi(toplamGecikmeZammi);
            borc.setToplamBorcTutar(toplamBorcTutar);

            borcListesi.add(borc);
        }

        return borcListesi.isEmpty() ? null : borcListesi;
    }
}
