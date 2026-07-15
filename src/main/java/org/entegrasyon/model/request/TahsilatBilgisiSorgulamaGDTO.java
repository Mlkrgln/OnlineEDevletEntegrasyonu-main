package org.entegrasyon.model.request;

import java.math.BigDecimal;

public class TahsilatBilgisiSorgulamaGDTO extends KisiselSorgulamaGDTO{

    public BigDecimal tahsilatYili;

    public BigDecimal getTahsilatYili() {
        return tahsilatYili;
    }

    public void setTahsilatYili(BigDecimal tahsilatYili) {
        this.tahsilatYili = tahsilatYili;
    }
}

