package org.entegrasyon.mapper;

import org.entegrasyon.model.response.BkmPaymentItemDTO;
import org.entegrasyon.model.response.BkmPaymentListCDTO;
import org.entegrasyon.wsdlOdeme.v1_0.ArrayOfPaymentDetail;
import org.entegrasyon.wsdlOdeme.v1_0.PaymentDetail;
import org.entegrasyon.wsdlOdeme.v1_0.PaymentsByBankAndTransactionTypeResponseMessage;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface BkmPaymentCMapper {

    BkmPaymentCMapper INSTANCE = Mappers.getMapper(BkmPaymentCMapper.class);

    @Mapping(target = "paymentList", source = "paymentList", qualifiedByName = "toArrayOfPaymentDetail")
    PaymentsByBankAndTransactionTypeResponseMessage toPaymentsByBankAndTransactionTypeResponse(
            BkmPaymentListCDTO dto);

    @Mapping(target = "reconciliationStatus",
            expression = "java(item.getReconciliationStatus() == null ? null : Integer.valueOf(item.getReconciliationStatus()))")
    @Mapping(target = "notificationStatus",
            expression = "java(item.getNotificationStatus() == null ? null : Integer.valueOf(item.getNotificationStatus()))")
    PaymentDetail toPaymentDetail(BkmPaymentItemDTO item);

    @Named("toArrayOfPaymentDetail")
    default ArrayOfPaymentDetail toArrayOfPaymentDetail(List<BkmPaymentItemDTO> list) {

        ArrayOfPaymentDetail array = new ArrayOfPaymentDetail();

        if (list != null) {
            for (BkmPaymentItemDTO item : list) {
                array.getDetails().add(toPaymentDetail(item));
            }
        }

        return array;
    }
}