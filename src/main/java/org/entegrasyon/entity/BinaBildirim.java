package org.entegrasyon.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import javax.persistence.*;

@Entity
@Table(name = "BinaBildirim")
public class BinaBildirim {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Primary key

    @Column(name = "SicilNo")
    private int sicilNo;

    @Column(name = "Yil")
    private int yil;

    @Column(name = "BeyanAdet")
    private int beyanAdet;

    @Column(name = "Kod")
    private String kod;

    @Column(name = "Belediye")
    private String belediye;

    @Column(name = "KoyMah2")
    private String koyMah2;

    @Column(name = "Cad2")
    private String cad2;

    @Column(name = "Sokak2")
    private String sokak2;

    @Column(name = "KapiDaire")
    private String kapiDaire;

    @Column(name = "PaftaNo2")
    private String paftaNo2;

    @Column(name = "Ada2")
    private String ada2;

    @Column(name = "Parsel2")
    private String parsel2;

    @Column(name = "Cilt")
    private String cilt;

    @Column(name = "Sahife")
    private String sahife;

    @Column(name = "ArsaAlani2")
    private BigDecimal arsaAlani2;

    @Column(name = "ArsaPayOran2")
    private BigDecimal arsaPayOran2;

    @Column(name = "Oran2")
    private BigDecimal oran2;

    @Column(name = "ArsaPay2")
    private BigDecimal arsaPay2;

    @Column(name = "InsaatTur2")
    private String insaatTur2;

    @Column(name = "InsaatSinif2")
    private String insaatSinif2;

    @Column(name = "KullanisSekli2")
    private String kullanisSekli2;

    @Column(name = "BitimTarihi")
    private LocalDate bitimTarihi;

    @Column(name = "IktisapTarih")
    private LocalDate iktisapTarih;

    @Column(name = "KisitTarih")
    private LocalDate kisitTarih;

    @Column(name = "MuafYilSure")
    private int muafYilSure;

    @Column(name = "HisseNispet")
    private BigDecimal hisseNispet;

    @Column(name = "Nispet")
    private BigDecimal nispet;

    @Column(name = "Beyan_Rayic")
    private BigDecimal beyanRayic;

    @Column(name = "Vergi_Muaf")
    private boolean vergiMuaf;

    @Column(name = "VT_Rayic_Bedel")
    private BigDecimal vtRayicBedel;

    @Column(name = "Asansor")
    private boolean asansor;

    @Column(name = "Kalorifer")
    private boolean kalorifer;

    @Column(name = "Birim1")
    private BigDecimal birim1;

    @Column(name = "Birim2")
    private BigDecimal birim2;

    @Column(name = "Birim32")
    private BigDecimal birim32;

    @Column(name = "Birim4")
    private BigDecimal birim4;

    @Column(name = "Birim5")
    private BigDecimal birim5;

    @Column(name = "Birim6")
    private BigDecimal birim6;

    @Column(name = "Not1")
    private String not1;

    @Column(name = "Emekli")
    private boolean emekli;

    @Column(name = "BTarih")
    private LocalDate bTarih;

    @Column(name = "Asgari")
    private BigDecimal asgari;

    @Column(name = "MCilt")
    private String mCilt;

    @Column(name = "MSira")
    private String mSira;

    @Column(name = "IslemKod")
    private String islemKod;

    @Column(name = "In12")
    private BigDecimal in12;

    @Column(name = "In22")
    private BigDecimal in22;

    @Column(name = "In32")
    private BigDecimal in32;

    @Column(name = "MKod2")
    private String mKod2;

    @Column(name = "CKod2")
    private String cKod2;

    @Column(name = "SKod2")
    private String sKod2;

    @Column(name = "A202")
    private BigDecimal a202;

    @Column(name = "A21")
    private BigDecimal a21;

    @Column(name = "A19")
    private BigDecimal a19;

    @Column(name = "A22")
    private BigDecimal a22;

    @Column(name = "A23")
    private BigDecimal a23;

