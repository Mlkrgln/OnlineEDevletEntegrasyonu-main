package org.entegrasyon.model.request;

public class GetPaymentsByBankAndTransactionTypeGDTO extends QueryParameterDTO {
    private String transactionType;
    private String paymentChannel;
    private String bankCode;
    private String date;
    private int pageNumber; // Sayfalama için eklendi

    // Getter & Setter
    public String getTransactionType() { return transactionType; }
    public void setTransactionType(String transactionType) { this.transactionType = transactionType; }
    public String getPaymentChannel() { return paymentChannel; }
    public void setPaymentChannel(String paymentChannel) { this.paymentChannel = paymentChannel; }
    public String getBankCode() { return bankCode; }
    public void setBankCode(String bankCode) { this.bankCode = bankCode; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public int getPageNumber() { return pageNumber; }
    public void setPageNumber(int pageNumber) { this.pageNumber = pageNumber; }
}