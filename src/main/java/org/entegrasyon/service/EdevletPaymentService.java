package org.entegrasyon.service;

import org.entegrasyon.wsdlOdeme.v1.GetMerchantPaymentDetailsCType;
import org.entegrasyon.wsdlOdeme.v1.GetMerchantPaymentDetailsGType;
import org.entegrasyon.wsdlOdeme.v1.PreparePaymentOrderCType;
import org.entegrasyon.wsdlOdeme.v1.PreparePaymentOrderGType;
import org.entegrasyon.wsdlOdeme.v1_0.NotifyPaymentRequestMessage;
import org.entegrasyon.wsdlOdeme.v1_0.NotifyPaymentResponseMessage;

public interface EdevletPaymentService {

    PreparePaymentOrderCType preparePaymentOrder(PreparePaymentOrderGType parameters);

    NotifyPaymentResponseMessage  notifyPayment(NotifyPaymentRequestMessage parameters);

    GetMerchantPaymentDetailsCType getMerchantPaymentDetails(GetMerchantPaymentDetailsGType parameters);
}
