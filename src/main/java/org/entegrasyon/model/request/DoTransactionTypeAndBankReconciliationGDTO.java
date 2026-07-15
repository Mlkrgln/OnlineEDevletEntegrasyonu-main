package org.entegrasyon.model.request;

public class DoTransactionTypeAndBankReconciliationGDTO extends QueryParameterDTO {

    private String date;
    private String transactionType; // DOKÜMANDAKİ YENİ ALAN
    private String bankCode;
    private String paymentChannel;
    private String gatewayTotalCount;
    private String gatewayTotalAmount;

    // Getter ve Setter Metotları
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getTransactionType() { return transactionType; }
    public void setTransactionType(String transactionType) { this.transactionType = transactionType; }

    public String getBankCode() { return bankCode; }
    public void setBankCode(String bankCode) { this.bankCode = bankCode; }

    public String getPaymentChannel() { return paymentChannel; }
    public void setPaymentChannel(String paymentChannel) { this.paymentChannel = paymentChannel; }

    public String getGatewayTotalCount() { return gatewayTotalCount; }
    public void setGatewayTotalCount(String gatewayTotalCount) { this.gatewayTotalCount = gatewayTotalCount; }

    public String getGatewayTotalAmount() { return gatewayTotalAmount; }
    public void setGatewayTotalAmount(String gatewayTotalAmount) { this.gatewayTotalAmount = gatewayTotalAmount; }
}