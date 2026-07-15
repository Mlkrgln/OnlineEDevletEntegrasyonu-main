package org.entegrasyon.model.request;

import java.util.Map;

public class PreparePaymentOrderGDTO {
    private String gatewayMerchantId;
    private Map<String,String> parametreler;

    public String getGatewayMerchantId() {
        return gatewayMerchantId;
    }

    public void setGatewayMerchantId(String gatewayMerchantId) {
        this.gatewayMerchantId = gatewayMerchantId;
    }

    public Map<String, String> getParametreler() {
        return parametreler;
    }

    public void setParametreler(Map<String, String> parametreler) {
        this.parametreler = parametreler;
    }
}
