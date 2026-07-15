package org.entegrasyon.model.request;

public class DoBankReconciliationGDTO extends QueryParameterDTO {

    private String date;               // dd.MM.yyyy formatında gelecek
    private String bankCode;           // DOKÜMANDAKİ YENİ ALAN: Banka EFT kodu (Örn: "062")
    private String paymentChannel;
    private String gatewayTotalCount;
    private String gatewayTotalAmount;

    // Getter ve Setter Metotları
    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getbankCode() {
        return bankCode;
    }

    public void setbankCode(String bankCode) {
        this.bankCode = bankCode;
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