    @Column(name = "A24")
    private BigDecimal a24;

    @Column(name = "A25")
    private BigDecimal a25;

    @Column(name = "A26")
    private BigDecimal a26;

    @Column(name = "A27")
    private BigDecimal a27;

    @Column(name = "A28")
    private BigDecimal a28;

    @Column(name = "Daimi")
    private boolean daimi;

    @Column(name = "Muaf5")
    private boolean muaf5;

    @Column(name = "BeyanYili")
    private int beyanYili;

    @Column(name = "Acik")
    private String acik;

    @Column(name = "KulNo")
    private String kulNo;

    @Column(name = "Bilgisayar")
    private String bilgisayar;

    @Column(name = "Satistar")
    private String satistar;

    @Column(name = "Resim")
    private String resim;

    @Column(name = "KoyMah")
    private String koyMah;

    @Column(name = "Cad")
    private String cad;

    @Column(name = "Sokak")
    private String sokak;

    @Column(name = "Pafta_No")
    private String paftaNo;

    @Column(name = "Ada")
    private String ada;

    @Column(name = "Parsel")
    private String parsel;

    @Column(name = "ArsaAlani")
    private BigDecimal arsaAlani;

    @Column(name = "ArsaPayOran")
    private BigDecimal arsaPayOran;

    @Column(name = "Oran")
    private BigDecimal oran;

    @Column(name = "ArsaPay")
    private BigDecimal arsaPay;

    @Column(name = "InsaatTur")
    private String insaatTur;

    @Column(name = "InsaatSinif")
    private String insaatSinif;

    @Column(name = "KullanisSekli")
    private String kullanisSekli;

    @Column(name = "Birim3")
    private BigDecimal birim3;

    @Column(name = "In1")
    private BigDecimal in1;

    @Column(name = "In2")
    private BigDecimal in2;

    @Column(name = "In3")
    private BigDecimal in3;

    @Column(name = "MKod")
    private String mKod;

    @Column(name = "CKod")
    private String cKod;

    @Column(name = "SKod")
    private String sKod;

    @Column(name = "A20")
    private BigDecimal a20;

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
    public int getYil() {
        return yil;
    }
    public void setYil(int yil) {
        this.yil = yil;
    }
    public int getBeyanAdet() {
        return beyanAdet;
    }
    public void setBeyanAdet(int beyanAdet) {
        this.beyanAdet = beyanAdet;
    }
    public String getKod() {
        return kod;
    }
    public void setKod(String kod) {
        this.kod = kod;
    }

    public String getBelediye() {
        return belediye;
    }

    public void setBelediye(String belediye) {
        this.belediye = belediye;
    }

    public String getKoyMah2() {
        return koyMah2;
    }

    public void setKoyMah2(String koyMah2) {
        this.koyMah2 = koyMah2;
    }

    public String getCad2() {
        return cad2;
    }

    public void setCad2(String cad2) {
        this.cad2 = cad2;
    }

    public String getSokak2() {
        return sokak2;
    }

    public void setSokak2(String sokak2) {
        this.sokak2 = sokak2;
    }

    public String getKapiDaire() {
        return kapiDaire;
    }

    public void setKapiDaire(String kapiDaire) {
        this.kapiDaire = kapiDaire;
    }

    public String getPaftaNo2() {
        return paftaNo2;
    }

    public void setPaftaNo2(String paftaNo2) {
        this.paftaNo2 = paftaNo2;
    }

    public String getAda2() {
        return ada2;
    }

    public void setAda2(String ada2) {
        this.ada2 = ada2;
    }

    public String getParsel2() {
        return parsel2;
    }

    public void setParsel2(String parsel2) {
        this.parsel2 = parsel2;
    }

    public String getCilt() {
        return cilt;
    }

    public void setCilt(String cilt) {
        this.cilt = cilt;
    }

    public String getSahife() {
        return sahife;
    }

    public void setSahife(String sahife) {
        this.sahife = sahife;
    }

