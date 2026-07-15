package org.entegrasyon.model.request;

import java.math.BigDecimal;

public class TahakkukBilgisiSorgulamaGDTO extends KisiselSorgulamaGDTO{

    public BigDecimal tahakkukYili;

    public BigDecimal getTahakkukYili() {
        return tahakkukYili;
    }

    public void setTahakkukYili(BigDecimal tahakkukYili) {
        this.tahakkukYili = tahakkukYili;
    }
}
