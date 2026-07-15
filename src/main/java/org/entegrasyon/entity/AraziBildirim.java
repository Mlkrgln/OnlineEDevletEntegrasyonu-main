package org.entegrasyon.entity;

import java.math.BigDecimal;
import javax.persistence.*;

@Entity
@Table(name = "AraziBildirim")
public class AraziBildirim {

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

    @Column(name = "Cilt")
    private String cilt;

    @Column(name = "Sahife")
    private String sahife;

    @Column(name = "AraziYuzolcum")
    private BigDecimal araziYuzolcum;

    @Column(name = "Hisse")
    private BigDecimal hisse;

    @Column(name = "Oran")
    private BigDecimal oran;

    @Column(name = "HisseArazi")
    private BigDecimal hisseArazi;

    @Column(name = "Beyan_Rayic")
    private BigDecimal beyanRayic;

    @Column(name = "Arazi_Olcum")
    private BigDecimal araziOlcum;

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
    public BigDecimal getAraziYuzolcum() {
        return araziYuzolcum;
    }
    public void setAraziYuzolcum(BigDecimal araziYuzolcum) {
        this.araziYuzolcum = araziYuzolcum;
    }
    public BigDecimal getHisse() {
        return hisse;
    }
    public void setHisse(BigDecimal hisse) {
        this.hisse = hisse;
    }
    public BigDecimal getOran() {
        return oran;
    }
    public void setOran(BigDecimal oran) {
        this.oran = oran;
    }
    public BigDecimal getHisseArazi() {
        return hisseArazi;
    }
    public void setHisseArazi(BigDecimal hisseArazi) {
        this.hisseArazi = hisseArazi;
    }
    public BigDecimal getBeyanRayic() {
        return beyanRayic;
    }
    public void setBeyanRayic(BigDecimal beyanRayic) {
        this.beyanRayic = beyanRayic;
    }
    public BigDecimal getAraziOlcum() {
        return araziOlcum;
    }
    public void setAraziOlcum(BigDecimal araziOlcum) {
        this.araziOlcum = araziOlcum;
    }

}
