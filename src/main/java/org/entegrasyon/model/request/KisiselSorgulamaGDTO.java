package org.entegrasyon.model.request;


public class KisiselSorgulamaGDTO extends SorguParametreDTO {

    protected String tcKimlikNo;

    protected AdinaIslemYapilanBilgileriDTO adinaIslemYapilanBilgileriDTO;

    public String getTcKimlikNo() {
        return tcKimlikNo;
    }
    public void setTcKimlikNo(String value) {
        this.tcKimlikNo = value;
    }

    public AdinaIslemYapilanBilgileriDTO getAdinaIslemYapilanBilgileriDTO() {
        return adinaIslemYapilanBilgileriDTO;
    }

    public void setAdinaIslemYapilanBilgileriDTO(AdinaIslemYapilanBilgileriDTO adinaIslemYapilanBilgileriDTO) {
        this.adinaIslemYapilanBilgileriDTO = adinaIslemYapilanBilgileriDTO;
    }
}
