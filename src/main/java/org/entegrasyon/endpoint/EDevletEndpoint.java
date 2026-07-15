package org.entegrasyon.endpoint;

import org.entegrasyon.repository.*;
import org.entegrasyon.service.*;
import org.entegrasyon.wsdl.BelediyePortTypeImpl;

import javax.xml.ws.Endpoint;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.entegrasyon.wsdlOdeme.v1_0.OnlineGatewayServicesImpl;

import java.io.File;

public class EDevletEndpoint {

    //private static final String SERVICE_URL = "https://online.kahta.bel.tr:443/OnlineEDevletEntegrasyonu/services/OnlineEDevlet";
//    private static final String SERVICE_URL = "http://localhost:8080/OnlineEDevletEntegrasyonu/services/OnlineEDevlet";
    private static final Logger logger = LogManager.getLogger(EDevletEndpoint.class);
    private static final String LOG_DIR = "logs";  // Log dizininin sabiti burada tanımlanıyor
    public static void start() {

        // Repository'leri oluştur
        SicilBilgisiSorgulaRepository sicilRepository = new SicilBilgisiSorgulaRepository();
        BorcBilgisiSorgulaRepository borcRepository = new BorcBilgisiSorgulaRepository();
        BeyanBilgisiSorgulaRepository beyanRepository = new BeyanBilgisiSorgulaRepository();
        TahakkukBilgisiSorgulaRepository tahakkukRepository = new TahakkukBilgisiSorgulaRepository();
        TahsilatBilgisiSorgulaRepository   tahsilatRepository = new TahsilatBilgisiSorgulaRepository();

        PreparePaymentOrderRepository preparePaymentOrderRepository = new PreparePaymentOrderRepository();
        NotifyPaymentRepository  notifyPaymentRepository = new NotifyPaymentRepository();
        GetMerchantPaymentDetailsRepository getMerchantPaymentDetailsRepository = new GetMerchantPaymentDetailsRepository();

        GunSonuYekunRepository gunSonuYekunRepository = new GunSonuYekunRepository();
        MutabakatRepository mutabakatRepository = new MutabakatRepository();

        DoGeneralReconciliationRepository doGeneralReconciliationRepository  = new DoGeneralReconciliationRepository( gunSonuYekunRepository,
                mutabakatRepository);
        DoBankReconciliationRepository doBankReconciliationRepository = new DoBankReconciliationRepository();
        DoTransactionTypeAndBankReconciliationRepository doTransactionTypeAndBankReconciliationRepository = new DoTransactionTypeAndBankReconciliationRepository();
        GetPaymentsByBankAndTransactionTypeRepository getPaymentsByBankAndTransactionTypeRepository = new GetPaymentsByBankAndTransactionTypeRepository();

        // Service katmanını oluştur
        EdevletService edevletService = new EdevletServiceImpl(sicilRepository, borcRepository, beyanRepository, tahakkukRepository, tahsilatRepository);
        EdevletPaymentService edevletPaymentService = new EdevletPaymentServiceImpl(preparePaymentOrderRepository,notifyPaymentRepository,getMerchantPaymentDetailsRepository);
        EdevletReconciliationService  edevletReconciliationService = new EdevletReconciliationServiceImpl(doGeneralReconciliationRepository,doBankReconciliationRepository,doTransactionTypeAndBankReconciliationRepository,getPaymentsByBankAndTransactionTypeRepository);

        // Endpoint implementasyonu
        BelediyePortTypeImpl portImpl = new BelediyePortTypeImpl(edevletService);
        OnlineGatewayServicesImpl gatewayImpl = new OnlineGatewayServicesImpl(edevletPaymentService, edevletReconciliationService);

        try {
            // Belediye WSDL servisi
            Endpoint belediyeEndpoint = Endpoint.create(portImpl);
            belediyeEndpoint.publish("https://online.sereflikochisar.bel.tr/OnlineEDevletEntegrasyonu/services/OnlineEDevlet");
            logger.info("OnlineEDevlet servisi başarıyla başlatıldı.");

            // Ödeme WSDL servisi
            Endpoint odemeEndpoint = Endpoint.create(gatewayImpl);
            odemeEndpoint.publish("https://online.sereflikochisar.bel.tr/OnlineEDevletEntegrasyonu/services/OnlineEDevletOdeme");
            logger.info("OnlineEDevletOdeme servisi başarıyla başlatıldı.");

        } catch (Exception e) {
            logger.error("SOAP Servisi başlatılırken hata oluştu: {}", e.getMessage());
        }
    }
}
