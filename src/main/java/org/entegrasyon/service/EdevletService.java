package org.entegrasyon.service;

import org.entegrasyon.wsdl.*;

public interface EdevletService {

    SicilSorgulamaCType sicilSorgula(KisiselSorgulamaGType soapInput);
    BorcSorgulamaCType borcSorgula(KisiselSorgulamaGType soapInput);
    BeyanBilgileriSorgulamaCType beyanSorgula(KisiselSorgulamaGType soapInput);
    TahakkukSorgulamaCType tahakkuksorgula(TahakkukSorgulamaGType soapInput);
    TahsilatSorgulamaCType tahsilatSorgula(TahsilatSorgulamaGType soapInput);

}
