package org.entegrasyon.model.response;

import java.math.BigDecimal;

public class GecikmeFaiziSonucuDTO {
    private BigDecimal faizOrani;
    private BigDecimal farkGun;
    private BigDecimal faiz;
    private String borcDurumu;  // 0: Borç Yok, 1: Borç Kısmen Ödendi, 2: Borçlu, 3: Borç Yok (faiz yok)
    private BigDecimal vadesiGecmisBorcTutari;
    private BigDecimal gecikmeZammiTutari;
    private BigDecimal vadesiGelmemisBorcTutari;
    private BigDecimal borcTutar;

    // Getters and Setters
    public BigDecimal getFaizOrani() {
        return faizOrani;
    }

    public void setFaizOrani(BigDecimal faizOrani) {
        this.faizOrani = faizOrani;
    }

    public BigDecimal getFarkGun() {
        return farkGun;
    }

    public void setFarkGun(BigDecimal farkGun) {
        this.farkGun = farkGun;
    }

    public BigDecimal getFaiz() {
        return faiz;
    }

    public void setFaiz(BigDecimal faiz) {
        this.faiz = faiz;
    }

    public String getBorcDurumu() {
        return borcDurumu;
    }

    public void setBorcDurumu(String borcDurumu) {
        this.borcDurumu = borcDurumu;
    }

    public BigDecimal getVadesiGelmemisBorcTutari() {
        return vadesiGelmemisBorcTutari;
    }

    public void setVadesiGelmemisBorcTutari(BigDecimal vadesiGelmemisBorcTutari) {
        this.vadesiGelmemisBorcTutari = vadesiGelmemisBorcTutari;
    }

    public BigDecimal getVadesiGecmisBorcTutari() {
        return vadesiGecmisBorcTutari;
    }

    public void setVadesiGecmisBorcTutari(BigDecimal vadesiGecmisBorcTutari) {
        this.vadesiGecmisBorcTutari = vadesiGecmisBorcTutari;
    }

    public BigDecimal getGecikmeZammiTutari() {
        return gecikmeZammiTutari;
    }

    public void setGecikmeZammiTutari(BigDecimal gecikmeZammiTutari) {
        this.gecikmeZammiTutari = gecikmeZammiTutari;
    }

    public BigDecimal getBorcTutar() {
        return borcTutar;
    }

    public void setBorcTutar(BigDecimal borcTutar) {
        this.borcTutar = borcTutar;
    }
}
