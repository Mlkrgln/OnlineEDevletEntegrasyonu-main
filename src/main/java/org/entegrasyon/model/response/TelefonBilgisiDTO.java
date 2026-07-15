package org.entegrasyon.model.response;

public class TelefonBilgisiDTO {
    private String telefonTuru;
    private String ulkeKodu;
    private String telefonNo;

    // Getters ve Setters
    public String getTelefonTuru() {
        return telefonTuru;
    }

    public void setTelefonTuru(String telefonTuru) {
        this.telefonTuru = telefonTuru;
    }

    public String getUlkeKodu() {
        return ulkeKodu;
    }

    public void setUlkeKodu(String ulkeKodu) {
        this.ulkeKodu = ulkeKodu;
    }

    public String getTelefonNo() {
        return telefonNo;
    }

    public void setTelefonNo(String telefonNo) {
        this.telefonNo = telefonNo;
    }
}
