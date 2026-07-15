package org.entegrasyon.entity;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "Sistem")
public class Sistem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer no;

    @Column(name = "Kurum")
    private String kurum;

    @Column(name = "KurumTanim", nullable = false)
    private String kurumTanim;

    @Column(name = "Sagoca")
    private String sagoca;

    @Column(name = "Il")
    private String il;

    @Column(name = "Ilce")
    private String ilce;

    @Column(name = "Koy")
    private String koy;

    @Column(name = "Tel")
    private String tel;

    @Column(name = "Baskan")
    private String baskan;

    @Lob
    @Column(name = "Logo")
    private byte[] logo;

    @Column(name = "Fax")
    private String fax;

    @Column(name = "Web")
    private String web;

    @Column(name = "EMail")
    private String email;

    @Column(name = "DokumanNo")
    private String dokumanNo;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "YayinTarihi")
    private Date yayinTarihi;

    @Lob
    @Column(name = "LogoISO")
    private byte[] logoISO;

    @Column(name = "KurumTip")
    private String kurumTip;

    @Column(name = "Ceza1", precision = 9, scale = 2)
    private BigDecimal ceza1;

    @Column(name = "Ceza2", precision = 9, scale = 2)
    private BigDecimal ceza2;

    @Column(name = "Cezaanlas1", precision = 9, scale = 2)
    private BigDecimal cezaanlas1;

    @Column(name = "Cezaanlas2", precision = 9, scale = 2)
    private BigDecimal cezaanlas2;

    @Column(name = "GenelBeyen")
    private Integer genelBeyen;

    @Column(name = "Banka")
    private String banka;

    @Column(name = "Bankano")
    private String bankano;

    @Column(name = "Ziya")
    private Double ziya;

    @Column(name = "Damga")
    private Double damga;

    @Column(name = "GelirKod")
    private Integer gelirKod;

    @Column(name = "Gecikmik")
    private BigDecimal gecikmik;

    @Column(name = "TahakNo")
    private Integer tahakNo;

    @Column(name = "TahsilNo")
    private Integer tahsilNo;

    @Column(name = "Kdv")
    private Integer kdv;

    @Column(name = "KurumKodTMY")
    private String kurumKodTMY;

    @Column(name = "IlIlceKodTMY")
    private String ilIlceKodTMY;

    @Column(name = "KurumAdres")
    private String kurumAdres;

    @Column(name = "ISOTib")
    private String isoTib;

    @Column(name = "ISOMalzemeIstek")
    private String isoMalzemeIstek;

    @Column(name = "ISOIhaleOnay")
    private String isoIhaleOnay;

    @Column(name = "ISOYakMaliyet")
    private String isoYakMaliyet;

    @Column(name = "ISOPiyFiyatAr")
    private String isoPiyFiyatAr;

    @Column(name = "ISOKomKarar")
    private String isoKomKarar;

    @Column(name = "ISOKomKabul")
    private String isoKomKabul;

    @Column(name = "ItaAmir")
    private String itaAmir;

    @Column(name = "Itaunvani")
    private String itaunvani;

    @Column(name = "Sayman")
    private String sayman;

    @Column(name = "Saymanunvani")
    private String saymanunvani;

    @Column(name = "TahMemuru")
    private String tahMemuru;

    @Column(name = "Tahunvani")
    private String tahunvani;

    @Column(name = "Muhad")
    private String muhad;

    @Column(name = "KPSUser")
    private String kpsUser;

    @Column(name = "KPSPassword")
    private String kpsPassword;

    @Column(name = "EdevletUser")
    private String edevletUser;

    @Column(name = "EdevletPassword")
    private String edevletPassword;

    @Column(name = "Sonno")
    private Integer sonno;

    @Column(name = "Beyantur")
    private Boolean beyantur;

    @Column(name = "MuhasebeBaskanOnay")
    private Boolean muhasebeBaskanOnay;

    @Column(name = "KPSLink1")
    private String kpsLink1;

    @Column(name = "KPSLink2")
    private String kpsLink2;

    @Column(name = "Token")
    private String token;

    @Column(name = "TakbisWSDL")
    private String takbisWSDL;

    @Column(name = "TakbisURL")
    private String takbisURL;

    @Column(name = "BuyukHarf")
    private Boolean buyukHarf;

    public Integer getNo() {
        return no;
    }

    public void setNo(Integer no) {
        this.no = no;
    }

    public String getKurum() {
        return kurum;
    }

    public void setKurum(String kurum) {
        this.kurum = kurum;
    }

    public String getKurumTanim() {
        return kurumTanim;
    }

    public void setKurumTanim(String kurumTanim) {
        this.kurumTanim = kurumTanim;
    }

    public String getSagoca() {
        return sagoca;
    }

    public void setSagoca(String sagoca) {
        this.sagoca = sagoca;
    }

    public String getIl() {
        return il;
    }

    public void setIl(String il) {
        this.il = il;
    }

    public String getIlce() {
        return ilce;
    }

    public void setIlce(String ilce) {
        this.ilce = ilce;
    }

    public String getKoy() {
        return koy;
    }

    public void setKoy(String koy) {
        this.koy = koy;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public String getBaskan() {
        return baskan;
    }

    public void setBaskan(String baskan) {
        this.baskan = baskan;
    }

    public byte[] getLogo() {
        return logo;
    }

    public void setLogo(byte[] logo) {
        this.logo = logo;
    }

    public String getFax() {
        return fax;
    }

    public void setFax(String fax) {
        this.fax = fax;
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

    public String getDokumanNo() {
        return dokumanNo;
    }

    public void setDokumanNo(String dokumanNo) {
        this.dokumanNo = dokumanNo;
    }

    public Date getYayinTarihi() {
        return yayinTarihi;
    }

    public void setYayinTarihi(Date yayinTarihi) {
        this.yayinTarihi = yayinTarihi;
    }

    public byte[] getLogoISO() {
        return logoISO;
    }

    public void setLogoISO(byte[] logoISO) {
        this.logoISO = logoISO;
    }

    public String getKurumTip() {
        return kurumTip;
    }

    public void setKurumTip(String kurumTip) {
        this.kurumTip = kurumTip;
    }

    public BigDecimal getCeza1() {
        return ceza1;
    }

    public void setCeza1(BigDecimal ceza1) {
        this.ceza1 = ceza1;
    }

    public BigDecimal getCeza2() {
        return ceza2;
    }

    public void setCeza2(BigDecimal ceza2) {
        this.ceza2 = ceza2;
    }

    public BigDecimal getCezaanlas1() {
        return cezaanlas1;
    }

    public void setCezaanlas1(BigDecimal cezaanlas1) {
        this.cezaanlas1 = cezaanlas1;
    }

    public BigDecimal getCezaanlas2() {
        return cezaanlas2;
    }

    public void setCezaanlas2(BigDecimal cezaanlas2) {
        this.cezaanlas2 = cezaanlas2;
    }

    public Integer getGenelBeyen() {
        return genelBeyen;
    }

    public void setGenelBeyen(Integer genelBeyen) {
        this.genelBeyen = genelBeyen;
    }

    public String getBanka() {
        return banka;
    }

    public void setBanka(String banka) {
        this.banka = banka;
    }

    public String getBankano() {
        return bankano;
    }

    public void setBankano(String bankano) {
        this.bankano = bankano;
    }

    public Double getZiya() {
        return ziya;
    }

    public void setZiya(Double ziya) {
        this.ziya = ziya;
    }

    public Double getDamga() {
        return damga;
    }

    public void setDamga(Double damga) {
        this.damga = damga;
    }

    public Integer getGelirKod() {
        return gelirKod;
    }

    public void setGelirKod(Integer gelirKod) {
        this.gelirKod = gelirKod;
    }

    public BigDecimal getGecikmik() {
        return gecikmik;
    }

    public void setGecikmik(BigDecimal gecikmik) {
        this.gecikmik = gecikmik;
    }

    public Integer getTahakNo() {
        return tahakNo;
    }

    public void setTahakNo(Integer tahakNo) {
        this.tahakNo = tahakNo;
    }

    public Integer getTahsilNo() {
        return tahsilNo;
    }

    public void setTahsilNo(Integer tahsilNo) {
        this.tahsilNo = tahsilNo;
    }

    public Integer getKdv() {
        return kdv;
    }

    public void setKdv(Integer kdv) {
        this.kdv = kdv;
    }

    public String getKurumKodTMY() {
        return kurumKodTMY;
    }

    public void setKurumKodTMY(String kurumKodTMY) {
        this.kurumKodTMY = kurumKodTMY;
    }

    public String getIlIlceKodTMY() {
        return ilIlceKodTMY;
    }

    public void setIlIlceKodTMY(String ilIlceKodTMY) {
        this.ilIlceKodTMY = ilIlceKodTMY;
    }

    public String getKurumAdres() {
        return kurumAdres;
    }

    public void setKurumAdres(String kurumAdres) {
        this.kurumAdres = kurumAdres;
    }

    public String getIsoTib() {
        return isoTib;
    }

    public void setIsoTib(String isoTib) {
        this.isoTib = isoTib;
    }

    public String getIsoMalzemeIstek() {
        return isoMalzemeIstek;
    }

    public void setIsoMalzemeIstek(String isoMalzemeIstek) {
        this.isoMalzemeIstek = isoMalzemeIstek;
    }

    public String getIsoIhaleOnay() {
        return isoIhaleOnay;
    }

    public void setIsoIhaleOnay(String isoIhaleOnay) {
        this.isoIhaleOnay = isoIhaleOnay;
    }

    public String getIsoYakMaliyet() {
        return isoYakMaliyet;
    }

    public void setIsoYakMaliyet(String isoYakMaliyet) {
        this.isoYakMaliyet = isoYakMaliyet;
    }

    public String getIsoPiyFiyatAr() {
        return isoPiyFiyatAr;
    }

    public void setIsoPiyFiyatAr(String isoPiyFiyatAr) {
        this.isoPiyFiyatAr = isoPiyFiyatAr;
    }

    public String getIsoKomKarar() {
        return isoKomKarar;
    }

    public void setIsoKomKarar(String isoKomKarar) {
        this.isoKomKarar = isoKomKarar;
    }

    public String getIsoKomKabul() {
        return isoKomKabul;
    }

    public void setIsoKomKabul(String isoKomKabul) {
        this.isoKomKabul = isoKomKabul;
    }

    public String getItaAmir() {
        return itaAmir;
    }

    public void setItaAmir(String itaAmir) {
        this.itaAmir = itaAmir;
    }

    public String getItaunvani() {
        return itaunvani;
    }

    public void setItaunvani(String itaunvani) {
        this.itaunvani = itaunvani;
    }

    public String getSayman() {
        return sayman;
    }

    public void setSayman(String sayman) {
        this.sayman = sayman;
    }

    public String getSaymanunvani() {
        return saymanunvani;
    }

    public void setSaymanunvani(String saymanunvani) {
        this.saymanunvani = saymanunvani;
    }

    public String getTahMemuru() {
        return tahMemuru;
    }

    public void setTahMemuru(String tahMemuru) {
        this.tahMemuru = tahMemuru;
    }

    public String getTahunvani() {
        return tahunvani;
    }

    public void setTahunvani(String tahunvani) {
        this.tahunvani = tahunvani;
    }

    public String getMuhad() {
        return muhad;
    }

    public void setMuhad(String muhad) {
        this.muhad = muhad;
    }

    public String getKpsUser() {
        return kpsUser;
    }

    public void setKpsUser(String kpsUser) {
        this.kpsUser = kpsUser;
    }

    public String getKpsPassword() {
        return kpsPassword;
    }

    public void setKpsPassword(String kpsPassword) {
        this.kpsPassword = kpsPassword;
    }

    public String getEdevletUser() {
        return edevletUser;
    }

    public void setEdevletUser(String edevletUser) {
        this.edevletUser = edevletUser;
    }

    public String getEdevletPassword() {
        return edevletPassword;
    }

    public void setEdevletPassword(String edevletPassword) {
        this.edevletPassword = edevletPassword;
    }

    public Integer getSonno() {
        return sonno;
    }

    public void setSonno(Integer sonno) {
        this.sonno = sonno;
    }

    public Boolean getBeyantur() {
        return beyantur;
    }

    public void setBeyantur(Boolean beyantur) {
        this.beyantur = beyantur;
    }

    public Boolean getMuhasebeBaskanOnay() {
        return muhasebeBaskanOnay;
    }

    public void setMuhasebeBaskanOnay(Boolean muhasebeBaskanOnay) {
        this.muhasebeBaskanOnay = muhasebeBaskanOnay;
    }

    public String getKpsLink1() {
        return kpsLink1;
    }

    public void setKpsLink1(String kpsLink1) {
        this.kpsLink1 = kpsLink1;
    }

    public String getKpsLink2() {
        return kpsLink2;
    }

    public void setKpsLink2(String kpsLink2) {
        this.kpsLink2 = kpsLink2;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getTakbisWSDL() {
        return takbisWSDL;
    }

    public void setTakbisWSDL(String takbisWSDL) {
        this.takbisWSDL = takbisWSDL;
    }

    public String getTakbisURL() {
        return takbisURL;
    }

    public void setTakbisURL(String takbisURL) {
        this.takbisURL = takbisURL;
    }

    public Boolean getBuyukHarf() {
        return buyukHarf;
    }

    public void setBuyukHarf(Boolean buyukHarf) {
        this.buyukHarf = buyukHarf;
    }
}
