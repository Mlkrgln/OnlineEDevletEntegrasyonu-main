package org.entegrasyon.model;

import java.math.BigDecimal;

public class PaymentDetailDTO {
    private Integer recordId;

    private BigDecimal anaPara;

    private BigDecimal gecikmeTutari;

    private BigDecimal toplamTutar;

    public Integer getRecordId() {
        return recordId;
    }

    public void setRecordId(Integer recordId) {
        this.recordId = recordId;
    }

    public BigDecimal getAnaPara() {
        return anaPara;
    }

    public void setAnaPara(BigDecimal anaPara) {
        this.anaPara = anaPara;
    }

    public BigDecimal getGecikmeTutari() {
        return gecikmeTutari;
    }

    public void setGecikmeTutari(BigDecimal gecikmeTutari) {
        this.gecikmeTutari = gecikmeTutari;
    }

    public BigDecimal getToplamTutar() {
        return toplamTutar;
    }

    public void setToplamTutar(BigDecimal toplamTutar) {
        this.toplamTutar = toplamTutar;
    }
}
