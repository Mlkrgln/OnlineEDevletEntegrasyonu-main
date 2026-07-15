package org.entegrasyon.entity;

import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import java.math.BigDecimal;
import java.time.LocalDate;

public class BTahsilat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Primary key

    @Column(name = "MSira_No")
    private String mSiraNo;

    @Column(name = "MSeri_No")
    private String mSeriNo;

    @Column(name = "Gelir_Kod")
    private Double gelirKod;

    @Column(name = "Donem")
    private String donem;

    @Column(name = "SicilNo")
    private int sicilNo;

    @Column(name = "Aboneno")
    private int aboneno;

    @Column(name = "Beyan")
    private int beyan;

    @Column(name = "Tahsilat")
    private BigDecimal tahsilat;

    @Column(name = "Mahsup")
    private BigDecimal mahsup;

    @Column(name = "Tarih")
    private LocalDate tarih;

    @Column(name = "Vezne")
    private int vezne;

    @Column(name = "Aciklama")
    private String aciklama;

    @Column(name = "Odendi")
    private String odendi;

    @Column(name = "Ceza")
    private Double ceza;

    @Column(name = "G_Faiz")
    private BigDecimal g_Faiz;

    @Column(name = "Islem_Kod")
    private Short islemKod;

    @Column(name = "Islem_Turu")
    private Short IslemTuru;

    @Column(name = "Adi")
    private String adi;

    @Column(name = "Kod")
    private Double kod;

    @Column(name = "Abone_Tipi")
    private Short aboneTipi;

    @Column(name = "Son_Odeme")
    private String sonOdeme;

    @Column(name = "E1")
    private String e1;

    @Column(name = "E2")
    private String e2;

    @Column(name = "E3")
    private String e3;

    @Column(name = "E4")
    private String e4;

    @Column(name = "E5")
    private String e5;

    @Column(name = "Hes")
    private String hes;

    @Column(name = "Acik")
    private String acik;

    @Column(name = "Yil")
    private Float yil;

    @Column(name = "Ay")
    private String ay;

    @Column(name = "Irsno")
    private int irsno;

    @Column(name = "Muh_Tarih")
    private LocalDate muhTarih;

    @Column(name = "Yevmiye")
    private int yevmiye;

    @Column(name = "Bilgisayar")
    private String bilgisayar;

    @Column(name = "RecordId")
    private long recordId;

    @Column(name = "TahakkukReferansNo")
    private long tahakkukReferansNo;

    @Column(name = "DekontNo")
    private String dekontNo;

    @Column(name = "AvantgardeIQVezneId")
    private short avantgardeIQVezneId;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getmSiraNo() {
        return mSiraNo;
    }

    public void setmSiraNo(String mSiraNo) {
        this.mSiraNo = mSiraNo;
    }

    public String getmSeriNo() {
        return mSeriNo;
    }

    public void setmSeriNo(String mSeriNo) {
        this.mSeriNo = mSeriNo;
    }

    public Double getGelirKod() {
        return gelirKod;
    }

    public void setGelirKod(Double gelirKod) {
        this.gelirKod = gelirKod;
    }

    public String getDonem() {
        return donem;
    }

    public void setDonem(String donem) {
        this.donem = donem;
    }

    public int getSicilNo() {
        return sicilNo;
    }

    public void setSicilNo(int sicilNo) {
        this.sicilNo = sicilNo;
    }

    public int getAboneno() {
        return aboneno;
    }

    public void setAboneno(int aboneno) {
        this.aboneno = aboneno;
    }

    public int getBeyan() {
        return beyan;
    }

    public void setBeyan(int beyan) {
        this.beyan = beyan;
    }

    public BigDecimal getTahsilat() {
        return tahsilat;
    }

    public void setTahsilat(BigDecimal tahsilat) {
        this.tahsilat = tahsilat;
    }

    public BigDecimal getMahsup() {
        return mahsup;
    }

    public void setMahsup(BigDecimal mahsup) {
        this.mahsup = mahsup;
    }

    public LocalDate getTarih() {
        return tarih;
    }

    public void setTarih(LocalDate tarih) {
        this.tarih = tarih;
    }

    public int getVezne() {
        return vezne;
    }

    public void setVezne(int vezne) {
        this.vezne = vezne;
    }

    public String getAciklama() {
        return aciklama;
    }

    public void setAciklama(String aciklama) {
        this.aciklama = aciklama;
    }

    public String getOdendi() {
        return odendi;
    }

    public void setOdendi(String odendi) {
        this.odendi = odendi;
    }

    public Double getCeza() {
        return ceza;
    }

    public void setCeza(Double ceza) {
        this.ceza = ceza;
    }

    public BigDecimal getG_Faiz() {
        return g_Faiz;
    }

    public void setG_Faiz(BigDecimal g_Faiz) {
        this.g_Faiz = g_Faiz;
    }

    public Short getIslemKod() {
        return islemKod;
    }

    public void setIslemKod(Short islemKod) {
        this.islemKod = islemKod;
    }

    public Short getIslemTuru() {
        return IslemTuru;
    }

    public void setIslemTuru(Short islemTuru) {
        IslemTuru = islemTuru;
    }

    public String getAdi() {
        return adi;
    }

    public void setAdi(String adi) {
        this.adi = adi;
    }

    public Double getKod() {
        return kod;
    }

    public void setKod(Double kod) {
        this.kod = kod;
    }

    public Short getAboneTipi() {
        return aboneTipi;
    }

    public void setAboneTipi(Short aboneTipi) {
        this.aboneTipi = aboneTipi;
    }

    public String getSonOdeme() {
        return sonOdeme;
    }

    public void setSonOdeme(String sonOdeme) {
        this.sonOdeme = sonOdeme;
    }

    public String getE1() {
        return e1;
    }

    public void setE1(String e1) {
        this.e1 = e1;
    }

    public String getE2() {
        return e2;
    }

    public void setE2(String e2) {
        this.e2 = e2;
    }

    public String getE3() {
        return e3;
    }

    public void setE3(String e3) {
        this.e3 = e3;
    }

    public String getE4() {
        return e4;
    }

    public void setE4(String e4) {
        this.e4 = e4;
    }

    public String getE5() {
        return e5;
    }

    public void setE5(String e5) {
        this.e5 = e5;
    }

    public String getHes() {
        return hes;
    }

    public void setHes(String hes) {
        this.hes = hes;
    }

    public String getAcik() {
        return acik;
    }

    public void setAcik(String acik) {
        this.acik = acik;
    }

    public Float getYil() {
        return yil;
    }

    public void setYil(Float yil) {
        this.yil = yil;
    }

    public String getAy() {
        return ay;
    }

    public void setAy(String ay) {
        this.ay = ay;
    }

    public int getIrsno() {
        return irsno;
    }

    public void setIrsno(int irsno) {
        this.irsno = irsno;
    }

    public LocalDate getMuhTarih() {
        return muhTarih;
    }

    public void setMuhTarih(LocalDate muhTarih) {
        this.muhTarih = muhTarih;
    }

    public int getYevmiye() {
        return yevmiye;
    }

    public void setYevmiye(int yevmiye) {
        this.yevmiye = yevmiye;
    }

    public String getBilgisayar() {
        return bilgisayar;
    }

    public void setBilgisayar(String bilgisayar) {
        this.bilgisayar = bilgisayar;
    }

    public long getRecordId() {
        return recordId;
    }

    public void setRecordId(long recordId) {
        this.recordId = recordId;
    }

    public long getTahakkukReferansNo() {
        return tahakkukReferansNo;
    }

    public void setTahakkukReferansNo(long tahakkukReferansNo) {
        this.tahakkukReferansNo = tahakkukReferansNo;
    }

    public String getDekontNo() {
        return dekontNo;
    }

    public void setDekontNo(String dekontNo) {
        this.dekontNo = dekontNo;
    }

    public short getAvantgardeIQVezneId() {
        return avantgardeIQVezneId;
    }

    public void setAvantgardeIQVezneId(short avantgardeIQVezneId) {
        this.avantgardeIQVezneId = avantgardeIQVezneId;
    }
}
