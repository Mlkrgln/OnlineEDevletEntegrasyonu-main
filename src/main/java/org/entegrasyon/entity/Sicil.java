package org.entegrasyon.entity;

import java.time.LocalDate;
import java.util.List;
import javax.persistence.*;

@Entity
@Table(name = "Sicil")
public class Sicil {

    @Id
    @Column(name = "SicilNo")
    private int sicilNo; // Primary key

    @Column(name = "Soyadi2")
    private String soyadi2;

    @Column(name = "Adi2")
    private String adi2;

    @Column(name = "BabaAdi")
    private String babaAdi;

    @Column(name = "AnaAdi")
    private String anaAdi;

    @Column(name = "DogumYeri")
    private String dogumYeri;

    @Column(name = "DogumTarihi")
    private LocalDate dogumTarihi;

    @Column(name = "EMahalle")
    private String eMahalle;

    @Column(name = "ECad_Sk")
    private String eCadSk;

    @Column(name = "EKapi_No")
    private String eKapiNo;

    @Column(name = "EDaire_No")
    private String eDaireNo;

    @Column(name = "EIl_Ilce")
    private String eIlIlce;

    @Column(name = "IMahalle")
    private String iMahalle;

    @Column(name = "ICad_Sk")
    private String iCadSk;

    @Column(name = "IKapi_No")
    private String iKapiNo;

    @Column(name = "IDaire_No")
    private String iDaireNo;

    @Column(name = "Iil_Ilce")
    private String iIlIlce;

    @Column(name = "IstirakciSayisi")
    private int istirakciSayisi;

    @Column(name = "Istirakciler1")
    private String istirakciler1;

    @Column(name = "Istirakciler2")
    private String istirakciler2;

    @Column(name = "Istirakciler3")
    private String istirakciler3;

    @Column(name = "Mukellefiyet")
    private String mukellefiyet;

    @Column(name = "GecikmeZammi")
    private boolean gecikmeZammi;

    @Column(name = "CevreSicilNo")
    private String cevreSicilNo;

    @Column(name = "IlanReklamSicilNo")
    private String ilanReklamSicilNo;

    @Column(name = "SuAboneNo")
    private String suAboneNo;

    @Column(name = "Emekli")
    private boolean emekli;

    @Column(name = "CiltNo")
    private String ciltNo;

    @Column(name = "Uyrugu")
    private String uyrugu;

    @Column(name = "Tel")
    private String tel;

    @Column(name = "SiraNo")
    private String siraNo;

    @Column(name = "NufKay")
    private String nufKay;

    @Column(name = "AileNo")
    private String aileNo;

    @Column(name = "VergiNo")
    private String vergiNo;

    @Column(name = "VergiDaire")
    private String vergiDaire;

    @Column(name = "TC_Kimlik")
    private String tcKimlik;

    @Column(name = "Sifre")
    private String sifre;

    @Column(name = "Web")
    private String web;

    @Column(name = "E_Mail")
    private String email;

    @Column(name = "Telefon")
    private String telefon;

    @Column(name = "CepTelefon")
    private String cepTelefon;

    @Column(name = "Aciklama")
    private String aciklama;

    @Column(name = "EIlce")
    private String eIlce;

    @Column(name = "EPostaNo")
    private String ePostaNo;

    @Column(name = "Soyadi")
    private String soyadi;

    @Column(name = "Adi")
    private String adi;

    @Column(name = "Unvan")
    private String unvan;

    @Column(name = "BolgeId")
    private int bolgeId;

    @Column(name = "EskiSicil")
    private String eskiSicil;

    @Column(name = "Logstr")
    private String logstr;

    // --- Getters & Setters ---
    public int getSicilNo() {
        return sicilNo;
    }
    public void setSicilNo(int sicilNo) {
        this.sicilNo = sicilNo;
    }
    public String getSoyadi2() {
        return soyadi2;
    }
    public void setSoyadi2(String soyadi2) {
        this.soyadi2 = soyadi2;
    }
    public String getAdi2() {
        return adi2;
    }
    public void setAdi2(String adi2) {
        this.adi2 = adi2;
    }

    public String getBabaAdi() {
        return babaAdi;
    }

    public void setBabaAdi(String babaAdi) {
        this.babaAdi = babaAdi;
    }

    public String getAnaAdi() {
        return anaAdi;
    }

    public void setAnaAdi(String anaAdi) {
        this.anaAdi = anaAdi;
    }

    public String getDogumYeri() {
        return dogumYeri;
    }

    public void setDogumYeri(String dogumYeri) {
        this.dogumYeri = dogumYeri;
    }

    public LocalDate getDogumTarihi() {
        return dogumTarihi;
    }

    public void setDogumTarihi(LocalDate dogumTarihi) {
        this.dogumTarihi = dogumTarihi;
    }

    public String geteMahalle() {
        return eMahalle;
    }

    public void seteMahalle(String eMahalle) {
        this.eMahalle = eMahalle;
    }

    public String geteCadSk() {
        return eCadSk;
    }

    public void seteCadSk(String eCadSk) {
        this.eCadSk = eCadSk;
    }

    public String geteKapiNo() {
        return eKapiNo;
    }

    public void seteKapiNo(String eKapiNo) {
        this.eKapiNo = eKapiNo;
    }

    public String geteDaireNo() {
        return eDaireNo;
    }

    public void seteDaireNo(String eDaireNo) {
        this.eDaireNo = eDaireNo;
    }

    public String geteIlIlce() {
        return eIlIlce;
    }

    public void seteIlIlce(String eIlIlce) {
        this.eIlIlce = eIlIlce;
    }

    public String getiMahalle() {
        return iMahalle;
    }

    public void setiMahalle(String iMahalle) {
        this.iMahalle = iMahalle;
    }

