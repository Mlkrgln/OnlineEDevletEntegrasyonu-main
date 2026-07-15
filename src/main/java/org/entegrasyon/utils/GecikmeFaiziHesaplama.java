package org.entegrasyon.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.entegrasyon.model.response.BorcBilgisiDTO;
import org.entegrasyon.model.response.GecikmeFaiziSonucuDTO;
import org.entegrasyon.repository.TFaiz1Repository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParseException;
import java.util.*;

public class GecikmeFaiziHesaplama {
    private static final Logger logger = LogManager.getLogger(GecikmeFaiziHesaplama.class);
//    private static final Map<String, Double> faizOranlari = new LinkedHashMap<>();
//
//    static {
//        faizOranlari.put("2024-05-21", 4.5);
//        faizOranlari.put("2023-11-14", 3.5);
//        faizOranlari.put("2022-07-21", 2.5);
//        faizOranlari.put("2019-12-30", 1.6);
//        faizOranlari.put("2019-10-02", 2.0);
//        faizOranlari.put("2019-07-01", 2.5);
//        faizOranlari.put("2018-09-05", 2.0);
//        faizOranlari.put("2010-10-19", 1.4);
//        faizOranlari.put("2009-11-19", 1.95);
//        faizOranlari.put("2006-04-21", 2.5);
//        faizOranlari.put("2005-03-02", 3.0);
//        faizOranlari.put("2004-01-02", 4.0);
//        faizOranlari.put("2003-11-12", 4.0);
//        faizOranlari.put("2002-01-31", 7.0);
//        faizOranlari.put("2001-03-29", 10.0);
//        faizOranlari.put("2000-12-02", 5.0);
//        faizOranlari.put("2000-01-20", 6.0);
//        faizOranlari.put("1998-07-09", 12.0);
//        faizOranlari.put("1996-02-01", 15.0);
//        faizOranlari.put("1995-08-31", 10.0);
//        faizOranlari.put("1994-03-08", 12.0);
//        faizOranlari.put("1993-12-30", 9.0);
//        faizOranlari.put("1990-01-01", 7.0);
//    }
    private static final TFaiz1Repository faizRepository = new TFaiz1Repository();
    public static GecikmeFaiziSonucuDTO hesaplaBorcGecikmeFaizi(BorcBilgisiDTO borcBilgisi) {
        GecikmeFaiziSonucuDTO result = new GecikmeFaiziSonucuDTO();
        try {
            if (borcBilgisi == null || borcBilgisi.getSonOdemeTarihi() == null || borcBilgisi.getOdenecekTutar() == null) {
                logger.warn("Borç bilgileri eksik, faiz hesaplaması yapılmayacak.");
                return result;
            }
            Map<String, Double> faizOranlari = faizRepository.getGuncelFaizOranlari();

            if (faizOranlari == null || faizOranlari.isEmpty()) {
                logger.error("Veritabanından faiz oranları yüklenemedi, hesaplama yapılamıyor!");
                return result;
            }
            Date sonOdemeTarihi = borcBilgisi.getSonOdemeTarihi();
            BigDecimal odeme = borcBilgisi.getOdenecekTutar();
            int mSiraNo = borcBilgisi.getMsiraNo();
            Date bugun = new Date();

            double faizOrani = faizOranlari.entrySet().stream()
                    .filter(entry -> {
                        Date tarih = null;
                        try {
                            tarih = JAXBMapperUtil.parseDate(entry.getKey());
                        } catch (ParseException e) {
                            throw new RuntimeException(e);
                        }
                        return tarih != null && (sonOdemeTarihi.before(tarih) || sonOdemeTarihi.equals(tarih));
                    })
                    .map(Map.Entry::getValue)
                    .findFirst()
                    .orElse(0.0);

            long farkGun = (bugun.getTime() - sonOdemeTarihi.getTime()) / (1000 * 60 * 60 * 24);
            BigDecimal faizTutar = BigDecimal.ZERO;
            BigDecimal vadesiGecmisBorcTutari = BigDecimal.ZERO;
            BigDecimal vadesiGelmemisBorcTutari = BigDecimal.ZERO;
            BigDecimal toplamGecikmeZammi = BigDecimal.ZERO;
            BigDecimal toplamBorcTutar = BigDecimal.ZERO;

            if (sonOdemeTarihi.after(bugun)) {
                vadesiGelmemisBorcTutari = odeme;
                logger.warn("Borç Yok.");
                result.setBorcDurumu("Borç Yok");
                result.setBorcTutar(new BigDecimal(0));
            } else {
                if (odeme.compareTo(BigDecimal.ZERO) > 0 && mSiraNo > 0) {
                    result.setBorcDurumu("Borç Yok");
                    result.setBorcTutar(new BigDecimal(0));
                    logger.warn("Borç Yok.");
                    return result;
                } else if (odeme.compareTo(BigDecimal.ZERO) > 0 && mSiraNo == 0) {
                    if (farkGun > 0) {
                        faizTutar = odeme.multiply(BigDecimal.valueOf(faizOrani / 100))
                                .multiply(BigDecimal.valueOf(farkGun))
                                .divide(BigDecimal.valueOf(365), 2, RoundingMode.HALF_UP);
                        vadesiGecmisBorcTutari = odeme;
                        toplamGecikmeZammi = faizTutar;
                        result.setBorcDurumu("Borçlu");
                        logger.warn("Borçlu.");
                    }
                } else if (odeme.compareTo(BigDecimal.ZERO) == 0 && mSiraNo == 0) {
                    if (farkGun > 0) {
                        faizTutar = odeme.multiply(BigDecimal.valueOf(faizOrani / 100))
                                .multiply(BigDecimal.valueOf(farkGun))
                                .divide(BigDecimal.valueOf(365), 2, RoundingMode.HALF_UP);
                        vadesiGecmisBorcTutari = odeme;
                        toplamGecikmeZammi = faizTutar;
                        result.setBorcDurumu("1");
                        logger.warn("Borçlu.");
                    }
                } else {
                    result.setBorcTutar(new BigDecimal(0));
                    result.setBorcDurumu("Borç Yok");
                    logger.warn("Borç Yok.");
                }
            }

            toplamBorcTutar = odeme.add(vadesiGecmisBorcTutari).add(toplamGecikmeZammi);

            result.setGecikmeZammiTutari(faizTutar);
            result.setVadesiGecmisBorcTutari(vadesiGecmisBorcTutari);
            result.setVadesiGelmemisBorcTutari(vadesiGelmemisBorcTutari);
            result.setBorcTutar(toplamBorcTutar);
        } catch (Exception e) {
            logger.error("Faiz hesaplama hatası: {}", e.getMessage(), e);
        }

        return result;
    }
}