    public BigDecimal getArsaAlani2() {
        return arsaAlani2;
    }

    public void setArsaAlani2(BigDecimal arsaAlani2) {
        this.arsaAlani2 = arsaAlani2;
    }

    public BigDecimal getArsaPayOran2() {
        return arsaPayOran2;
    }

    public void setArsaPayOran2(BigDecimal arsaPayOran2) {
        this.arsaPayOran2 = arsaPayOran2;
    }

    public BigDecimal getOran2() {
        return oran2;
    }

    public void setOran2(BigDecimal oran2) {
        this.oran2 = oran2;
    }

    public BigDecimal getArsaPay2() {
        return arsaPay2;
    }

    public void setArsaPay2(BigDecimal arsaPay2) {
        this.arsaPay2 = arsaPay2;
    }

    public String getInsaatTur2() {
        return insaatTur2;
    }

    public void setInsaatTur2(String insaatTur2) {
        this.insaatTur2 = insaatTur2;
    }

    public String getInsaatSinif2() {
        return insaatSinif2;
    }

    public void setInsaatSinif2(String insaatSinif2) {
        this.insaatSinif2 = insaatSinif2;
    }

    public String getKullanisSekli2() {
        return kullanisSekli2;
    }

    public void setKullanisSekli2(String kullanisSekli2) {
        this.kullanisSekli2 = kullanisSekli2;
    }

    public LocalDate getBitimTarihi() {
        return bitimTarihi;
    }

    public void setBitimTarihi(LocalDate bitimTarihi) {
        this.bitimTarihi = bitimTarihi;
    }

    public LocalDate getIktisapTarih() {
        return iktisapTarih;
    }

    public void setIktisapTarih(LocalDate iktisapTarih) {
        this.iktisapTarih = iktisapTarih;
    }

    public LocalDate getKisitTarih() {
        return kisitTarih;
    }

    public void setKisitTarih(LocalDate kisitTarih) {
        this.kisitTarih = kisitTarih;
    }

    public int getMuafYilSure() {
        return muafYilSure;
    }

    public void setMuafYilSure(int muafYilSure) {
        this.muafYilSure = muafYilSure;
    }

    public BigDecimal getHisseNispet() {
        return hisseNispet;
    }

    public void setHisseNispet(BigDecimal hisseNispet) {
        this.hisseNispet = hisseNispet;
    }

    public BigDecimal getNispet() {
        return nispet;
    }

    public void setNispet(BigDecimal nispet) {
        this.nispet = nispet;
    }

    public BigDecimal getBeyanRayic() {
        return beyanRayic;
    }

    public void setBeyanRayic(BigDecimal beyanRayic) {
        this.beyanRayic = beyanRayic;
    }

    public boolean isVergiMuaf() {
        return vergiMuaf;
    }

    public void setVergiMuaf(boolean vergiMuaf) {
        this.vergiMuaf = vergiMuaf;
    }

    public BigDecimal getVtRayicBedel() {
        return vtRayicBedel;
    }

    public void setVtRayicBedel(BigDecimal vtRayicBedel) {
        this.vtRayicBedel = vtRayicBedel;
    }

    public boolean isAsansor() {
        return asansor;
    }

    public void setAsansor(boolean asansor) {
        this.asansor = asansor;
    }

    public boolean isKalorifer() {
        return kalorifer;
    }

    public void setKalorifer(boolean kalorifer) {
        this.kalorifer = kalorifer;
    }

    public BigDecimal getBirim1() {
        return birim1;
    }

    public void setBirim1(BigDecimal birim1) {
        this.birim1 = birim1;
    }

    public BigDecimal getBirim2() {
        return birim2;
    }

    public void setBirim2(BigDecimal birim2) {
        this.birim2 = birim2;
    }

    public BigDecimal getBirim32() {
        return birim32;
    }

    public void setBirim32(BigDecimal birim32) {
        this.birim32 = birim32;
    }

    public BigDecimal getBirim4() {
        return birim4;
    }

