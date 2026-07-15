package org.entegrasyon.dao;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.LinkedHashMap;
import java.util.Map;

public class FaizDao {
    private static final Logger logger = LogManager.getLogger(FaizDao.class);

    public Map<String, Double> getFaizOranlari(Connection connection) {
        Map<String, Double> faizOranlari = new LinkedHashMap<>();
        // Tablo yapınıza uygun SQL sorgusu
        String sql = "SELECT [Tarih], [Oran] FROM [dbo].[TFaiz1] ORDER BY [Tarih] DESC";

        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Timestamp ts = rs.getTimestamp("Tarih");
                if (ts != null) {
                    // YYYY-MM-DD formatında string anahtar oluşturur
                    String tarihKey = ts.toLocalDateTime().toLocalDate().toString();
                    double oran = rs.getDouble("Oran");
                    faizOranlari.put(tarihKey, oran);
                }
            }
            logger.info("DB'den {} adet faiz oranı başarıyla yüklendi.", faizOranlari.size());

        } catch (SQLException e) {
            logger.error("FaizDao sorgu hatası: {}", e.getMessage());
        }
        return faizOranlari;
    }
}