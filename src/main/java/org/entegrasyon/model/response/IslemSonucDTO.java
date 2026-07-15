package org.entegrasyon.model.response;

public class IslemSonucDTO {
    private String belediyeKodu;
    private String sonucKodu;
    private String sonucAciklamasi;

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
}
