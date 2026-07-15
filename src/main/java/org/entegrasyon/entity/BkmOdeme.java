package org.entegrasyon.entity;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "BkmOdeme", schema = "dbo")
public class BkmOdeme {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id")
    private Long id;

    // MerchantTransactionId
    @Column(name = "MerchantTransactionId", nullable = false, length = 100)
    private String merchantTransactionId;

    // GatewayMerchantID
    @Column(name = "GatewayMerchantId", length = 100)
    private String gatewayMerchantId;

    // Bankanın gönderdiği sipariş numarası
    @Column(name = "OrderId", length = 100)
    private String orderId;

    // NotifyPayment.BankCode
    @Column(name = "BankCode", length = 20)
    private String bankCode;

    // BKM
    @Column(name = "PaymentChannel", length = 50)
    private String paymentChannel;

    // Vergi, Su, Harç vb
    @Column(name = "PaymentTransactionType", length = 50)
    private String paymentTransactionType;

    @Column(name = "Description", length = 1000)
    private String description;

    @Column(name = "PaymentAmount", precision = 18, scale = 2)
    private BigDecimal paymentAmount;

    @Column(name = "SurchargeAmount", precision = 18, scale = 2)
    private BigDecimal surchargeAmount;

    @Column(name = "PaymentCurrency", length = 10)
    private String paymentCurrency;

    @Column(name = "PaymentDate")
    private LocalDateTime paymentDate;

    @Column(name = "ReconciliationDate")
    private LocalDate reconciliationDate;

    @Column(name = "NotificationReferenceNumber", length = 100)
    private String notificationReferenceNumber;

    @Column(name = "BankTransactionId", length = 100)
    private String bankTransactionId;

    @Column(name = "DekontNo", length = 100)
    private String dekontNo;

    @Column(name = "SonucKodu", length = 50)
    private String sonucKodu;

    @Column(name = "SonucMesaji", length = 1000)
    private String sonucMesaji;

    @Column(name = "RetryCount")
    private Integer retryCount;

    // 10 Bekliyor
    // 20 Başarılı
    // 30 Başarısız
    @Column(name = "NotificationStatus")
    private Integer notificationStatus;

    // 10 Yapılmadı
    // 20 Başarılı
    // 30 Gün içi başarılı
    @Column(name = "ReconciliationStatus")
    private Integer reconciliationStatus;

    // 10 Bekliyor
    // 20 Başarılı
    // 30 Başarısız
    @Column(name = "PaymentStatus")
    private Integer paymentStatus;

    @Column(name = "OlusturmaTarihi")
    private LocalDateTime olusturmaTarihi;

    @Column(name = "TamamlanmaTarihi")
    private LocalDateTime tamamlanmaTarihi;

    @OneToMany(mappedBy = "bkmOdeme")
    private List<BkmOdemeDetay> detaylar;

    @OneToMany(mappedBy = "bkmOdeme")
    private List<BkmOdemeParametre> parametreler;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMerchantTransactionId() {
        return merchantTransactionId;
    }

    public void setMerchantTransactionId(String merchantTransactionId) {
        this.merchantTransactionId = merchantTransactionId;
    }

    public String getGatewayMerchantId() {
        return gatewayMerchantId;
    }

    public void setGatewayMerchantId(String gatewayMerchantId) {
        this.gatewayMerchantId = gatewayMerchantId;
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

    public String getPaymentChannel() {
        return paymentChannel;
    }

    public void setPaymentChannel(String paymentChannel) {
        this.paymentChannel = paymentChannel;
    }

    public String getPaymentTransactionType() {
        return paymentTransactionType;
    }

    public void setPaymentTransactionType(String paymentTransactionType) {
        this.paymentTransactionType = paymentTransactionType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPaymentAmount() {
        return paymentAmount;
    }

    public void setPaymentAmount(BigDecimal paymentAmount) {
        this.paymentAmount = paymentAmount;
    }

    public BigDecimal getSurchargeAmount() {
        return surchargeAmount;
    }

    public void setSurchargeAmount(BigDecimal surchargeAmount) {
        this.surchargeAmount = surchargeAmount;
    }

    public String getPaymentCurrency() {
        return paymentCurrency;
    }

    public void setPaymentCurrency(String paymentCurrency) {
        this.paymentCurrency = paymentCurrency;
    }

    public LocalDateTime getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDateTime paymentDate) {
        this.paymentDate = paymentDate;
    }

    public LocalDate getReconciliationDate() {
        return reconciliationDate;
    }

    public void setReconciliationDate(LocalDate reconciliationDate) {
        this.reconciliationDate = reconciliationDate;
    }

    public String getNotificationReferenceNumber() {
        return notificationReferenceNumber;
    }

    public void setNotificationReferenceNumber(String notificationReferenceNumber) {
        this.notificationReferenceNumber = notificationReferenceNumber;
    }

    public String getBankTransactionId() {
        return bankTransactionId;
    }

    public void setBankTransactionId(String bankTransactionId) {
        this.bankTransactionId = bankTransactionId;
    }

    public String getDekontNo() {
        return dekontNo;
    }

    public void setDekontNo(String dekontNo) {
        this.dekontNo = dekontNo;
    }

    public String getSonucKodu() {
        return sonucKodu;
    }

    public void setSonucKodu(String sonucKodu) {
        this.sonucKodu = sonucKodu;
    }

    public String getSonucMesaji() {
        return sonucMesaji;
    }

    public void setSonucMesaji(String sonucMesaji) {
        this.sonucMesaji = sonucMesaji;
    }

    public Integer getRetryCount() {
        return retryCount;
    }

    public void setRetryCount(Integer retryCount) {
        this.retryCount = retryCount;
    }

    public Integer getNotificationStatus() {
        return notificationStatus;
    }

    public void setNotificationStatus(Integer notificationStatus) {
        this.notificationStatus = notificationStatus;
    }

    public Integer getReconciliationStatus() {
        return reconciliationStatus;
    }

    public void setReconciliationStatus(Integer reconciliationStatus) {
        this.reconciliationStatus = reconciliationStatus;
    }

    public LocalDateTime getOlusturmaTarihi() {
        return olusturmaTarihi;
    }

    public void setOlusturmaTarihi(LocalDateTime olusturmaTarihi) {
        this.olusturmaTarihi = olusturmaTarihi;
    }

    public LocalDateTime getTamamlanmaTarihi() {
        return tamamlanmaTarihi;
    }

    public void setTamamlanmaTarihi(LocalDateTime tamamlanmaTarihi) {
        this.tamamlanmaTarihi = tamamlanmaTarihi;
    }

    public List<BkmOdemeDetay> getDetaylar() {
        return detaylar;
    }

    public void setDetaylar(List<BkmOdemeDetay> detaylar) {
        this.detaylar = detaylar;
    }

    public List<BkmOdemeParametre> getParametreler() {
        return parametreler;
    }

    public void setParametreler(List<BkmOdemeParametre> parametreler) {
        this.parametreler = parametreler;
    }

    public Integer getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(Integer paymentStatus) {
        this.paymentStatus = paymentStatus;
    }
}
