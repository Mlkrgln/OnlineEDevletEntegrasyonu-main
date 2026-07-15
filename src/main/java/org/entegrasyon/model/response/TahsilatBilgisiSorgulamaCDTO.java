package org.entegrasyon.model.response;

import java.util.List;

public class TahsilatBilgisiSorgulamaCDTO extends IslemSonucDTO{
    private List<TahsilatBilgisiDTO> tahsilatListesi;

    public List<TahsilatBilgisiDTO> getTahsilatListesi() {
        return tahsilatListesi;
    }

    public void setTahsilatListesi(List<TahsilatBilgisiDTO> tahsilatListesi) {
        this.tahsilatListesi = tahsilatListesi;
    }

}
