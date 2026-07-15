package org.entegrasyon.model.request;

public class BorcBilgisiSorgulamaGDTO extends SorguParametreDTO {
    private String tcKimlikNo;
    private AdinaIslemYapilanBilgileriDTO adinaIslemYapilanBilgileriDTO;

    public String getTcKimlikNo() {
        return tcKimlikNo;
    }

    public void setTcKimlikNo(String tcKimlikNo) {
        this.tcKimlikNo = tcKimlikNo;
    }

    public AdinaIslemYapilanBilgileriDTO getAdinaIslemYapilanBilgileriDTO() {
        return adinaIslemYapilanBilgileriDTO;
    }

    public void setAdinaIslemYapilanBilgileriDTO(AdinaIslemYapilanBilgileriDTO adinaIslemYapilanBilgileriDTO) {
        this.adinaIslemYapilanBilgileriDTO = adinaIslemYapilanBilgileriDTO;
    }
}
