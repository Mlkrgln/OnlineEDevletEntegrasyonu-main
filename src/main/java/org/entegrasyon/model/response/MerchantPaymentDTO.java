package org.entegrasyon.model.response;

public class MerchantPaymentDTO {

    private String bankCode;
    private String surchangeAmount;
    private String paymentCurrency;
    private String paymentAmount;
    private String paymentDate;
    private String reconsillationDate;
    private String paymentChannel;
    private String merchantTransactionId;
    private String orderId;
    private String description;

    public String getBankCode() {
        return bankCode;
    }

    public void setBankCode(String bankCode) {
        this.bankCode = bankCode;
    }

    public String getSurchangeAmount() {
        return surchangeAmount;
    }

    public void setSurchangeAmount(String surchangeAmount) {
        this.surchangeAmount = surchangeAmount;
    }

    public String getPaymentCurrency() {
        return paymentCurrency;
    }

    public void setPaymentCurrency(String paymentCurrency) {
        this.paymentCurrency = paymentCurrency;
    }

    public String getPaymentAmount() {
        return paymentAmount;
    }

    public void setPaymentAmount(String paymentAmount) {
        this.paymentAmount = paymentAmount;
    }

    public String getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(String paymentDate) {
        this.paymentDate = paymentDate;
    }

    public String getReconsillationDate() {
        return reconsillationDate;
    }

    public void setReconsillationDate(String reconsillationDate) {
        this.reconsillationDate = reconsillationDate;
    }

    public String getPaymentChannel() {
        return paymentChannel;
    }

    public void setPaymentChannel(String paymentChannel) {
        this.paymentChannel = paymentChannel;
    }

    public String getMerchantTransactionId() {
        return merchantTransactionId;
    }

    public void setMerchantTransactionId(String merchantTransactionId) {
        this.merchantTransactionId = merchantTransactionId;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
