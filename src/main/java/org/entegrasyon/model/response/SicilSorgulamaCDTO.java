package org.entegrasyon.model.response;

import java.util.List;

public class SicilSorgulamaCDTO  extends  IslemSonucDTO{
    private String belediyeKodu;
    private String sonucKodu;
    private String sonucAciklamasi;
    private List<SicilBilgisiDTO> sicilListesi;  // sicilBilgisiDTO yerine sicilListesi

    // Getters ve Setters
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

    public List<SicilBilgisiDTO> getSicilListesi() {
        return sicilListesi;
    }

    public void setSicilListesi(List<SicilBilgisiDTO> sicilListesi) {
        this.sicilListesi = sicilListesi;
    }

}
