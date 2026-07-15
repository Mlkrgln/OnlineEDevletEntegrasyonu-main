package org.entegrasyon.model.response;

import java.util.List;

public class BeyanBilgisiDTO {
    private String beyanNo;
    private String sicilNo;
    private String beyanTuru;
    private String beyanTarih;
    private List<AdresBilgisiDTO> adresListesi;
    private String ada;
    private String pafta;
    private String parsel;
    private String rayicBedel;
    private String edinmeTarihi;
    private String arsaAlani;
    private String arsaHisseOran;
    private String binaAlani;
    private String binaHisseOran;
    private String aciklama;
    private List<DetayDTO> detayListesi;

    public String getBeyanNo() {
        return beyanNo;
    }

    public void setBeyanNo(String beyanNo) {
        this.beyanNo = beyanNo;
    }

    public String getSicilNo() {
        return sicilNo;
    }

    public void setSicilNo(String sicilNo) {
        this.sicilNo = sicilNo;
    }

    public String getBeyanTuru() {
        return beyanTuru;
    }

    public void setBeyanTuru(String beyanTuru) {
        this.beyanTuru = beyanTuru;
    }

    public String getBeyanTarih() {
        return beyanTarih;
    }

    public void setBeyanTarih(String beyanTarih) {
        this.beyanTarih = beyanTarih;
    }

    public List<AdresBilgisiDTO> getAdresListesi() {
        return adresListesi;
    }

    public void setAdresListesi(List<AdresBilgisiDTO> adresListesi) {
        this.adresListesi = adresListesi;
    }

    public String getAda() {
        return ada;
    }

    public void setAda(String ada) {
        this.ada = ada;
    }

    public String getPafta() {
        return pafta;
    }

    public void setPafta(String pafta) {
        this.pafta = pafta;
    }

    public String getParsel() {
        return parsel;
    }

    public void setParsel(String parsel) {
        this.parsel = parsel;
    }

    public String getRayicBedel() {
        return rayicBedel;
    }

    public void setRayicBedel(String rayicBedel) {
        this.rayicBedel = rayicBedel;
    }

    public String getEdinmeTarihi() {
        return edinmeTarihi;
    }

    public void setEdinmeTarihi(String edinmeTarihi) {
        this.edinmeTarihi = edinmeTarihi;
    }

    public String getArsaAlani() {
        return arsaAlani;
    }

    public void setArsaAlani(String arsaAlani) {
        this.arsaAlani = arsaAlani;
    }

    public String getArsaHisseOran() {
        return arsaHisseOran;
    }

    public void setArsaHisseOran(String arsaHisseOran) {
        this.arsaHisseOran = arsaHisseOran;
    }

    public String getBinaAlani() {
        return binaAlani;
    }

    public void setBinaAlani(String binaAlani) {
        this.binaAlani = binaAlani;
    }

    public String getBinaHisseOran() {
        return binaHisseOran;
    }

    public void setBinaHisseOran(String binaHisseOran) {
        this.binaHisseOran = binaHisseOran;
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
