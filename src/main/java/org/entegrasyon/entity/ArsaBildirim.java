package org.entegrasyon.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import javax.persistence.*;

@Entity
@Table(name = "ArsaBildirim")
public class ArsaBildirim {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Primary key

    @Column(name = "SicilNo")
    private int sicilNo;

    @Column(name = "Yil")
    private int yil;

    @Column(name = "Beyan")
    private String beyan;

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

    @Column(name = "ArsaYuzolcum2")
    private BigDecimal arsaYuzolcum2;

    @Column(name = "Hisse2")
    private BigDecimal hisse2;

    @Column(name = "Oran2")
    private BigDecimal oran2;

    @Column(name = "HisseArsa2")
    private BigDecimal hisseArsa2;

    @Column(name = "IktisapTarih")
    private LocalDate iktisapTarih;

    @Column(name = "KisitTarih")
    private LocalDate kisitTarih;

    @Column(name = "Beyan_Rayic")
    private BigDecimal beyanRayic;

    @Column(name = "Vergi_Muaf")
    private boolean vergiMuaf;

    @Column(name = "VT_Rayic_Bedel")
    private BigDecimal vtRayicBedel;

    @Column(name = "IlanArsaDeger2")
    private BigDecimal ilanArsaDeger2;

    @Column(name = "ArsaOlcum2")
    private BigDecimal arsaOlcum2;

    @Column(name = "AsgariDeger")
    private BigDecimal asgariDeger;

    @Column(name = "Birim1")
    private BigDecimal birim1;

    @Column(name = "Birim2")
    private BigDecimal birim2;

    @Column(name = "Birim3")
    private BigDecimal birim3;

    @Column(name = "Daimi")
    private BigDecimal daimi;

    @Column(name = "Gecici")
    private BigDecimal gecici;

    @Column(name = "Not1")
    private String not1;

    @Column(name = "MCilt")
    private String mCilt;

    @Column(name = "MSira")
    private String mSira;

    @Column(name = "BTarih")
    private LocalDate bTarih;

    @Column(name = "IslemKod")
    private String islemKod;

    @Column(name = "Not2")
    private String not2;

    @Column(name = "MKod2")
    private String mKod2;

    @Column(name = "CKod2")
    private String cKod2;

    @Column(name = "SKod2")
    private String sKod2;

    @Column(name = "Mevki")
    private String mevki;

    @Column(name = "BeyanYili")
    private int beyanYili;

    @Column(name = "Muaf5")
    private boolean muaf5;

    @Column(name = "Acik")
    private String acik;

    @Column(name = "KulNo")
    private String kulNo;

    @Column(name = "Bilgisayar")
    private String bilgisayar;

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
    public String getBeyan() {
        return beyan;
    }
    public void setBeyan(String beyan) {
        this.beyan = beyan;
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
    public BigDecimal getArsaYuzolcum2() {
        return arsaYuzolcum2;
    }
    public void setArsaYuzolcum2(BigDecimal arsaYuzolcum2) {
        this.arsaYuzolcum2 = arsaYuzolcum2;
    }
    public BigDecimal getHisse2() {
        return hisse2;
    }
    public void setHisse2(BigDecimal hisse2) {
        this.hisse2 = hisse2;
    }
    public BigDecimal getOran2() {
        return oran2;
    }
    public void setOran2(BigDecimal oran2) {
        this.oran2 = oran2;
    }
    public BigDecimal getHisseArsa2() {
        return hisseArsa2;
    }
    public void setHisseArsa2(BigDecimal hisseArsa2) {
        this.hisseArsa2 = hisseArsa2;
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
    public BigDecimal getIlanArsaDeger2() {
        return ilanArsaDeger2;
    }
    public void setIlanArsaDeger2(BigDecimal ilanArsaDeger2) {
        this.ilanArsaDeger2 = ilanArsaDeger2;
    }
    public BigDecimal getArsaOlcum2() {
        return arsaOlcum2;
    }
    public void setArsaOlcum2(BigDecimal arsaOlcum2) {
        this.arsaOlcum2 = arsaOlcum2;
    }
    public BigDecimal getAsgariDeger() {
        return asgariDeger;
    }
    public void setAsgariDeger(BigDecimal asgariDeger) {
        this.asgariDeger = asgariDeger;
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
    public BigDecimal getBirim3() {
        return birim3;
    }
    public void setBirim3(BigDecimal birim3) {
        this.birim3 = birim3;
    }
    public BigDecimal getDaimi() {
        return daimi;
    }
    public void setDaimi(BigDecimal daimi) {
        this.daimi = daimi;
    }
    public BigDecimal getGecici() {
        return gecici;
    }
    public void setGecici(BigDecimal gecici) {
        this.gecici = gecici;
    }
    public String getNot1() {
        return not1;
    }
    public void setNot1(String not1) {
        this.not1 = not1;
    }
    public String getMCilt() {
        return mCilt;
    }
    public void setMCilt(String mCilt) {
        this.mCilt = mCilt;
    }
    public String getMSira() {
        return mSira;
    }
    public void setMSira(String mSira) {
        this.mSira = mSira;
    }
    public LocalDate getBTarih() {
        return bTarih;
    }
    public void setBTarih(LocalDate bTarih) {
        this.bTarih = bTarih;
    }
    public String getIslemKod() {
        return islemKod;
    }
    public void setIslemKod(String islemKod) {
        this.islemKod = islemKod;
    }
    public BigDecimal getNot2() {
        return new BigDecimal(not2); // Eğer not2 sayısal ise; aksi halde String olarak tanımlayın.
    }
    public void setNot2(String not2) {
        this.not2 = not2;
    }
    public String getMKod2() {
        return mKod2;
    }
    public void setMKod2(String mKod2) {
        this.mKod2 = mKod2;
    }
    public String getCKod2() {
        return cKod2;
    }
    public void setCKod2(String cKod2) {
        this.cKod2 = cKod2;
    }
    public String getSKod2() {
        return sKod2;
    }
    public void setSKod2(String sKod2) {
        this.sKod2 = sKod2;
    }
    public String getMevki() {
        return mevki;
    }
    public void setMevki(String mevki) {
        this.mevki = mevki;
    }
    public int getBeyanYili() {
        return beyanYili;
    }
    public void setBeyanYili(int beyanYili) {
        this.beyanYili = beyanYili;
    }
    public boolean isMuaf5() {
        return muaf5;
    }
    public void setMuaf5(boolean muaf5) {
        this.muaf5 = muaf5;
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

    public String getmCilt() {
        return mCilt;
    }

    public void setmCilt(String mCilt) {
        this.mCilt = mCilt;
    }

    public String getsKod2() {
        return sKod2;
    }

    public void setsKod2(String sKod2) {
        this.sKod2 = sKod2;
    }

    public String getcKod2() {
        return cKod2;
    }

    public void setcKod2(String cKod2) {
        this.cKod2 = cKod2;
    }

    public String getmKod2() {
        return mKod2;
    }

    public void setmKod2(String mKod2) {
        this.mKod2 = mKod2;
    }

    public LocalDate getbTarih() {
        return bTarih;
    }

    public void setbTarih(LocalDate bTarih) {
        this.bTarih = bTarih;
    }

    public String getmSira() {
        return mSira;
    }

    public void setmSira(String mSira) {
        this.mSira = mSira;
    }
}
