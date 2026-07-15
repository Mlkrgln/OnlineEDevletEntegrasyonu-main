package org.entegrasyon.model.response;

import java.util.List;

public class SicilBilgisiDTO {
    private String sicilNo;
    private String adi;
    private String soyadi;
    private String babaAdi;
    private String anaAdi;
    private String dogumTarih;
    private List<TelefonBilgisiDTO> telefonListesi; // telefon listesi
    private List<AdresBilgisiDTO> adresListesi;     // adres listesi
    private String epostaNo;
    private String aciklama;
    private List<DetayDTO> detayListesi;

    // Default constructor
    public SicilBilgisiDTO() {
        // Parametresiz constructor
    }

    // Parametreli constructor
    public SicilBilgisiDTO(String sicilNo, String adi, String soyadi, String babaAdi, String anaAdi, String dogumTarih,
                           List<TelefonBilgisiDTO> telefonListesi, List<AdresBilgisiDTO> adresListesi,
                           String eposta, String aciklama, List<DetayDTO> detayListesi) {
        this.sicilNo = sicilNo;
        this.adi = adi;
        this.soyadi = soyadi;
        this.babaAdi = babaAdi;
        this.anaAdi = anaAdi;
        this.dogumTarih = dogumTarih;
        this.telefonListesi = telefonListesi;
        this.adresListesi = adresListesi;
        this.epostaNo = eposta;
        this.aciklama = aciklama;
        this.detayListesi = detayListesi;
    }

    // Constructor to initialize only sicilNo
    public SicilBilgisiDTO(String sicilNo) {
        this.sicilNo = sicilNo;
    }

    // Getters ve Setters
    public String getSicilNo() {
        return sicilNo;
    }

    public void setSicilNo(String sicilNo) {
        this.sicilNo = sicilNo;
    }

    public String getAdi() {
        return adi;
    }

    public void setAdi(String adi) {
        this.adi = adi;
    }

    public String getSoyadi() {
        return soyadi;
    }

    public void setSoyadi(String soyadi) {
        this.soyadi = soyadi;
    }

    public String getBabaAdi() {
        return babaAdi;
    }

    public void setBabaAdi(String babaAdi) {
        this.babaAdi = babaAdi;
    }

    public String getAnaAdi() {
        return anaAdi;
    }

    public void setAnaAdi(String anaAdi) {
        this.anaAdi = anaAdi;
    }

    public String getDogumTarih() {
        return dogumTarih;
    }

    public void setDogumTarih(String dogumTarih) {
        this.dogumTarih = dogumTarih;
    }

    public List<TelefonBilgisiDTO> getTelefonListesi() {
        return telefonListesi;
    }

    public void setTelefonListesi(List<TelefonBilgisiDTO> telefonListesi) {
        this.telefonListesi = telefonListesi;
    }

    public List<AdresBilgisiDTO> getAdresListesi() {
        return adresListesi;
    }

    public void setAdresListesi(List<AdresBilgisiDTO> adresListesi) {
        this.adresListesi = adresListesi;
    }

    public String getEpostaNo() {
        return epostaNo;
    }

    public void setEpostaNo(String epostaNo) {
        this.epostaNo = epostaNo;
    }

    public String getAciklama() {
        return aciklama;
    }

    public void setAciklama(String aciklama) {
        this.aciklama = aciklama;
    }

    public List<DetayDTO> getDetayListesi() {
        return detayListesi;
    }

    public void setDetayListesi(List<DetayDTO> detayListesi) {
        this.detayListesi = detayListesi;
    }
}
