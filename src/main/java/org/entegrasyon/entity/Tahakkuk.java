package org.entegrasyon.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import javax.persistence.*;

@Entity
@Table(name = "Tahakkuk")
public class Tahakkuk {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Primary key

    @Column(name = "SicilNo")
    private int sicilNo;

    @Column(name = "Aboneno")
    private int aboneno;

    @Column(name = "GelirKod")
    private String gelirKod;

    @Column(name = "Beyan")
    private int beyan;

    @Column(name = "SonTarih")
    private LocalDate sonTarih;

    @Column(name = "Yil")
    private int yil;

    @Column(name = "Ay")
    private String ay;

    @Column(name = "Sira")
    private int sira;

    @Column(name = "Matrah")
    private BigDecimal matrah;

    @Column(name = "Oran")
    private BigDecimal oran;

    @Column(name = "Tahakkuk")
    private BigDecimal tahakkuk;

    @Column(name = "Odeme")
    private BigDecimal odeme;

    @Column(name = "Faiz")
    private BigDecimal faiz;

    @Column(name = "GenelToplam")
    private BigDecimal genelToplam;

    @Column(name = "Tur")
    private String tur;

    @Column(name = "Seri")
    private String seri;

    @Column(name = "SiraNo")
    private String siraNo;

    @Column(name = "MSira_No")
    private String mSiraNo;

    @Column(name = "MSeri_No")
    private String mSeriNo;

    @Column(name = "Thk_Tarih")
    private LocalDate thkTarih;

    @Column(name = "Adi")
    private String adi;

    @Column(name = "Taksitli")
    private boolean taksitli;

    @Column(name = "Fark")
    private BigDecimal fark;

    @Column(name = "Aciklama")
    private String aciklama;

    @Column(name = "Ths_Tarih")
    private LocalDate thsTarih;

    @Column(name = "Acik")
    private String acik;

    @Column(name = "IlkIndex")
    private int ilkIndex;

    @Column(name = "SonIndex")
    private int sonIndex;

    @Column(name = "KulNo")
    private String kulNo;

    @Column(name = "MuhTarih")
    private LocalDate muhTarih;

    @Column(name = "Ode")
    private String ode;

    @Column(name = "Mahsup")
    private BigDecimal mahsup;

    @Column(name = "Bilgisayar")
    private String bilgisayar;

    @Column(name = "Af")
    private boolean af;

    @Column(name = "RecordId")
    private int recordId;

    @Column(name = "DekontNo")
    private String dekontNo;

    @Column(name = "OdemeEmriNo")
    private String odemeEmriNo;

    @Column(name = "IcraNo")
    private String icraNo;

    @Column(name = "ReferansKayit")
    private String referansKayit;

    // --- Getters & Setters ---


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getGelirKod() {
        return gelirKod;
    }

    public void setGelirKod(String gelirKod) {
        this.gelirKod = gelirKod;
    }

    public int getBeyan() {
        return beyan;
    }

    public void setBeyan(int beyan) {
        this.beyan = beyan;
    }

    public LocalDate getSonTarih() {
        return sonTarih;
    }

    public void setSonTarih(LocalDate sonTarih) {
        this.sonTarih = sonTarih;
    }

    public int getYil() {
        return yil;
    }

    public void setYil(int yil) {
        this.yil = yil;
    }

    public String getAy() {
        return ay;
    }

    public void setAy(String ay) {
        this.ay = ay;
    }

    public int getSira() {
        return sira;
    }

    public void setSira(int sira) {
        this.sira = sira;
    }

    public BigDecimal getMatrah() {
        return matrah;
    }

    public void setMatrah(BigDecimal matrah) {
        this.matrah = matrah;
    }

    public BigDecimal getOran() {
        return oran;
    }

    public void setOran(BigDecimal oran) {
        this.oran = oran;
    }

    public BigDecimal getTahakkuk() {
        return tahakkuk;
    }

    public void setTahakkuk(BigDecimal tahakkuk) {
        this.tahakkuk = tahakkuk;
    }

