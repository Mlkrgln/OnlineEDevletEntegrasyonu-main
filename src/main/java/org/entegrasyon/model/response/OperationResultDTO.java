package org.entegrasyon.model.response;

public class OperationResultDTO {

    private String gatewayMerchantId;
    private String returnCode;      // returnCode karşılığı (Bizim isimlendirme standartımız)
    private String returnMessage;  // returnMessage karşılığı

    // Getter ve Setter metotları
    public String getGatewayMerchantId() {
        return gatewayMerchantId;
    }

    public void setGatewayMerchantId(String gatewayMerchantId) {
        this.gatewayMerchantId = gatewayMerchantId;
    }

    public String getReturnCode() {
        return returnCode;
    }

    public void setReturnCode(String returnCode) {
        this.returnCode = returnCode;
    }

    public String getReturnMessage() {
        return returnMessage;
    }

    public void setReturnMessage(String returnMessage) {
        this.returnMessage = returnMessage;
    }
}
