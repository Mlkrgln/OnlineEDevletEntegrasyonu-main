package org.entegrasyon.dao;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.entegrasyon.model.response.AdresBilgisiDTO;
import org.entegrasyon.model.response.SicilBilgisiDTO;
import org.entegrasyon.model.response.TelefonBilgisiDTO;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

public class SicilDao {
    private static final Logger logger = LogManager.getLogger(SicilDao.class);

    public SicilBilgisiDTO querySicilDetails(Connection conn, String sicilNo) throws SQLException {
        logger.info("Sicil detayları sorgulanıyor: Sicil No {}", sicilNo);

        String query = "SELECT SicilNo, Adi, Soyadi, BabaAdi, AnaAdi, DogumTarihi, EPostaNo, Aciklama,CepTelefon,EKapi_No,EMahalle FROM [GenelTahakkuk].[dbo].[Sicil] WHERE SicilNo = ?";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, sicilNo);
            try (ResultSet rs = stmt.executeQuery()) {
                if (!rs.next()) {
                    logger.warn("Sicil detayları bulunamadı.");
                    return null;
                }
                SicilBilgisiDTO dto = new SicilBilgisiDTO();
                dto.setSicilNo(rs.getString("SicilNo"));
                dto.setAdi(rs.getString("Adi"));
                dto.setSoyadi(rs.getString("Soyadi"));
                dto.setBabaAdi(rs.getString("BabaAdi"));
                dto.setAnaAdi(rs.getString("AnaAdi"));
                dto.setDogumTarih(rs.getString("DogumTarihi"));
                dto.setEpostaNo(rs.getString("EPostaNo"));
                dto.setAciklama(rs.getString("Aciklama"));
                dto.setAdresListesi(mapAdresList(rs));
                dto.setTelefonListesi(mapTelefonList(rs));

                logger.info("Sicil detayları başarıyla alındı.");
                return dto;
            }
        }
    }
    private List<AdresBilgisiDTO> mapAdresList(ResultSet rs) throws SQLException {
        AdresBilgisiDTO adres = new AdresBilgisiDTO();
        String adresTuru = "";
        adres.setAdresTuru(adresTuru != null ? adresTuru : "Unknown");

        String acikAdres = rs.getString("EMahalle");
        adres.setAcikAdres(acikAdres != null ? acikAdres : "Belirtilmemiş");

        String nviAdresNo = rs.getString("EKapi_No");
        adres.setNVIadresNo(nviAdresNo != null ? nviAdresNo : "0");

        return Collections.singletonList(adres);
    }
    private List<TelefonBilgisiDTO> mapTelefonList(ResultSet rs) throws SQLException {
        TelefonBilgisiDTO tel = new TelefonBilgisiDTO();

        // Telefon Türü ve Ülke Kodu için varsayılan değerler
        String telefonTuru = "Cep"; // Default cep telefonu türü
        tel.setTelefonTuru(telefonTuru);

        String ulkeKodu = "90"; // Default Türkiye
        tel.setUlkeKodu(ulkeKodu);

        // Veritabanındaki float değerini alıp düzgün string'e çevirelim
        double floatTelefon = rs.getDouble("CepTelefon");
        String telefonNo = (floatTelefon != 0.0) ? BigDecimal.valueOf(floatTelefon).toPlainString() : "";
        tel.setTelefonNo(telefonNo); // Telefon numarasını set et

        // Tek bir telefon bilgisi içeren liste döndürüyoruz
        return Collections.singletonList(tel);
    }
}