    public BigDecimal getOdeme() {
        return odeme;
    }

    public void setOdeme(BigDecimal odeme) {
        this.odeme = odeme;
    }

    public BigDecimal getFaiz() {
        return faiz;
    }

    public void setFaiz(BigDecimal faiz) {
        this.faiz = faiz;
    }

    public BigDecimal getGenelToplam() {
        return genelToplam;
    }

    public void setGenelToplam(BigDecimal genelToplam) {
        this.genelToplam = genelToplam;
    }

    public String getTur() {
        return tur;
    }

    public void setTur(String tur) {
        this.tur = tur;
    }

    public String getSeri() {
        return seri;
    }

    public void setSeri(String seri) {
        this.seri = seri;
    }

    public String getSiraNo() {
        return siraNo;
    }

    public void setSiraNo(String siraNo) {
        this.siraNo = siraNo;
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

    public LocalDate getThkTarih() {
        return thkTarih;
    }

    public void setThkTarih(LocalDate thkTarih) {
        this.thkTarih = thkTarih;
    }

    public String getAdi() {
        return adi;
    }

    public void setAdi(String adi) {
        this.adi = adi;
    }

    public boolean isTaksitli() {
        return taksitli;
    }

    public void setTaksitli(boolean taksitli) {
        this.taksitli = taksitli;
    }

    public BigDecimal getFark() {
        return fark;
    }

    public void setFark(BigDecimal fark) {
        this.fark = fark;
    }

    public String getAciklama() {
        return aciklama;
    }

    public void setAciklama(String aciklama) {
        this.aciklama = aciklama;
    }

    public LocalDate getThsTarih() {
        return thsTarih;
    }

    public void setThsTarih(LocalDate thsTarih) {
        this.thsTarih = thsTarih;
    }

    public String getAcik() {
        return acik;
    }

    public void setAcik(String acik) {
        this.acik = acik;
    }

    public int getIlkIndex() {
        return ilkIndex;
    }

    public void setIlkIndex(int ilkIndex) {
        this.ilkIndex = ilkIndex;
    }

    public int getSonIndex() {
        return sonIndex;
    }

    public void setSonIndex(int sonIndex) {
        this.sonIndex = sonIndex;
    }

    public String getKulNo() {
        return kulNo;
    }

    public void setKulNo(String kulNo) {
        this.kulNo = kulNo;
    }

    public LocalDate getMuhTarih() {
        return muhTarih;
    }

    public void setMuhTarih(LocalDate muhTarih) {
        this.muhTarih = muhTarih;
    }

    public String getOde() {
        return ode;
    }

    public void setOde(String ode) {
        this.ode = ode;
    }

    public BigDecimal getMahsup() {
        return mahsup;
    }

    public void setMahsup(BigDecimal mahsup) {
        this.mahsup = mahsup;
    }

    public String getBilgisayar() {
        return bilgisayar;
    }

    public void setBilgisayar(String bilgisayar) {
        this.bilgisayar = bilgisayar;
    }

    public boolean isAf() {
        return af;
    }

    public void setAf(boolean af) {
        this.af = af;
    }

    public int getRecordId() {
        return recordId;
    }

    public void setRecordId(int recordId) {
        this.recordId = recordId;
    }

    public String getDekontNo() {
        return dekontNo;
    }

    public void setDekontNo(String dekontNo) {
        this.dekontNo = dekontNo;
    }

    public String getOdemeEmriNo() {
        return odemeEmriNo;
    }

    public void setOdemeEmriNo(String odemeEmriNo) {
        this.odemeEmriNo = odemeEmriNo;
    }

    public String getIcraNo() {
        return icraNo;
    }

    public void setIcraNo(String icraNo) {
        this.icraNo = icraNo;
    }

    public String getReferansKayit() {
        return referansKayit;
    }

    public void setReferansKayit(String referansKayit) {
        this.referansKayit = referansKayit;
    }
}
