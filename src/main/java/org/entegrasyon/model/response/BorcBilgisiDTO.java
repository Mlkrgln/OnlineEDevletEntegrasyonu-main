package org.entegrasyon.model.response;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

public class BorcBilgisiDTO {
    private String sicilNo;
    private String tahakkukNo;
    private String odemeyeEsasNumara;
    private String adSoyadUnvan;
    private String adresBilgisi;
    private Date tahakkukTarihi;
    private String tahakkukAdi;
    private String yilDonem;
    private BigDecimal tahakkukTutar;
    private BigDecimal gecikmeZammi;
    private BigDecimal toplamTutar;
    private BigDecimal odenenTutar;
    private BigDecimal odenecekTutar;
    private Date sonOdemeTarihi;
    private String tahakkukDurumu;
    private String bagliBorcOdemeyeEsasNumara;
    private String aciklama;
    private List<DetayDTO> detayListesi;
    private String borcDurum;
    private int msiraNo;
    private BigDecimal toplamVadesiGecmisBorc;
    private BigDecimal toplamGecikmeZammi ;
    private BigDecimal toplamVadesiGelmemisBorc;
    private BigDecimal toplamBorcTutar ;
    // Getters and Setters
    public String getSicilNo() {
        return sicilNo;
    }
    public void setSicilNo(String sicilNo) {
        this.sicilNo = sicilNo;
    }
    public String getTahakkukNo() {
        return tahakkukNo;
    }
    public void setTahakkukNo(String tahakkukNo) {
        this.tahakkukNo = tahakkukNo;
    }
    public String getOdemeyeEsasNumara() {
        return odemeyeEsasNumara;
    }
    public void setOdemeyeEsasNumara(String odemeyeEsasNumara) {
        this.odemeyeEsasNumara = odemeyeEsasNumara;
    }
    public String getAdSoyadUnvan() {
        return adSoyadUnvan;
    }
    public void setAdSoyadUnvan(String adSoyadUnvan) {
        this.adSoyadUnvan = adSoyadUnvan;
    }
    public String getAdresBilgisi() {
        return adresBilgisi;
    }
    public void setAdresBilgisi(String adresBilgisi) {
        this.adresBilgisi = adresBilgisi;
    }

    public Date getTahakkukTarihi() {
        return tahakkukTarihi;
    }

    public void setTahakkukTarihi(Date tahakkukTarihi) {
        this.tahakkukTarihi = tahakkukTarihi;
    }

    public String getTahakkukAdi() {
        return tahakkukAdi;
    }
    public void setTahakkukAdi(String tahakkukAdi) {
        this.tahakkukAdi = tahakkukAdi;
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
    public BigDecimal getToplamTutar() {
        return toplamTutar;
    }
    public void setToplamTutar(BigDecimal toplamTutar) {
        this.toplamTutar = toplamTutar;
    }
    public BigDecimal getOdenenTutar() {
        return odenenTutar;
    }
    public void setOdenenTutar(BigDecimal odenenTutar) {
        this.odenenTutar = odenenTutar;
    }
    public BigDecimal getOdenecekTutar() {
        return odenecekTutar;
    }
    public void setOdenecekTutar(BigDecimal odenecekTutar) {
        this.odenecekTutar = odenecekTutar;
    }

    public Date getSonOdemeTarihi() {
        return sonOdemeTarihi;
    }

    public void setSonOdemeTarihi(Date sonOdemeTarihi) {
        this.sonOdemeTarihi = sonOdemeTarihi;
    }

    public String getTahakkukDurumu() {
        return tahakkukDurumu;
    }
    public void setTahakkukDurumu(String tahakkukDurumu) {
        this.tahakkukDurumu = tahakkukDurumu;
    }
    public String getBagliBorcOdemeyeEsasNumara() {
        return bagliBorcOdemeyeEsasNumara;
    }
    public void setBagliBorcOdemeyeEsasNumara(String bagliBorcOdemeyeEsasNumara) {
        this.bagliBorcOdemeyeEsasNumara = bagliBorcOdemeyeEsasNumara;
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

    public String getBorcDurum() {
        return borcDurum;
    }

    public void setBorcDurum(String borcDurum) {
        this.borcDurum = borcDurum;
    }

    public int getMsiraNo() {
        return msiraNo;
    }

    public void setMsiraNo(int msiraNo) {
        this.msiraNo = msiraNo;
    }

    public BigDecimal getToplamVadesiGecmisBorc() {
        return toplamVadesiGecmisBorc;
    }

    public void setToplamVadesiGecmisBorc(BigDecimal toplamVadesiGecmisBorc) {
        this.toplamVadesiGecmisBorc = toplamVadesiGecmisBorc;
    }

    public BigDecimal getToplamGecikmeZammi() {
        return toplamGecikmeZammi;
    }

    public void setToplamGecikmeZammi(BigDecimal toplamGecikmeZammi) {
        this.toplamGecikmeZammi = toplamGecikmeZammi;
    }

    public BigDecimal getToplamVadesiGelmemisBorc() {
        return toplamVadesiGelmemisBorc;
    }

    public void setToplamVadesiGelmemisBorc(BigDecimal toplamVadesiGelmemisBorc) {
        this.toplamVadesiGelmemisBorc = toplamVadesiGelmemisBorc;
    }

    public BigDecimal getToplamBorcTutar() {
        return toplamBorcTutar;
    }

    public void setToplamBorcTutar(BigDecimal toplamBorcTutar) {
        this.toplamBorcTutar = toplamBorcTutar;
    }
}
