package org.entegrasyon.model.request;

import org.entegrasyon.Enum.AdinaIslemYapilanTur;

public class AdinaIslemYapilanBilgileriDTO {
    private AdinaIslemYapilanDTO adinaIslemYapilanDTO;
    private String yetkiKontrolKodu;
    private AdinaIslemYapilanTur adinaIslemYapilanTur;

    public AdinaIslemYapilanDTO getAdinaIslemYapilanDTO() {
        return adinaIslemYapilanDTO;
    }

    public void setAdinaIslemYapilanDTO(AdinaIslemYapilanDTO adinaIslemYapilanDTO) {
        this.adinaIslemYapilanDTO = adinaIslemYapilanDTO;
    }

    public String getYetkiKontrolKodu() {
        return yetkiKontrolKodu;
    }

    public void setYetkiKontrolKodu(String yetkiKontrolKodu) {
        this.yetkiKontrolKodu = yetkiKontrolKodu;
    }

    public AdinaIslemYapilanTur getAdinaIslemYapilanTur() {
        return adinaIslemYapilanTur;
    }

    public void setAdinaIslemYapilanTur(AdinaIslemYapilanTur adinaIslemYapilanTur) {
        this.adinaIslemYapilanTur = adinaIslemYapilanTur;
    }
}
