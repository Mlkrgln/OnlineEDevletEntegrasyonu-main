package org.entegrasyon.model.request;



public class SorguParametreDTO {
    private String belediyeKodu;
    private String kullaniciAdi;
    private String sifre;
    private String ipAdresi;

    public String getBelediyeKodu() {
        return belediyeKodu;
    }
    public void setBelediyeKodu(String belediyeKodu) {
        this.belediyeKodu = belediyeKodu;
    }

    public String getKullaniciAdi() {
        return kullaniciAdi;
    }
    public void setKullaniciAdi(String kullaniciAdi) {
        this.kullaniciAdi = kullaniciAdi;
    }

    public String getSifre() {
        return sifre;
    }
    public void setSifre(String sifre) {
        this.sifre = sifre;
    }

    public String getIpAdresi() {
        return ipAdresi;
    }
    public void setIpAdresi(String ipAdresi) {
        this.ipAdresi = ipAdresi;
    }
}