    public void setBirim4(BigDecimal birim4) {
        this.birim4 = birim4;
    }

    public BigDecimal getBirim5() {
        return birim5;
    }

    public void setBirim5(BigDecimal birim5) {
        this.birim5 = birim5;
    }

    public BigDecimal getBirim6() {
        return birim6;
    }

    public void setBirim6(BigDecimal birim6) {
        this.birim6 = birim6;
    }

    public String getNot1() {
        return not1;
    }

    public void setNot1(String not1) {
        this.not1 = not1;
    }

    public boolean isEmekli() {
        return emekli;
    }

    public void setEmekli(boolean emekli) {
        this.emekli = emekli;
    }

    public LocalDate getbTarih() {
        return bTarih;
    }

    public void setbTarih(LocalDate bTarih) {
        this.bTarih = bTarih;
    }

    public BigDecimal getAsgari() {
        return asgari;
    }

    public void setAsgari(BigDecimal asgari) {
        this.asgari = asgari;
    }

    public String getmCilt() {
        return mCilt;
    }

    public void setmCilt(String mCilt) {
        this.mCilt = mCilt;
    }

    public String getmSira() {
        return mSira;
    }

    public void setmSira(String mSira) {
        this.mSira = mSira;
    }

    public String getIslemKod() {
        return islemKod;
    }

    public void setIslemKod(String islemKod) {
        this.islemKod = islemKod;
    }

    public BigDecimal getIn12() {
        return in12;
    }

    public void setIn12(BigDecimal in12) {
        this.in12 = in12;
    }

    public BigDecimal getIn22() {
        return in22;
    }

    public void setIn22(BigDecimal in22) {
        this.in22 = in22;
    }

    public BigDecimal getIn32() {
        return in32;
    }

    public void setIn32(BigDecimal in32) {
        this.in32 = in32;
    }

    public String getmKod2() {
        return mKod2;
    }

    public void setmKod2(String mKod2) {
        this.mKod2 = mKod2;
    }

    public String getcKod2() {
        return cKod2;
    }

    public void setcKod2(String cKod2) {
        this.cKod2 = cKod2;
    }

    public String getsKod2() {
        return sKod2;
    }

    public void setsKod2(String sKod2) {
        this.sKod2 = sKod2;
    }

    public BigDecimal getA202() {
        return a202;
    }

    public void setA202(BigDecimal a202) {
        this.a202 = a202;
    }

    public BigDecimal getA21() {
        return a21;
    }

    public void setA21(BigDecimal a21) {
        this.a21 = a21;
    }

    public BigDecimal getA19() {
        return a19;
    }

    public void setA19(BigDecimal a19) {
        this.a19 = a19;
    }

    public BigDecimal getA22() {
        return a22;
    }

    public void setA22(BigDecimal a22) {
        this.a22 = a22;
    }

    public BigDecimal getA23() {
        return a23;
    }

    public void setA23(BigDecimal a23) {
        this.a23 = a23;
    }

    public BigDecimal getA24() {
        return a24;
    }

    public void setA24(BigDecimal a24) {
        this.a24 = a24;
    }

    public BigDecimal getA25() {
        return a25;
    }

    public void setA25(BigDecimal a25) {
        this.a25 = a25;
    }

    public BigDecimal getA26() {
        return a26;
    }

    public void setA26(BigDecimal a26) {
        this.a26 = a26;
    }

    public BigDecimal getA27() {
        return a27;
    }

    public void setA27(BigDecimal a27) {
        this.a27 = a27;
    }

    public BigDecimal getA28() {
        return a28;
    }

    public void setA28(BigDecimal a28) {
        this.a28 = a28;
    }

    public boolean isDaimi() {
        return daimi;
    }

    public void setDaimi(boolean daimi) {
        this.daimi = daimi;
    }

    public boolean isMuaf5() {
        return muaf5;
    }

    public void setMuaf5(boolean muaf5) {
        this.muaf5 = muaf5;
    }

