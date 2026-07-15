package org.entegrasyon.model.response;

import java.util.List;

public class BorcBilgisiSorgulamaCDTO extends IslemSonucDTO{
    private String belediyeKodu;
    private String sonucKodu;
    private String sonucAciklamasi;
    private OzetBorcBilgileriDTO ozetBorcBilgisi;
    private List<BorcBilgisiDTO> borcListesi;
    private String odemeYerleri;
    private List<DetayDTO> detayListesi;


    // Getters and Setters
    public String getBelediyeKodu() {
        return belediyeKodu;
    }
    public void setBelediyeKodu(String belediyeKodu) {
        this.belediyeKodu = belediyeKodu;
    }
    public String getSonucKodu() {
        return sonucKodu;
    }
    public void setSonucKodu(String sonucKodu) {
        this.sonucKodu = sonucKodu;
    }
    public String getSonucAciklamasi() {
        return sonucAciklamasi;
    }
    public void setSonucAciklamasi(String sonucAciklamasi) {
        this.sonucAciklamasi = sonucAciklamasi;
    }

    public OzetBorcBilgileriDTO getOzetBorcBilgisi() {
        return ozetBorcBilgisi;
    }

    public void setOzetBorcBilgisi(OzetBorcBilgileriDTO ozetBorcBilgisi) {
        this.ozetBorcBilgisi = ozetBorcBilgisi;
    }

    public List<BorcBilgisiDTO> getBorcListesi() {
        return borcListesi;
    }
    public void setBorcListesi(List<BorcBilgisiDTO> borcListesi) {
        this.borcListesi = borcListesi;
    }
    public String getOdemeYerleri() {
        return odemeYerleri;
    }
    public void setOdemeYerleri(String odemeYerleri) {
        this.odemeYerleri = odemeYerleri;
    }

    public List<DetayDTO> getDetayListesi() {
        return detayListesi;
    }

    public void setDetayListesi(List<DetayDTO> detayListesi) {
        this.detayListesi = detayListesi;
    }
}
