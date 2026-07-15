package org.entegrasyon.model.response;

import java.util.List;

public class TahakkukBilgisiSorgulamaCDTO extends IslemSonucDTO{

    private List<TahakkukBilgisiDTO> tahakkukListesi;
    private String odemeYerleri;
    private List<DetayDTO> detayListesi;

    public List<TahakkukBilgisiDTO> getTahakkukListesi() {
        return tahakkukListesi;
    }

    public void setTahakkukListesi(List<TahakkukBilgisiDTO> tahakkukListesi) {
        this.tahakkukListesi = tahakkukListesi;
    }

    public List<DetayDTO> getDetayListesi() {
        return detayListesi;
    }

    public void setDetayListesi(List<DetayDTO> detayListesi) {
        this.detayListesi = detayListesi;
    }

    public String getOdemeYerleri() {
        return odemeYerleri;
    }

    public void setOdemeYerleri(String odemeYerleri) {
        this.odemeYerleri = odemeYerleri;
    }
}
