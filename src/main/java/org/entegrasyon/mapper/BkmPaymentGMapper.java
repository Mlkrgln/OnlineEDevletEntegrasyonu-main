package org.entegrasyon.mapper;

import org.entegrasyon.model.request.GetPaymentsByBankAndTransactionTypeGDTO;
import org.entegrasyon.utils.JAXBMapperUtil;
import org.entegrasyon.wsdlOdeme.v1_0.PaymentsByBankAndTransactionTypeRequestMessage;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(imports = JAXBMapperUtil.class)
public interface BkmPaymentGMapper {

    BkmPaymentGMapper INSTANCE = Mappers.getMapper(BkmPaymentGMapper.class);

    @Mapping(
            target = "date",
            expression = "java(JAXBMapperUtil.xmlGregorianCalendarToString(request.getDate()))"
    )
    @Mapping(target = "pageNumber",
            expression = "java((int) request.getPageNumber())")
    GetPaymentsByBankAndTransactionTypeGDTO toGetPaymentsByBankAndTransactionTypeGDTO(
            PaymentsByBankAndTransactionTypeRequestMessage request);
}