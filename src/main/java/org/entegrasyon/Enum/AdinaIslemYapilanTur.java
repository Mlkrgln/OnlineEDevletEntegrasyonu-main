package org.entegrasyon.Enum;

public enum AdinaIslemYapilanTur {
    GERCEK,
    TUZEL;

    // Enum değerini String olarak döndürmek için
    public String value() {
        return name();
    }

    // String'den enum'a dönüşüm
    public static AdinaIslemYapilanTur fromValue(String v) {
        return valueOf(v);
    }
}

