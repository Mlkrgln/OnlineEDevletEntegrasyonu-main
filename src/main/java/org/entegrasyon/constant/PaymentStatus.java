package org.entegrasyon.constant;

public final class PaymentStatus {

    private PaymentStatus() {
    }

    /**
     * PreparePayment başarılı.
     * Ödeme bekleniyor.
     */
    public static final int HAZIR = 10;

    /**
     * NotifyPayment başarılı.
     * Tahsilat tamamlandı.
     */
    public static final int BASARILI = 20;

    /**
     * NotifyPayment başarısız.
     */
    public static final int HATA = 30;

}