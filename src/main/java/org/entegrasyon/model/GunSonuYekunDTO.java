package org.entegrasyon.model;

import java.math.BigDecimal;

public class GunSonuYekunDTO {

    private Integer merchantTotalCount;
    private BigDecimal merchantTotalAmount;

    public Integer getMerchantTotalCount() {
        return merchantTotalCount;
    }

    public void setMerchantTotalCount(Integer merchantTotalCount) {
        this.merchantTotalCount = merchantTotalCount;
    }

    public BigDecimal getMerchantTotalAmount() {
        return merchantTotalAmount;
    }

    public void setMerchantTotalAmount(BigDecimal merchantTotalAmount) {
        this.merchantTotalAmount = merchantTotalAmount;
    }
}
