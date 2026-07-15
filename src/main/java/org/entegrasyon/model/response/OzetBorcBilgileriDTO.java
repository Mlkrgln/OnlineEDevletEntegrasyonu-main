package org.entegrasyon.model.response;

import java.math.BigDecimal;

public class OzetBorcBilgileriDTO {
    private BigDecimal vadesiGecmisToplamBorcTutari;
    private BigDecimal toplamGecikmeZammiTutari;
    private BigDecimal vadesiGelmemisBorcTutari;
    private BigDecimal toplamBorcTutari;

    // Getters and Setters
    public BigDecimal getVadesiGecmisToplamBorcTutari() {
        return vadesiGecmisToplamBorcTutari;
    }
    public void setVadesiGecmisToplamBorcTutari(BigDecimal vadesiGecmisToplamBorcTutari) {
        this.vadesiGecmisToplamBorcTutari = vadesiGecmisToplamBorcTutari;
    }
    public BigDecimal getToplamGecikmeZammiTutari() {
        return toplamGecikmeZammiTutari;
    }
    public void setToplamGecikmeZammiTutari(BigDecimal toplamGecikmeZammiTutari) {
        this.toplamGecikmeZammiTutari = toplamGecikmeZammiTutari;
    }
    public BigDecimal getVadesiGelmemisBorcTutari() {
        return vadesiGelmemisBorcTutari;
    }
    public void setVadesiGelmemisBorcTutari(BigDecimal vadesiGelmemisBorcTutari) {
        this.vadesiGelmemisBorcTutari = vadesiGelmemisBorcTutari;
    }
    public BigDecimal getToplamBorcTutari() {
        return toplamBorcTutari;
    }
    public void setToplamBorcTutari(BigDecimal toplamBorcTutari) {
        this.toplamBorcTutari = toplamBorcTutari;
    }
}
