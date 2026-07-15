package org.entegrasyon.entity;

import java.util.Date;

public class TFaiz1 {
    private Date tarih; // Oranın değiştiği/başladığı tarih
    private Double oran; // Gecikme zammı oranı (Örn: 2.5, 3.5 vb.)


    public Date getTarih() {
        return tarih;
    }

    public void setTarih(Date tarih) {
        this.tarih = tarih;
    }

    public Double getOran() {
        return oran;
    }

    public void setOran(Double oran) {
        this.oran = oran;
    }
}
