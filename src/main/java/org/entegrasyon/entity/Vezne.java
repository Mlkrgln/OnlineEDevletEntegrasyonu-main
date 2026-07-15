package org.entegrasyon.entity;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "Vezne", schema = "Gelir") // avantgardeIQ veritabanı içindeki Gelir şeması
public class Vezne {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "VezneId")
    private Integer vezneId;

    @Column(name = "CariIslemId")
    private Byte cariIslemId;

    @Column(name = "HesapPlaniId")
    private Integer hesapPlaniId;

    @Column(name = "PersonelId")
    private Short personelId;

    @Column(name = "CariAd", length = 150)
    private String cariAd;

    @Column(name = "KayitId")
    private Long kayitId;

    @Column(name = "Aktifmi")
    private boolean aktifmi;

    @Column(name = "MakbuzSeriNo", length = 20)
    private String makbuzSeriNo;

    @Column(name = "MakbuzSiraNo")
    private Integer makbuzSiraNo;

    @Column(name = "KullaniciKod")
    private Short kullaniciKod;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "KayitTarihi")
    private Date kayitTarihi;

    // --- Boş Constructor ---
    public Vezne() {
    }

    // --- Getters & Setters ---

    public Integer getVezneId() {
        return vezneId;
    }

    public void setVezneId(Integer vezneId) {
        this.vezneId = vezneId;
    }

    public Byte getCariIslemId() {
        return cariIslemId;
    }

    public void setCariIslemId(Byte cariIslemId) {
        this.cariIslemId = cariIslemId;
    }

    public Integer getHesapPlaniId() {
        return hesapPlaniId;
    }

    public void setHesapPlaniId(Integer hesapPlaniId) {
        this.hesapPlaniId = hesapPlaniId;
    }

    public Short getPersonelId() {
        return personelId;
    }

    public void setPersonelId(Short personelId) {
        this.personelId = personelId;
    }

    public String getCariAd() {
        return cariAd;
    }

    public void setCariAd(String cariAd) {
        this.cariAd = cariAd;
    }

    public Long getKayitId() {
        return kayitId;
    }

    public void setKayitId(Long kayitId) {
        this.kayitId = kayitId;
    }

    public boolean isAktifmi() {
        return aktifmi;
    }

    public void setAktifmi(boolean aktifmi) {
        this.aktifmi = aktifmi;
    }

    public String getMakbuzSeriNo() {
        return makbuzSeriNo;
    }

    public void setMakbuzSeriNo(String makbuzSeriNo) {
        this.makbuzSeriNo = makbuzSeriNo;
    }

    public Integer getMakbuzSiraNo() {
        return makbuzSiraNo;
    }

    public void setMakbuzSiraNo(Integer makbuzSiraNo) {
        this.makbuzSiraNo = makbuzSiraNo;
    }

    public Short getKullaniciKod() {
        return kullaniciKod;
    }

    public void setKullaniciKod(Short kullaniciKod) {
        this.kullaniciKod = kullaniciKod;
    }

    public Date getKayitTarihi() {
        return kayitTarihi;
    }

    public void setKayitTarihi(Date kayitTarihi) {
        this.kayitTarihi = kayitTarihi;
    }
}