package org.entegrasyon.model.response;

public class NotifyPaymentCDTO {

    private String notificationReferenceNumber;

    private String returnCode;

    private String returnMessage;

    public String getNotificationReferenceNumber() {
        return notificationReferenceNumber;
    }

    public void setNotificationReferenceNumber(String notificationReferenceNumber) {
        this.notificationReferenceNumber = notificationReferenceNumber;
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
