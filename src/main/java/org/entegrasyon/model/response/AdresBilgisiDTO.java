package org.entegrasyon.model.response;

public class AdresBilgisiDTO {
    private String adresTuru;
    private String acikAdres;
    private String NVIadresNo;

    // Getters ve Setters
    public String getAdresTuru() {
        return adresTuru;
    }

    public void setAdresTuru(String adresTuru) {
        this.adresTuru = adresTuru;
    }

    public String getAcikAdres() {
        return acikAdres;
    }

    public void setAcikAdres(String acikAdres) {
        this.acikAdres = acikAdres;
    }

    public String getNVIadresNo() {
        return NVIadresNo;
    }

    public void setNVIadresNo(String NVIadresNo) {
        this.NVIadresNo = NVIadresNo;
    }
}
