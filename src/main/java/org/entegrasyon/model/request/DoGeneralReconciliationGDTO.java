package org.entegrasyon.model.request;

public class DoGeneralReconciliationGDTO extends QueryParameterDTO {

    private String date; // yyyy-MM-dd formatında gelecek
    private String paymentChannel;
    private String gatewayTotalCount;
    private String gatewayTotalAmount;

    // Getter ve Setter metotları
    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getPaymentChannel() {
        return paymentChannel;
    }

    public void setPaymentChannel(String paymentChannel) {
        this.paymentChannel = paymentChannel;
    }

    public String getGatewayTotalCount() {
        return gatewayTotalCount;
    }

    public void setGatewayTotalCount(String gatewayTotalCount) {
        this.gatewayTotalCount = gatewayTotalCount;
    }

    public String getGatewayTotalAmount() {
        return gatewayTotalAmount;
    }

    public void setGatewayTotalAmount(String gatewayTotalAmount) {
        this.gatewayTotalAmount = gatewayTotalAmount;
    }
}