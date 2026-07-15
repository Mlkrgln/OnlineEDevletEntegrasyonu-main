package org.entegrasyon.model.request;


public class AdinaIslemYapilanTuzelKisiBilgileriDTO {
    private String islemYapanYetkiTur;
    private String sicilNumarasi;
    private String unvan;
    private String vergiDairesi;
    private String vergiNumarasi;

    public String getIslemYapanYetkiTur() {
        return islemYapanYetkiTur;
    }

    public void setIslemYapanYetkiTur(String islemYapanYetkiTur) {
        this.islemYapanYetkiTur = islemYapanYetkiTur;
    }

    public String getSicilNumarasi() {
        return sicilNumarasi;
    }

    public void setSicilNumarasi(String sicilNumarasi) {
        this.sicilNumarasi = sicilNumarasi;
    }

    public String getUnvan() {
        return unvan;
    }

    public void setUnvan(String unvan) {
        this.unvan = unvan;
    }

    public String getVergiNumarasi() {
        return vergiNumarasi;
    }

    public void setVergiNumarasi(String vergiNumarasi) {
        this.vergiNumarasi = vergiNumarasi;
    }

    public String getVergiDairesi() {
        return vergiDairesi;
    }

    public void setVergiDairesi(String vergiDairesi) {
        this.vergiDairesi = vergiDairesi;
    }
}