    public int getBeyanYili() {
        return beyanYili;
    }

    public void setBeyanYili(int beyanYili) {
        this.beyanYili = beyanYili;
    }

    public String getAcik() {
        return acik;
    }

    public void setAcik(String acik) {
        this.acik = acik;
    }

    public String getKulNo() {
        return kulNo;
    }

    public void setKulNo(String kulNo) {
        this.kulNo = kulNo;
    }

    public String getBilgisayar() {
        return bilgisayar;
    }

    public void setBilgisayar(String bilgisayar) {
        this.bilgisayar = bilgisayar;
    }

    public String getSatistar() {
        return satistar;
    }

    public void setSatistar(String satistar) {
        this.satistar = satistar;
    }

    public String getResim() {
        return resim;
    }

    public void setResim(String resim) {
        this.resim = resim;
    }

    public String getKoyMah() {
        return koyMah;
    }

    public void setKoyMah(String koyMah) {
        this.koyMah = koyMah;
    }

    public String getCad() {
        return cad;
    }

    public void setCad(String cad) {
        this.cad = cad;
    }

    public String getSokak() {
        return sokak;
    }

    public void setSokak(String sokak) {
        this.sokak = sokak;
    }

    public String getPaftaNo() {
        return paftaNo;
    }

    public void setPaftaNo(String paftaNo) {
        this.paftaNo = paftaNo;
    }

    public String getAda() {
        return ada;
    }

    public void setAda(String ada) {
        this.ada = ada;
    }

    public String getParsel() {
        return parsel;
    }

    public void setParsel(String parsel) {
        this.parsel = parsel;
    }

    public BigDecimal getArsaAlani() {
        return arsaAlani;
    }

    public void setArsaAlani(BigDecimal arsaAlani) {
        this.arsaAlani = arsaAlani;
    }

    public BigDecimal getArsaPayOran() {
        return arsaPayOran;
    }

    public void setArsaPayOran(BigDecimal arsaPayOran) {
        this.arsaPayOran = arsaPayOran;
    }

    public BigDecimal getOran() {
        return oran;
    }

    public void setOran(BigDecimal oran) {
        this.oran = oran;
    }

    public BigDecimal getArsaPay() {
        return arsaPay;
    }

    public void setArsaPay(BigDecimal arsaPay) {
        this.arsaPay = arsaPay;
    }

    public String getInsaatTur() {
        return insaatTur;
    }

    public void setInsaatTur(String insaatTur) {
        this.insaatTur = insaatTur;
    }

    public String getInsaatSinif() {
        return insaatSinif;
    }

    public void setInsaatSinif(String insaatSinif) {
        this.insaatSinif = insaatSinif;
    }

    public String getKullanisSekli() {
        return kullanisSekli;
    }

    public void setKullanisSekli(String kullanisSekli) {
        this.kullanisSekli = kullanisSekli;
    }

    public BigDecimal getBirim3() {
        return birim3;
    }

    public void setBirim3(BigDecimal birim3) {
        this.birim3 = birim3;
    }

    public BigDecimal getIn1() {
        return in1;
    }

    public void setIn1(BigDecimal in1) {
        this.in1 = in1;
    }

    public BigDecimal getIn2() {
        return in2;
    }

    public void setIn2(BigDecimal in2) {
        this.in2 = in2;
    }

    public BigDecimal getIn3() {
        return in3;
    }

    public void setIn3(BigDecimal in3) {
        this.in3 = in3;
    }

    public String getmKod() {
        return mKod;
    }

    public void setmKod(String mKod) {
        this.mKod = mKod;
    }

    public String getcKod() {
        return cKod;
    }

    public void setcKod(String cKod) {
        this.cKod = cKod;
    }

    public String getsKod() {
        return sKod;
    }

    public void setsKod(String sKod) {
        this.sKod = sKod;
    }

    public BigDecimal getA20() {
        return a20;
    }

    public void setA20(BigDecimal a20) {
        this.a20 = a20;
    }
}
