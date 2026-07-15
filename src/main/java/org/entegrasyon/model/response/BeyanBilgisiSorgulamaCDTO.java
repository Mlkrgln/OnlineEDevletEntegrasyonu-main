package org.entegrasyon.model.response;
import java.util.List;

public class BeyanBilgisiSorgulamaCDTO extends IslemSonucDTO{

    private List<BeyanBilgisiDTO> beyanListesi;

    public List<BeyanBilgisiDTO> getBeyanListesi() {
        return beyanListesi;
    }

    public void setBeyanListesi(List<BeyanBilgisiDTO> beyanListesi) {
        this.beyanListesi = beyanListesi;
    }
}
