package org.entegrasyon.Enum;

public enum Database {
    // Veritabanı bilgilerini tanımlıyoruz
    GENEL_TAHAKKUK("GenelTahakkuk", "db.GenelTahakkuk.url", "db.GenelTahakkuk.username",
            "db.GenelTahakkuk.password", "db.GenelTahakkuk.driverClassName"),
    AVANTGARDE_IQ("avantgardeIQ", "db.avantgardeIQ.url", "db.avantgardeIQ.username",
            "db.avantgardeIQ.password", "db.avantgardeIQ.driverClassName");

    private final String dbName;  // Veritabanı adı (örneğin: GenelTahakkuk)
    private final String urlProperty;  // URL property anahtarı
    private final String usernameProperty;  // Username property anahtarı
    private final String passwordProperty;  // Password property anahtarı
    private final String driverClassNameProperty;  // Driver class name property anahtarı

    // Constructor - Enum sabitlerini başlatmak için kullanılır
    Database(String dbName, String urlProperty, String usernameProperty,
             String passwordProperty, String driverClassNameProperty) {
        this.dbName = dbName;
        this.urlProperty = urlProperty;
        this.usernameProperty = usernameProperty;
        this.passwordProperty = passwordProperty;
        this.driverClassNameProperty = driverClassNameProperty;
    }

    // Getter metodları
    public String getDbName() {
        return dbName;
    }

    public String getUrlProperty() {
        return urlProperty;
    }

    public String getUsernameProperty() {
        return usernameProperty;
    }

    public String getPasswordProperty() {
        return passwordProperty;
    }

    public String getDriverClassNameProperty() {
        return driverClassNameProperty;
    }
}
