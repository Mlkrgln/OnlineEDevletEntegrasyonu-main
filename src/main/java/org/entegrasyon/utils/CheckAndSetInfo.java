package org.entegrasyon.utils;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.entegrasyon.Enum.AdinaIslemYapilanTur;
import org.entegrasyon.Enum.Database;
import org.entegrasyon.config.DatabaseConfig;
import org.entegrasyon.model.request.*;
import org.entegrasyon.model.response.IslemSonucDTO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.concurrent.TimeUnit;

public class CheckAndSetInfo {
    private static final Logger logger = LogManager.getLogger(CheckAndSetInfo.class);

    public static boolean PersonelInfoCheck(Object dto, IslemSonucDTO result) {
        if (dto instanceof BeyanBilgisiSorgulamaGDTO) {
            BeyanBilgisiSorgulamaGDTO beyanDto = (BeyanBilgisiSorgulamaGDTO) dto;

            if (beyanDto == null || beyanDto.getTcKimlikNo() == null || beyanDto.getTcKimlikNo().isEmpty()) {
                ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre.");
                return false;
            }

            if (beyanDto.getAdinaIslemYapilanBilgileriDTO() == null) {
                ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre.");
                return false;
            }

            AdinaIslemYapilanTur islemTuru = beyanDto.getAdinaIslemYapilanBilgileriDTO().getAdinaIslemYapilanTur();
            if (islemTuru == null || islemTuru.toString().isEmpty()) {
                ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre.");
                return false;
            }

            if (AdinaIslemYapilanTur.GERCEK.equals(islemTuru)) {
                if (beyanDto.getTcKimlikNo().isEmpty()) {
                    ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre.");
                    return false;
                }
            } else if (AdinaIslemYapilanTur.TUZEL.equals(islemTuru)) {
                if (beyanDto.getTcKimlikNo().isEmpty()) {
                    ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre.");
                    return false;
                }
                else if(beyanDto.getAdinaIslemYapilanBilgileriDTO().getAdinaIslemYapilanDTO().getAdinaIslemYapilanTuzelKisiBilgileri().getVergiNumarasi().isEmpty()){
                    ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre.");
                    return false;
                }
            } else {
                ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre. ");
                return false;
            }
        }

        else if (dto instanceof SicilBilgisiSorgulamaGDTO) {
            SicilBilgisiSorgulamaGDTO sicilDto = (SicilBilgisiSorgulamaGDTO) dto;

            if (sicilDto == null || sicilDto.getTcKimlikNo() == null || sicilDto.getTcKimlikNo().isEmpty()) {
                ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre.");
                return false;
            }

            if (sicilDto.getAdinaIslemYapilanBilgileriDTO() == null) {
                ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre.");
                return false;
            }

            AdinaIslemYapilanTur islemTuru = sicilDto.getAdinaIslemYapilanBilgileriDTO().getAdinaIslemYapilanTur();
            if (islemTuru == null || islemTuru.toString().isEmpty()) {
                ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre.");
                return false;
            }

            if (AdinaIslemYapilanTur.GERCEK.equals(islemTuru)) {
                if (sicilDto.getTcKimlikNo().isEmpty()) {
                    ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre.");
                    return false;
                }
            } else if (AdinaIslemYapilanTur.TUZEL.equals(islemTuru)) {
                if (sicilDto.getTcKimlikNo().isEmpty()) {
                    ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre.");
                    return false;
                }
                else if(sicilDto.getAdinaIslemYapilanBilgileriDTO().getAdinaIslemYapilanDTO().getAdinaIslemYapilanTuzelKisiBilgileri().getVergiNumarasi().isEmpty()){
                    ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre.");
                    return false;
                }
            } else {
                ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre. ");
                return false;
            }
        }

        else if (dto instanceof BorcBilgisiSorgulamaGDTO) {
            BorcBilgisiSorgulamaGDTO borcDto = (BorcBilgisiSorgulamaGDTO) dto;

            if (borcDto == null || borcDto.getTcKimlikNo() == null || borcDto.getTcKimlikNo().isEmpty()) {
                ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre.");
                return false;
            }

            if (borcDto.getAdinaIslemYapilanBilgileriDTO() == null) {
                ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre.");
                return false;
            }

            AdinaIslemYapilanTur islemTuru = borcDto.getAdinaIslemYapilanBilgileriDTO().getAdinaIslemYapilanTur();
            if (islemTuru == null || islemTuru.toString().isEmpty()) {
                ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre.");
                return false;
            }

            if (AdinaIslemYapilanTur.GERCEK.equals(islemTuru)) {
                if (borcDto.getTcKimlikNo().isEmpty()) {
                    ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre.");
                    return false;
                }
            } else if (AdinaIslemYapilanTur.TUZEL.equals(islemTuru)) {
                if (borcDto.getTcKimlikNo().isEmpty()) {
                    ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre");
                    return false;
                } else if(borcDto.getAdinaIslemYapilanBilgileriDTO().getAdinaIslemYapilanDTO().getAdinaIslemYapilanTuzelKisiBilgileri().getVergiNumarasi().isEmpty()){
                    ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre.");
                    return false;
                }
            } else {
                ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre");
                return false;
            }


        }
        else if (dto instanceof TahakkukBilgisiSorgulamaGDTO) {
            TahakkukBilgisiSorgulamaGDTO tahakkukDto = (TahakkukBilgisiSorgulamaGDTO) dto;

            if (tahakkukDto == null || tahakkukDto.getTcKimlikNo() == null || tahakkukDto.getTcKimlikNo().isEmpty()) {
                ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre.");
                return false;
            }

            if (tahakkukDto.getAdinaIslemYapilanBilgileriDTO() == null) {
                ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre.");
                return false;
            }

            AdinaIslemYapilanTur islemTuru = tahakkukDto.getAdinaIslemYapilanBilgileriDTO().getAdinaIslemYapilanTur();
            if (islemTuru == null || islemTuru.toString().isEmpty()) {
                ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre.");
                return false;
            }

            if (AdinaIslemYapilanTur.GERCEK.equals(islemTuru)) {
                if (tahakkukDto.getTcKimlikNo().isEmpty()) {
                    ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre.");
                    return false;
                }
            } else if (AdinaIslemYapilanTur.TUZEL.equals(islemTuru)) {
                if (tahakkukDto.getTcKimlikNo().isEmpty()) {
                    ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre");
                    return false;
                } else if(tahakkukDto.getAdinaIslemYapilanBilgileriDTO().getAdinaIslemYapilanDTO().getAdinaIslemYapilanTuzelKisiBilgileri().getVergiNumarasi().isEmpty()){
                    ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre.");
                    return false;
                }
            } else {
                ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre");
                return false;
            }
            }
        else if (dto instanceof TahsilatBilgisiSorgulamaGDTO) {
            TahsilatBilgisiSorgulamaGDTO tahsilatDto = (TahsilatBilgisiSorgulamaGDTO) dto;

            if (tahsilatDto == null || tahsilatDto.getTcKimlikNo() == null || tahsilatDto.getTcKimlikNo().isEmpty()) {
                ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre.");
                return false;
            }

            if (tahsilatDto.getAdinaIslemYapilanBilgileriDTO() == null) {
                ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre.");
                return false;
            }

            AdinaIslemYapilanTur islemTuru = tahsilatDto.getAdinaIslemYapilanBilgileriDTO().getAdinaIslemYapilanTur();
            if (islemTuru == null || islemTuru.toString().isEmpty()) {
                ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre.");
                return false;
            }

            if (AdinaIslemYapilanTur.GERCEK.equals(islemTuru)) {
                if (tahsilatDto.getTcKimlikNo().isEmpty()) {
                    ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre.");
                    return false;
                }
            } else if (AdinaIslemYapilanTur.TUZEL.equals(islemTuru)) {
                if (tahsilatDto.getTcKimlikNo().isEmpty()) {
                    ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre");
                    return false;
                } else if(tahsilatDto.getAdinaIslemYapilanBilgileriDTO().getAdinaIslemYapilanDTO().getAdinaIslemYapilanTuzelKisiBilgileri().getVergiNumarasi().isEmpty()){
                    ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre.");
                    return false;
                }
            } else {
                ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre");
                return false;
            }
        }
        else {
            ErrorResult.errorResultControl(result, "0002", "Hatalı Parametre ");
            return false;
        }

        return true;
    }