    public String getiCadSk() {
        return iCadSk;
    }

    public void setiCadSk(String iCadSk) {
        this.iCadSk = iCadSk;
    }

    public String getiKapiNo() {
        return iKapiNo;
    }

    public void setiKapiNo(String iKapiNo) {
        this.iKapiNo = iKapiNo;
    }

    public String getiDaireNo() {
        return iDaireNo;
    }

    public void setiDaireNo(String iDaireNo) {
        this.iDaireNo = iDaireNo;
    }

    public String getiIlIlce() {
        return iIlIlce;
    }

    public void setiIlIlce(String iIlIlce) {
        this.iIlIlce = iIlIlce;
    }

    public int getIstirakciSayisi() {
        return istirakciSayisi;
    }

    public void setIstirakciSayisi(int istirakciSayisi) {
        this.istirakciSayisi = istirakciSayisi;
    }

    public String getIstirakciler1() {
        return istirakciler1;
    }

    public void setIstirakciler1(String istirakciler1) {
        this.istirakciler1 = istirakciler1;
    }

    public String getIstirakciler2() {
        return istirakciler2;
    }

    public void setIstirakciler2(String istirakciler2) {
        this.istirakciler2 = istirakciler2;
    }

    public String getIstirakciler3() {
        return istirakciler3;
    }

    public void setIstirakciler3(String istirakciler3) {
        this.istirakciler3 = istirakciler3;
    }

    public String getMukellefiyet() {
        return mukellefiyet;
    }

    public void setMukellefiyet(String mukellefiyet) {
        this.mukellefiyet = mukellefiyet;
    }

    public boolean isGecikmeZammi() {
        return gecikmeZammi;
    }

    public void setGecikmeZammi(boolean gecikmeZammi) {
        this.gecikmeZammi = gecikmeZammi;
    }

    public String getCevreSicilNo() {
        return cevreSicilNo;
    }

    public void setCevreSicilNo(String cevreSicilNo) {
        this.cevreSicilNo = cevreSicilNo;
    }

    public String getIlanReklamSicilNo() {
        return ilanReklamSicilNo;
    }

    public void setIlanReklamSicilNo(String ilanReklamSicilNo) {
        this.ilanReklamSicilNo = ilanReklamSicilNo;
    }

    public String getSuAboneNo() {
        return suAboneNo;
    }

    public void setSuAboneNo(String suAboneNo) {
        this.suAboneNo = suAboneNo;
    }

    public boolean isEmekli() {
        return emekli;
    }

    public void setEmekli(boolean emekli) {
        this.emekli = emekli;
    }

    public String getCiltNo() {
        return ciltNo;
    }

    public void setCiltNo(String ciltNo) {
        this.ciltNo = ciltNo;
    }

    public String getUyrugu() {
        return uyrugu;
    }

    public void setUyrugu(String uyrugu) {
        this.uyrugu = uyrugu;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public String getSiraNo() {
        return siraNo;
    }

    public void setSiraNo(String siraNo) {
        this.siraNo = siraNo;
    }

    public String getNufKay() {
        return nufKay;
    }

    public void setNufKay(String nufKay) {
        this.nufKay = nufKay;
    }

    public String getAileNo() {
        return aileNo;
    }

    public void setAileNo(String aileNo) {
        this.aileNo = aileNo;
    }

    public String getVergiNo() {
        return vergiNo;
    }

    public void setVergiNo(String vergiNo) {
        this.vergiNo = vergiNo;
    }

    public String getVergiDaire() {
        return vergiDaire;
    }

    public void setVergiDaire(String vergiDaire) {
        this.vergiDaire = vergiDaire;
    }

    public String getTcKimlik() {
        return tcKimlik;
    }

    public void setTcKimlik(String tcKimlik) {
        this.tcKimlik = tcKimlik;
    }

    public String getSifre() {
        return sifre;
    }

    public void setSifre(String sifre) {
        this.sifre = sifre;
    }

    public String getWeb() {
        return web;
    }

    public void setWeb(String web) {
        this.web = web;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }

    public String getCepTelefon() {
        return cepTelefon;
    }

    public void setCepTelefon(String cepTelefon) {
        this.cepTelefon = cepTelefon;
    }

    public String getAciklama() {
        return aciklama;
    }

    public void setAciklama(String aciklama) {
        this.aciklama = aciklama;
    }

    public String geteIlce() {
        return eIlce;
    }

    public void seteIlce(String eIlce) {
        this.eIlce = eIlce;
    }

    public String getePostaNo() {
        return ePostaNo;
    }

    public void setePostaNo(String ePostaNo) {
        this.ePostaNo = ePostaNo;
    }

    public String getSoyadi() {
        return soyadi;
    }

    public void setSoyadi(String soyadi) {
        this.soyadi = soyadi;
    }

    public String getAdi() {
        return adi;
    }

    public void setAdi(String adi) {
        this.adi = adi;
    }

    public String getUnvan() {
        return unvan;
    }

    public void setUnvan(String unvan) {
        this.unvan = unvan;
    }

    public int getBolgeId() {
        return bolgeId;
    }

    public void setBolgeId(int bolgeId) {
        this.bolgeId = bolgeId;
    }

    public String getEskiSicil() {
        return eskiSicil;
    }

    public void setEskiSicil(String eskiSicil) {
        this.eskiSicil = eskiSicil;
    }

    public String getLogstr() {
        return logstr;
    }

    public void setLogstr(String logstr) {
        this.logstr = logstr;
    }

    public List<TAbone> getTaboneler() {
        return taboneler;
    }

    public void setTaboneler(List<TAbone> taboneler) {
        this.taboneler = taboneler;
    }

    @OneToMany(mappedBy = "sicil")
    private List<TAbone> taboneler;

}
