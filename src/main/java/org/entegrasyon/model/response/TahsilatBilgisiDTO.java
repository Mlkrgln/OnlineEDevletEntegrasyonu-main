package org.entegrasyon.model.response;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

public class TahsilatBilgisiDTO {

    private String sicilNo;
    private String tahsilatNo;
    private String adSoyadUnvan;
    private Date tahsilatTarihi;
    private String tahakkukAdi;
    private String yilDonem;
    private BigDecimal tahakkukTutar;
    private BigDecimal gecikmeZammi;
    private BigDecimal tahsilatTutar;
    private String makbuzBilgisi;
    private Boolean dekontIndirilebilirMi;
    private List<DetayDTO> detayListesi;

    public String getSicilNo() {
        return sicilNo;
    }

    public void setSicilNo(String sicilNo) {
        this.sicilNo = sicilNo;
    }

    public String getTahsilatNo() {
        return tahsilatNo;
    }

    public void setTahsilatNo(String tahsilatNo) {
        this.tahsilatNo = tahsilatNo;
    }

    public String getAdSoyadUnvan() {
        return adSoyadUnvan;
    }

    public void setAdSoyadUnvan(String adSoyadUnvan) {
        this.adSoyadUnvan = adSoyadUnvan;
    }

    public Date getTahsilatTarihi() {
        return tahsilatTarihi;
    }

    public void setTahsilatTarihi(Date tahsilatTarihi) {
        this.tahsilatTarihi = tahsilatTarihi;
    }
    public String getYilDonem() {
        return yilDonem;
    }

    public void setYilDonem(String yilDonem) {
        this.yilDonem = yilDonem;
    }

    public BigDecimal getTahakkukTutar() {
        return tahakkukTutar;
    }

    public void setTahakkukTutar(BigDecimal tahakkukTutar) {
        this.tahakkukTutar = tahakkukTutar;
    }

    public BigDecimal getGecikmeZammi() {
        return gecikmeZammi;
    }

    public void setGecikmeZammi(BigDecimal gecikmeZammi) {
        this.gecikmeZammi = gecikmeZammi;
    }

    public BigDecimal getTahsilatTutar() {
        return tahsilatTutar;
    }

    public void setTahsilatTutar(BigDecimal tahsilatTutar) {
        this.tahsilatTutar = tahsilatTutar;
    }

    public String getMakbuzBilgisi() {
        return makbuzBilgisi;
    }

    public void setMakbuzBilgisi(String makbuzBilgisi) {
        this.makbuzBilgisi = makbuzBilgisi;
    }

    public Boolean getDekontIndirilebilirMi() {
        return dekontIndirilebilirMi;
    }

    public void setDekontIndirilebilirMi(Boolean dekontIndirilebilirMi) {
        this.dekontIndirilebilirMi = dekontIndirilebilirMi;
    }

    public List<DetayDTO> getDetayListesi() {
        return detayListesi;
    }

    public void setDetayListesi(List<DetayDTO> detayListesi) {
        this.detayListesi = detayListesi;
    }

    public String getTahakkukAdi() {
        return tahakkukAdi;
    }

    public void setTahakkukAdi(String tahakkukAdi) {
        this.tahakkukAdi = tahakkukAdi;
    }
}
