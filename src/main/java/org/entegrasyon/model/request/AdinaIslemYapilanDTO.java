package org.entegrasyon.model.request;


public class AdinaIslemYapilanDTO {
    private AdinaIslemYapilanGercekKisiBilgileriDTO adinaIslemYapilanGercekKisiBilgileri;
    private AdinaIslemYapilanTuzelKisiBilgileriDTO adinaIslemYapilanTuzelKisiBilgileri;

    public AdinaIslemYapilanGercekKisiBilgileriDTO getAdinaIslemYapilanGercekKisiBilgileri() {
        return adinaIslemYapilanGercekKisiBilgileri;
    }

    public void setAdinaIslemYapilanGercekKisiBilgileri(AdinaIslemYapilanGercekKisiBilgileriDTO adinaIslemYapilanGercekKisiBilgileri) {
        this.adinaIslemYapilanGercekKisiBilgileri = adinaIslemYapilanGercekKisiBilgileri;
    }

    public AdinaIslemYapilanTuzelKisiBilgileriDTO getAdinaIslemYapilanTuzelKisiBilgileri() {
        return adinaIslemYapilanTuzelKisiBilgileri;
    }

    public void setAdinaIslemYapilanTuzelKisiBilgileri(AdinaIslemYapilanTuzelKisiBilgileriDTO adinaIslemYapilanTuzelKisiBilgileri) {
        this.adinaIslemYapilanTuzelKisiBilgileri = adinaIslemYapilanTuzelKisiBilgileri;
    }
}
