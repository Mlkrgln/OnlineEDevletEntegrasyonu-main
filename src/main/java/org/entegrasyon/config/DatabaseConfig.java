package org.entegrasyon.config;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.entegrasyon.Enum.Database;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DatabaseConfig {

    private static final String PROPERTIES_FILE = "/application.properties"; // Properties dosyasının yolu
    private static final Properties properties = new Properties();

    // Log4j2 Logger Tanımı
    private static final Logger logger = LogManager.getLogger(DatabaseConfig.class);

    // Static block to load properties file at class initialization
    static {
        try (InputStream inputStream = DatabaseConfig.class.getResourceAsStream(PROPERTIES_FILE)) {
            if (inputStream == null) {
                throw new IOException("HATA: application.properties dosyası bulunamadı!");
            }
            properties.load(inputStream);
            logger.info("application.properties dosyası başarıyla yüklendi.");
        } catch (IOException e) {
            logger.error("HATA: application.properties dosyası yüklenirken hata oluştu: " + e.getMessage(), e);
            throw new ExceptionInInitializerError("Veritabanı yapılandırması okunamadı: " + e.getMessage());
        }
    }

    // Veritabanı bağlantısını oluştur
    public static Connection getConnection(Database db) throws SQLException {
        // Veritabanı yapılandırma bilgilerini al
        String url = properties.getProperty(db.getUrlProperty());
        String username = properties.getProperty(db.getUsernameProperty());
        String password = properties.getProperty(db.getPasswordProperty());
        String driverClassName = properties.getProperty(db.getDriverClassNameProperty());

        // Eksik bilgiler için hata fırlat
        if (url == null || username == null || password == null || driverClassName == null) {
            String errorMessage = "HATA: '" + db.getDbName() + "' için veritabanı yapılandırması eksik! Lütfen application.properties dosyasını kontrol edin. " +
                    "Eksik bilgiler: URL: " + (url == null ? "Eksik" : "Var") + ", Kullanıcı Adı: " + (username == null ? "Eksik" : "Var") + ", " +
                    "Şifre: " + (password == null ? "Eksik" : "Var") + ", Sürücü Sınıfı: " + (driverClassName == null ? "Eksik" : "Var");
            logger.error(errorMessage);
            throw new SQLException(errorMessage);
        }

        // JDBC sürücüsünü yükle
        try {
            Class.forName(driverClassName); // Class.forName() sadece bazı JDBC sürücülerini yüklemek için gereklidir.
            logger.info("JDBC sürücüsü başarıyla yüklendi: " + driverClassName);
        } catch (ClassNotFoundException e) {
            logger.error("HATA: JDBC sürücüsü yüklenemedi: " + driverClassName + ". " +
                    "Sürücünün doğru yüklendiğinden ve sınıf yolunda (classpath) yer aldığından emin olun.", e);
            throw new SQLException("HATA: JDBC sürücüsü yüklenemedi: " + driverClassName + ". Sürücünün doğru yüklendiğinden emin olun.", e);
        }

        // Bağlantıyı oluştur ve geri döndür
        try {
            Connection connection = DriverManager.getConnection(url, username, password);
            logger.info("Veritabanına bağlantı başarılı: " + db.getDbName());
            return connection;
        } catch (SQLException e) {
            logger.error("HATA: Veritabanına bağlanılamadı! URL: " + url + " ile bağlantı hatası: " + e.getMessage(), e);
            throw new SQLException("HATA: Veritabanına bağlanılamadı! URL: " + url + " ile bağlantı hatası.", e);
        }
    }
}
