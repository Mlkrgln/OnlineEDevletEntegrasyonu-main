package org.entegrasyon.repository;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.entegrasyon.Enum.Database;
import org.entegrasyon.config.DatabaseConfig;
import org.entegrasyon.dao.FaizDao;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Collections;
import java.util.Map;

public class TFaiz1Repository {
    private static final Logger logger = LogManager.getLogger(TFaiz1Repository.class);
    private final FaizDao faizDao = new FaizDao();

    public Map<String, Double> getGuncelFaizOranlari() {
        try (Connection connection = DatabaseConfig.getConnection(Database.GENEL_TAHAKKUK)) {
            return faizDao.getFaizOranlari(connection);
        } catch (SQLException e) {
            logger.error("Faiz oranları çekilirken bağlantı hatası: {}", e.getMessage(), e);
            return Collections.emptyMap(); // Hata durumunda boş map dönerek patlamayı önler
        }
    }
}