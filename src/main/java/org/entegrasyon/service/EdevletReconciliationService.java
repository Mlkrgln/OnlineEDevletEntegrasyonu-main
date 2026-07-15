package org.entegrasyon.service;

import org.entegrasyon.wsdlOdeme.v1_0.*;

public interface EdevletReconciliationService {

    ReconciliationResponseMessage doGeneralReconciliation(DoGeneralReconciliationRequestMessage parameters);
    ReconciliationResponseMessage doBankReconciliation( DoBankReconciliationRequestMessage parameters);

    ReconciliationResponseMessage doTransactionTypeAndBankReconciliation (DoTransactionTypeAndBankReconciliationRequestMessage parameters);

    PaymentsByBankAndTransactionTypeResponseMessage getPaymentsByBankAndTransactionType(PaymentsByBankAndTransactionTypeRequestMessage parameters);

}
