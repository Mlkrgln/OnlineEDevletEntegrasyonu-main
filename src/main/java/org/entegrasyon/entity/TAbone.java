package org.entegrasyon.entity;

import java.time.LocalDate;
import javax.persistence.*;

@Entity
@Table(name = "TAbone")
public class TAbone {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Primary key

    @Column(name = "Aboneno")
    private int aboneno;

    @Column(name = "TC")
    private String tc;

    @Column(name = "Ortaksicil")
    private String ortaksicil;

    @Column(name = "Soyadi")
    private String soyadi;

    @Column(name = "Adi")
    private String adi;

    @Column(name = "KiraciAdi")
    private String kiraciAdi;

    @Column(name = "BabaAdi")
    private String babaAdi;

    @Column(name = "AnaAdi")
    private String anaAdi;

    @Column(name = "Dogumyeri")
    private String dogumyeri;

    @Column(name = "DogumTarihi")
    private LocalDate dogumTarih;

    @Column(name = "KCilt")
    private String kCilt;

    @Column(name = "KAile")
    private String kAile;

    @Column(name = "Ksira")
    private String ksira;

    @Column(name = "AboneTipiNo")
    private int aboneTipiNo;

    @Column(name = "Defter")
    private String defter;

    @Column(name = "Sayfa")
    private String sayfa;

    @Column(name = "Sira")
    private String sira;

    @Column(name = "Sira1")
    private String sira1;

    @Column(name = "Banka")
    private String banka;

    @Column(name = "Mahalle")
    private String mahalle;

    @Column(name = "Cadde")
    private String cadde;

    @Column(name = "Sokak")
    private String sokak;

    @Column(name = "Blok")
    private String blok;

    @Column(name = "Apartman")
    private String apartman;

    @Column(name = "KapiNo")
    private String kapiNo;

    @Column(name = "Kat")
    private String kat;

    @Column(name = "Daire")
    private String daire;

    @Column(name = "SayacMarkasi")
    private String sayacMarkasi;

    @Column(name = "SayacNo")
    private String sayacNo;

    @Column(name = "DamgaTarihi")
    private LocalDate damgaTarihi;

    @Column(name = "Aciklama")
    private String aciklama;

    @Column(name = "Sonindex")
    private String sonindex;

    @Column(name = "FaturaNo")
    private String faturaNo;

    @Column(name = "AboneKayitTarihi")
    private LocalDate aboneKayitTarihi;

    @Column(name = "Tel")
    private String tel;

    @Column(name = "Ceptel")
    private String ceptel;

    @Column(name = "Email")
    private String email;

    @Column(name = "Resim")
    private String resim;

    @Column(name = "KulNo")
    private String kulNo;

    @Column(name = "Bilgisayar")
    private String bilgisayar;

    @Column(name = "Aboneturid")
    private int aboneturid;

    @Column(name = "KontorSayacNo")
    private String kontorSayacNo;

    @Column(name = "KontorSayacCap")
    private String kontorSayacCap;

    @Column(name = "KontorSayacOdemeSekli")
    private String kontorSayacOdemeSekli;

    @Column(name = "DijitalSaat")
    private boolean dijitalSaat;

    @Column(name = "Unvan")
    private String unvan;

    @Column(name = "YedekKredi")
    private String yedekKredi;

    @Column(name = "AboneSicilNo")
    private String aboneSicilNo;

    @Column(name = "SayacTakipNo")
    private String sayacTakipNo;

    @Column(name = "TerminalDurum")
    private String terminalDurum;

    @Column(name = "Ada")
    private String ada;

    @Column(name = "Parsel")
    private String parsel;

    @Column(name = "AboneDurumu")
    private String aboneDurumu;

    @Column(name = "Uyari")
    private String uyari;

    @Column(name = "IslemYap")
    private boolean islemYap;

    @Column(name = "KartSeriNo")
    private String kartSeriNo;

    @Column(name = "DevirTarihi")
    private LocalDate devirTarihi;

    // --- Getters & Setters ---
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public int getAboneno() {
        return aboneno;
    }
    public void setAboneno(int aboneno) {
        this.aboneno = aboneno;
    }
    public String getTC() {
        return tc;
    }
    public void setTC(String tc) {
        this.tc = tc;
    }

    public Sicil getSicil() {
        return sicil;
    }