    // Caffeine cache: Kullanıcı doğrulama sonuçlarını tutar
    private static final Cache<String, Boolean> userAuthCache = Caffeine.newBuilder()
            .expireAfterWrite(15, TimeUnit.MINUTES)
            .maximumSize(1000)
            .build();

    // Kullanıcı doğrulama metodu (cache'li)
    public static boolean isValidUser(String belediyeKodu, String kullaniciAdi, String sifre) {
        String cacheKey = belediyeKodu.trim() + ":" + kullaniciAdi.trim() + ":" + sifre.trim();

        // Cache kontrolü
        Boolean cachedResult = userAuthCache.getIfPresent(cacheKey);
        if (cachedResult != null) {
            logger.debug("Cache'den doğrulama sonucu döndü: {}", cachedResult);
            return cachedResult;
        }

        String sql = "SELECT COUNT(*) FROM [SysData].[dbo].[Sistem] WHERE EdevletUser = ? " +
                "AND EdevletPassword = ? AND EdevletBelediyeKod = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            logger.info("Bağlantı başarılı: {}", conn.getCatalog());
            stmt.setString(1, kullaniciAdi.trim());
            stmt.setString(2, sifre.trim());
            stmt.setString(3, belediyeKodu.trim());

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    boolean result = rs.getInt(1) > 0;
                    logger.info("Kullanıcı doğrulama sonucu (DB): {}", result);

                    // Cache'e yaz
                    userAuthCache.put(cacheKey, result);

                    return result;
                }
            }

        } catch (SQLException e) {
            logger.debug("kullaniciAdi: {}, sifre: {}, belediyeKodu: {}", kullaniciAdi, sifre, belediyeKodu);
            logger.error("Veritabanı hatası: {}", e.getMessage(), e);
        }

        logger.debug("kullaniciAdi: {}, sifre: {}, belediyeKodu: {}", kullaniciAdi, sifre, belediyeKodu);
        return false;
    }

    // Bağlantı alma
    private static Connection getConnection() throws SQLException {
        return DatabaseConfig.getConnection(Database.AVANTGARDE_IQ);
    }

    // Genel SQL sorgusu çalıştırma metodu
    public static ResultSet executeQuery(String query, String... params) throws SQLException {
        Connection conn = getConnection();
        PreparedStatement stmt = conn.prepareStatement(query);

        for (int i = 0; i < params.length; i++) {
            stmt.setString(i + 1, params[i]);
        }

        return stmt.executeQuery(); // Kullanan yerde kapatılmalı
    }

    public static String registerControl(Connection connection, String kimlikNo) {

        logger.debug("registerControl metodu başlatıldı. TC Kimlik No: {}", kimlikNo);
        IslemSonucDTO res = new IslemSonucDTO();
        if (kimlikNo == null || kimlikNo.trim().isEmpty()) {
            ErrorResult.errorResultControl(res, "0002", "Hatalı Parametre ");
            return null;
        }

        String query = "SELECT s.SicilNo FROM [GenelTahakkuk].[dbo].[Sicil] s " +
                "JOIN [GenelTahakkuk].[dbo].[TAbone] a ON s.TC_Kimlik = a.TC " +
                "WHERE s.TC_Kimlik = ?";

        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, kimlikNo);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    String sicilNo = rs.getString("SicilNo");
                    logger.debug("Sicil numarası bulundu: {}", sicilNo);
                    ErrorResult.errorResultControl(res, "0000", "İşlem Başarılı");
                    return sicilNo;
                } else {
                    ErrorResult.errorResultControl(res, "0003", "Sonuç bulunamadı");
                }
            }
        } catch (Exception e) {
            logger.error("Veritabanı sorgusu sırasında sistem hatası oluştu.", e);
            ErrorResult.errorResultControl(res, "0004", "Sistem Hatası");
        }

        return null;
    }
    public static String registerVknControl(Connection connection, String vnkNo) {

        logger.debug("registerVknControl metodu başlatıldı. Vergi Kimlik No: {}", vnkNo);
        IslemSonucDTO res = new IslemSonucDTO();
        if (vnkNo == null || vnkNo.trim().isEmpty()) {
            ErrorResult.errorResultControl(res, "0002", "Hatalı Parametre");
            return null;
        }

        String query = "SELECT s.SicilNo FROM [GenelTahakkuk].[dbo].[Sicil] s " +
                "JOIN [GenelTahakkuk].[dbo].[TAbone] a ON s.TC_Kimlik = a.TC " +
                "WHERE s.Vergi_No = ?";

        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, vnkNo);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    String sicilNo = rs.getString("SicilNo");
                    logger.debug("VknNo numarası bulundu: {}", sicilNo);
                    ErrorResult.errorResultControl(res, "0000", "İşlem Başarılı");
                    return sicilNo;
                } else {
                    ErrorResult.errorResultControl(res, "0003", "Sonuç bulunamadı");
                }
            }
        } catch (Exception e) {
            logger.error("Veritabanı sorgusu sırasında sistem hatası oluştu.", e);
            ErrorResult.errorResultControl(res, "0004", "Sistem Hatası");
        }

        return null;
    }
    public static String validateAndGetTcKimlikNo(SicilBilgisiSorgulamaGDTO sicilDto) {
        return validateAndGetTcKimlikNoForSicil(sicilDto);
    }

    public static String validateAndGetTcKimlikNo(BorcBilgisiSorgulamaGDTO borcDto) {
        return validateAndGetTcKimlikNoForBorc(borcDto);
    }

    public static String validateAndGetTcKimlikNo(BeyanBilgisiSorgulamaGDTO beyanDto) {
        return validateAndGetTcKimlikNoForBeyan(beyanDto);
    }

    // Sicil DTO için doğrulama
    private static String validateAndGetTcKimlikNoForSicil(SicilBilgisiSorgulamaGDTO dto) {
        AdinaIslemYapilanTur islemTuru = dto.getAdinaIslemYapilanBilgileriDTO().getAdinaIslemYapilanTur();
        if (AdinaIslemYapilanTur.GERCEK.equals(islemTuru)) {
            AdinaIslemYapilanGercekKisiBilgileriDTO gercekKisi =
                    dto.getAdinaIslemYapilanBilgileriDTO().getAdinaIslemYapilanDTO().getAdinaIslemYapilanGercekKisiBilgileri();
            if (gercekKisi == null || gercekKisi.getAdinaIslemYapilanTCKimlikNo() == null) {
                throw new IllegalArgumentException("Gerçek Kişi Bilgileri eksik!");
            }
            return gercekKisi.getAdinaIslemYapilanTCKimlikNo();
        } else if (AdinaIslemYapilanTur.TUZEL.equals(islemTuru)) {
            AdinaIslemYapilanTuzelKisiBilgileriDTO tuzelKisi =
                    dto.getAdinaIslemYapilanBilgileriDTO().getAdinaIslemYapilanDTO().getAdinaIslemYapilanTuzelKisiBilgileri();
            if (tuzelKisi == null || tuzelKisi.getSicilNumarasi() == null) {
                throw new IllegalArgumentException("Tüzel Kişi Bilgileri eksik!");
            }
            return tuzelKisi.getSicilNumarasi();
        } else {
            throw new IllegalArgumentException("Geçersiz Adına İşlem Yapılan Türü: " + islemTuru);
        }
    }

    // Borç DTO için doğrulama
    private static String validateAndGetTcKimlikNoForBorc(BorcBilgisiSorgulamaGDTO dto) {
        AdinaIslemYapilanTur islemTuru = dto.getAdinaIslemYapilanBilgileriDTO().getAdinaIslemYapilanTur();
        if (AdinaIslemYapilanTur.GERCEK.equals(islemTuru)) {
            AdinaIslemYapilanGercekKisiBilgileriDTO gercekKisi =
                    dto.getAdinaIslemYapilanBilgileriDTO().getAdinaIslemYapilanDTO().getAdinaIslemYapilanGercekKisiBilgileri();
            if (gercekKisi == null || gercekKisi.getAdinaIslemYapilanTCKimlikNo() == null) {
                throw new IllegalArgumentException("Gerçek Kişi Bilgileri eksik!");
            }
            return gercekKisi.getAdinaIslemYapilanTCKimlikNo();
        } else if (AdinaIslemYapilanTur.TUZEL.equals(islemTuru)) {
            AdinaIslemYapilanTuzelKisiBilgileriDTO tuzelKisi =
                    dto.getAdinaIslemYapilanBilgileriDTO().getAdinaIslemYapilanDTO().getAdinaIslemYapilanTuzelKisiBilgileri();
            if (tuzelKisi == null || tuzelKisi.getSicilNumarasi() == null) {
                throw new IllegalArgumentException("Tüzel Kişi Bilgileri eksik!");
            }
            return tuzelKisi.getSicilNumarasi();
        } else {
            throw new IllegalArgumentException("Geçersiz Adına İşlem Yapılan Türü: " + islemTuru);
        }
    }

    // Beyan DTO için doğrulama
    private static String validateAndGetTcKimlikNoForBeyan(BeyanBilgisiSorgulamaGDTO dto) {
        AdinaIslemYapilanTur islemTuru = dto.getAdinaIslemYapilanBilgileriDTO().getAdinaIslemYapilanTur();
        if (AdinaIslemYapilanTur.GERCEK.equals(islemTuru)) {
            AdinaIslemYapilanGercekKisiBilgileriDTO gercekKisi =
                    dto.getAdinaIslemYapilanBilgileriDTO().getAdinaIslemYapilanDTO().getAdinaIslemYapilanGercekKisiBilgileri();
            if (gercekKisi == null || gercekKisi.getAdinaIslemYapilanTCKimlikNo() == null) {
                throw new IllegalArgumentException("Gerçek Kişi Bilgileri eksik!");
            }
            return gercekKisi.getAdinaIslemYapilanTCKimlikNo();
        } else if (AdinaIslemYapilanTur.TUZEL.equals(islemTuru)) {
            AdinaIslemYapilanTuzelKisiBilgileriDTO tuzelKisi =
                    dto.getAdinaIslemYapilanBilgileriDTO().getAdinaIslemYapilanDTO().getAdinaIslemYapilanTuzelKisiBilgileri();
            if (tuzelKisi == null || tuzelKisi.getSicilNumarasi() == null) {
                throw new IllegalArgumentException("Tüzel Kişi Bilgileri eksik!");
            }
            return tuzelKisi.getSicilNumarasi();
        } else {
            throw new IllegalArgumentException("Geçersiz Adına İşlem Yapılan Türü: " + islemTuru);
        }
    }
    public static String findSicilByTckn(Connection connection, String kimlikNo) {

        logger.debug("findSicilByTckn metodu başlatıldı. TC Kimlik No: {}", kimlikNo);

        if (connection == null) {
            logger.error("Veritabanı bağlantısı null.");
            throw new IllegalArgumentException("Veritabanı bağlantısı bulunamadı.");
        }

        if (kimlikNo == null || kimlikNo.trim().isEmpty()) {
            logger.warn("TC Kimlik No boş veya null.");
            throw new IllegalArgumentException("TC Kimlik No boş olamaz.");
        }

        String query = "SELECT s.SicilNo " +
                "FROM [GenelTahakkuk].[dbo].[Sicil] s " +
                "INNER JOIN [GenelTahakkuk].[dbo].[TAbone] a ON s.TC_Kimlik = a.TC " +
                "WHERE s.TC_Kimlik = ?";

        try (PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setString(1, kimlikNo.trim());

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {
                    String sicilNo = rs.getString("SicilNo");
                    logger.info("Sicil numarası bulundu. TC: {}, SicilNo: {}", kimlikNo, sicilNo);
                    return sicilNo;
                } else {
                    logger.warn("Sicil bulunamadı. TC: {}", kimlikNo);
                    return null;
                }
            }

        } catch (SQLException sqlEx) {
            logger.error("SQL hatası oluştu. TC: {}", kimlikNo, sqlEx);
            throw new RuntimeException("Veritabanı sorgusu sırasında hata oluştu.", sqlEx);

        } catch (Exception ex) {
            logger.error("Beklenmeyen sistem hatası. TC: {}", kimlikNo, ex);
            throw new RuntimeException("Sistem hatası oluştu.", ex);
        }
    }
}
