package org.entegrasyon.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class MerchantPaymentResultDTO {

    // BkmOdeme
    private String merchantTransactionId;
    private String orderId;
    private String bankCode;
    private BigDecimal paymentAmount;
    private String paymentCurrency;
    private BigDecimal surchargeAmount;
    private String paymentChannel;
    private String description;
    private LocalDate paymentDate;
    private LocalDate reconciliationDate;

    // BTahsilat
    private Long recordId;
    private Long tahakkukReferansNo;
    private String dekontNo;
    private String mSeriNo;
    private String mSiraNo;
    private Integer vezne;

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

    public String getBankCode() {
        return bankCode;
    }

    public void setBankCode(String bankCode) {
        this.bankCode = bankCode;
    }

    public BigDecimal getPaymentAmount() {
        return paymentAmount;
    }

    public void setPaymentAmount(BigDecimal paymentAmount) {
        this.paymentAmount = paymentAmount;
    }

    public String getPaymentCurrency() {
        return paymentCurrency;
    }

    public void setPaymentCurrency(String paymentCurrency) {
        this.paymentCurrency = paymentCurrency;
    }

    public BigDecimal getSurchargeAmount() {
        return surchargeAmount;
    }

    public void setSurchargeAmount(BigDecimal surchargeAmount) {
        this.surchargeAmount = surchargeAmount;
    }

    public String getPaymentChannel() {
        return paymentChannel;
    }

    public void setPaymentChannel(String paymentChannel) {
        this.paymentChannel = paymentChannel;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    public LocalDate getReconciliationDate() {
        return reconciliationDate;
    }

    public void setReconciliationDate(LocalDate reconciliationDate) {
        this.reconciliationDate = reconciliationDate;
    }

    public Long getRecordId() {
        return recordId;
    }

    public void setRecordId(Long recordId) {
        this.recordId = recordId;
    }

    public Long getTahakkukReferansNo() {
        return tahakkukReferansNo;
    }

    public void setTahakkukReferansNo(Long tahakkukReferansNo) {
        this.tahakkukReferansNo = tahakkukReferansNo;
    }

    public String getDekontNo() {
        return dekontNo;
    }

    public void setDekontNo(String dekontNo) {
        this.dekontNo = dekontNo;
    }

    public String getmSeriNo() {
        return mSeriNo;
    }

    public void setmSeriNo(String mSeriNo) {
        this.mSeriNo = mSeriNo;
    }

    public String getmSiraNo() {
        return mSiraNo;
    }

    public void setmSiraNo(String mSiraNo) {
        this.mSiraNo = mSiraNo;
    }

    public Integer getVezne() {
        return vezne;
    }

    public void setVezne(Integer vezne) {
        this.vezne = vezne;
    }
}