    public void setSicil(Sicil sicil) {
        this.sicil = sicil;
    }

    public LocalDate getDevirTarihi() {
        return devirTarihi;
    }

    public void setDevirTarihi(LocalDate devirTarihi) {
        this.devirTarihi = devirTarihi;
    }

    public String getKartSeriNo() {
        return kartSeriNo;
    }

    public void setKartSeriNo(String kartSeriNo) {
        this.kartSeriNo = kartSeriNo;
    }

    public boolean isIslemYap() {
        return islemYap;
    }

    public void setIslemYap(boolean islemYap) {
        this.islemYap = islemYap;
    }

    public String getUyari() {
        return uyari;
    }

    public void setUyari(String uyari) {
        this.uyari = uyari;
    }

    public String getAboneDurumu() {
        return aboneDurumu;
    }

    public void setAboneDurumu(String aboneDurumu) {
        this.aboneDurumu = aboneDurumu;
    }

    public String getParsel() {
        return parsel;
    }

    public void setParsel(String parsel) {
        this.parsel = parsel;
    }

    public String getAda() {
        return ada;
    }

    public void setAda(String ada) {
        this.ada = ada;
    }

    public String getTerminalDurum() {
        return terminalDurum;
    }

    public void setTerminalDurum(String terminalDurum) {
        this.terminalDurum = terminalDurum;
    }

    public String getSayacTakipNo() {
        return sayacTakipNo;
    }

    public void setSayacTakipNo(String sayacTakipNo) {
        this.sayacTakipNo = sayacTakipNo;
    }

    public String getAboneSicilNo() {
        return aboneSicilNo;
    }

    public void setAboneSicilNo(String aboneSicilNo) {
        this.aboneSicilNo = aboneSicilNo;
    }

    public String getYedekKredi() {
        return yedekKredi;
    }

    public void setYedekKredi(String yedekKredi) {
        this.yedekKredi = yedekKredi;
    }

    public String getUnvan() {
        return unvan;
    }

    public void setUnvan(String unvan) {
        this.unvan = unvan;
    }

    public boolean isDijitalSaat() {
        return dijitalSaat;
    }

    public void setDijitalSaat(boolean dijitalSaat) {
        this.dijitalSaat = dijitalSaat;
    }

    public String getKontorSayacOdemeSekli() {
        return kontorSayacOdemeSekli;
    }

    public void setKontorSayacOdemeSekli(String kontorSayacOdemeSekli) {
        this.kontorSayacOdemeSekli = kontorSayacOdemeSekli;
    }

    public String getKontorSayacCap() {
        return kontorSayacCap;
    }

    public void setKontorSayacCap(String kontorSayacCap) {
        this.kontorSayacCap = kontorSayacCap;
    }

    public String getKontorSayacNo() {
        return kontorSayacNo;
    }

    public void setKontorSayacNo(String kontorSayacNo) {
        this.kontorSayacNo = kontorSayacNo;
    }

    public int getAboneturid() {
        return aboneturid;
    }

    public void setAboneturid(int aboneturid) {
        this.aboneturid = aboneturid;
    }

    public String getBilgisayar() {
        return bilgisayar;
    }

    public void setBilgisayar(String bilgisayar) {
        this.bilgisayar = bilgisayar;
    }

    public String getKulNo() {
        return kulNo;
    }

    public void setKulNo(String kulNo) {
        this.kulNo = kulNo;
    }

    public String getResim() {
        return resim;
    }

