package org.entegrasyon.model.response;

public class BkmReconciliationCDTO extends BkmIslemSonucDTO{

    private String merchantTotalCount;
    private String merchantTotalAmount;


    public String getMerchantTotalCount() {
        return merchantTotalCount;
    }

    public void setMerchantTotalCount(String merchantTotalCount) {
        this.merchantTotalCount = merchantTotalCount;
    }

    public String getMerchantTotalAmount() {
        return merchantTotalAmount;
    }

    public void setMerchantTotalAmount(String merchantTotalAmount) {
        this.merchantTotalAmount = merchantTotalAmount;
    }
}
