package org.entegrasyon.model.response;

import java.math.BigDecimal;

public class BkmPaymentItemDTO {
    private String fullName;
    private String notificationReferenceNumber;
    private String merchantTransactionId;
    private String orderId;
    private BigDecimal amount;
    private String reconciliationStatus; // 10, 20, 30
    private String notificationStatus;   // 10, 20
    private String description;

    // Getter & Setter
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getNotificationReferenceNumber() { return notificationReferenceNumber; }
    public void setNotificationReferenceNumber(String notificationReferenceNumber) { this.notificationReferenceNumber = notificationReferenceNumber; }
    public String getMerchantTransactionId() { return merchantTransactionId; }
    public void setMerchantTransactionId(String merchantTransactionId) { this.merchantTransactionId = merchantTransactionId; }
    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getReconciliationStatus() { return reconciliationStatus; }
    public void setReconciliationStatus(String reconciliationStatus) { this.reconciliationStatus = reconciliationStatus; }
    public String getNotificationStatus() { return notificationStatus; }
    public void setNotificationStatus(String notificationStatus) { this.notificationStatus = notificationStatus; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}