    public void setResim(String resim) {
        this.resim = resim;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCeptel() {
        return ceptel;
    }

    public void setCeptel(String ceptel) {
        this.ceptel = ceptel;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public LocalDate getAboneKayitTarihi() {
        return aboneKayitTarihi;
    }

    public void setAboneKayitTarihi(LocalDate aboneKayitTarihi) {
        this.aboneKayitTarihi = aboneKayitTarihi;
    }

    public String getFaturaNo() {
        return faturaNo;
    }

    public void setFaturaNo(String faturaNo) {
        this.faturaNo = faturaNo;
    }

    public String getSonindex() {
        return sonindex;
    }

    public void setSonindex(String sonindex) {
        this.sonindex = sonindex;
    }

    public String getAciklama() {
        return aciklama;
    }

    public void setAciklama(String aciklama) {
        this.aciklama = aciklama;
    }

    public LocalDate getDamgaTarihi() {
        return damgaTarihi;
    }

    public void setDamgaTarihi(LocalDate damgaTarihi) {
        this.damgaTarihi = damgaTarihi;
    }

    public String getSayacNo() {
        return sayacNo;
    }

    public void setSayacNo(String sayacNo) {
        this.sayacNo = sayacNo;
    }

    public String getSayacMarkasi() {
        return sayacMarkasi;
    }

    public void setSayacMarkasi(String sayacMarkasi) {
        this.sayacMarkasi = sayacMarkasi;
    }

    public String getDaire() {
        return daire;
    }

    public void setDaire(String daire) {
        this.daire = daire;
    }

    public String getKat() {
        return kat;
    }

    public void setKat(String kat) {
        this.kat = kat;
    }

    public String getKapiNo() {
        return kapiNo;
    }

    public void setKapiNo(String kapiNo) {
        this.kapiNo = kapiNo;
    }

    public String getApartman() {
        return apartman;
    }

    public void setApartman(String apartman) {
        this.apartman = apartman;
    }

    public String getBlok() {
        return blok;
    }

    public void setBlok(String blok) {
        this.blok = blok;
    }

    public String getSokak() {
        return sokak;
    }

    public void setSokak(String sokak) {
        this.sokak = sokak;
    }

    public String getCadde() {
        return cadde;
    }

    public void setCadde(String cadde) {
        this.cadde = cadde;
    }

    public String getMahalle() {
        return mahalle;
    }

    public void setMahalle(String mahalle) {
        this.mahalle = mahalle;
    }

    public String getBanka() {
        return banka;
    }

    public void setBanka(String banka) {
        this.banka = banka;
    }

    public String getSira1() {
        return sira1;
    }

    public void setSira1(String sira1) {
        this.sira1 = sira1;
    }

    public String getSira() {
        return sira;
    }

    public void setSira(String sira) {
        this.sira = sira;
    }

    public String getSayfa() {
        return sayfa;
    }

    public void setSayfa(String sayfa) {
        this.sayfa = sayfa;
    }

    public String getDefter() {
        return defter;
    }

    public void setDefter(String defter) {
        this.defter = defter;
    }

    public int getAboneTipiNo() {
        return aboneTipiNo;
    }

    public void setAboneTipiNo(int aboneTipiNo) {
        this.aboneTipiNo = aboneTipiNo;
    }

    public String getKsira() {
        return ksira;
    }

    public void setKsira(String ksira) {
        this.ksira = ksira;
    }

    public String getkAile() {
        return kAile;
    }

    public void setkAile(String kAile) {
        this.kAile = kAile;
    }

    public String getkCilt() {
        return kCilt;
    }

    public void setkCilt(String kCilt) {
        this.kCilt = kCilt;
    }

    public LocalDate getDogumTarih() {
        return dogumTarih;
    }

    public void setDogumTarih(LocalDate dogumTarih) {
        this.dogumTarih = dogumTarih;
    }

    public String getDogumyeri() {
        return dogumyeri;
    }

    public void setDogumyeri(String dogumyeri) {
        this.dogumyeri = dogumyeri;
    }

    public String getAnaAdi() {
        return anaAdi;
    }

    public void setAnaAdi(String anaAdi) {
        this.anaAdi = anaAdi;
    }

    public String getBabaAdi() {
        return babaAdi;
    }

    public void setBabaAdi(String babaAdi) {
        this.babaAdi = babaAdi;
    }

    public String getKiraciAdi() {
        return kiraciAdi;
    }

    public void setKiraciAdi(String kiraciAdi) {
        this.kiraciAdi = kiraciAdi;
    }

    public String getAdi() {
        return adi;
    }

    public void setAdi(String adi) {
        this.adi = adi;
    }

    public String getSoyadi() {
        return soyadi;
    }

    public void setSoyadi(String soyadi) {
        this.soyadi = soyadi;
    }

    public String getOrtaksicil() {
        return ortaksicil;
    }

    public void setOrtaksicil(String ortaksicil) {
        this.ortaksicil = ortaksicil;
    }

    public String getTc() {
        return tc;
    }

    public void setTc(String tc) {
        this.tc = tc;
    }


    @ManyToOne
    @JoinColumn(name = "SicilNo", referencedColumnName = "SicilNo")
    private Sicil sicil;

}
