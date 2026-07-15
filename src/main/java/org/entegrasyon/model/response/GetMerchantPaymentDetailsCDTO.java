package org.entegrasyon.model.response;

import java.util.List;

public class GetMerchantPaymentDetailsCDTO extends OperationResultDTO {

    // e-Devlet'teki ArrayOfMerchantPaymentType yerine düz ve temiz Java Listesi kullanıyoruz
    private List<MerchantPaymentDTO> merchantPaymentList;

    // Getter ve Setter
    public List<MerchantPaymentDTO> getMerchantPaymentList() {
        return merchantPaymentList;
    }

    public void setMerchantPaymentList(List<MerchantPaymentDTO> merchantPaymentList) {
        this.merchantPaymentList = merchantPaymentList;
    }
}