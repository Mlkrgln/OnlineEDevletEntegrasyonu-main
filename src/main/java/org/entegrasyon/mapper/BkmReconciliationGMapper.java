package org.entegrasyon.mapper;

import org.entegrasyon.model.request.DoBankReconciliationGDTO;
import org.entegrasyon.model.request.DoGeneralReconciliationGDTO;
import org.entegrasyon.model.request.DoTransactionTypeAndBankReconciliationGDTO;
import org.entegrasyon.model.request.GetPaymentsByBankAndTransactionTypeGDTO;
import org.entegrasyon.utils.JAXBMapperUtil;
import org.entegrasyon.wsdlOdeme.v1_0.DoBankReconciliationRequestMessage;
import org.entegrasyon.wsdlOdeme.v1_0.DoGeneralReconciliationRequestMessage;
import org.entegrasyon.wsdlOdeme.v1_0.DoTransactionTypeAndBankReconciliationRequestMessage;
import org.entegrasyon.wsdlOdeme.v1_0.PaymentsByBankAndTransactionTypeRequestMessage;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;
import javax.xml.datatype.XMLGregorianCalendar;
import java.text.SimpleDateFormat;

@Mapper(componentModel = "default", uses = {JAXBMapperUtil.class})
public interface BkmReconciliationGMapper {

    BkmReconciliationGMapper INSTANCE = Mappers.getMapper(BkmReconciliationGMapper.class);

    // 1. DoGeneralReconciliation Mapping
    @Mapping(target = "gatewayMerchantId", source = "gatewayMerchantID")
    @Mapping(target = "date", source = "date", qualifiedByName = "xmlCalendarToString")
    @Mapping(target = "paymentChannel", source = "paymentChannel")
    @Mapping(target = "gatewayTotalCount", source = "gatewayTotalCount")
    @Mapping(target = "gatewayTotalAmount", source = "gatewayTotalAmount")
    DoGeneralReconciliationGDTO toGeneralRequestGDTO(DoGeneralReconciliationRequestMessage soap);

    // 2. DoBankReconciliation Mapping
    @Mapping(target = "gatewayMerchantId", source = "gatewayMerchantID")
    @Mapping(target = "date", source = "date", qualifiedByName = "xmlCalendarToString")
    @Mapping(target = "bankCode", source = "bankCode")
    @Mapping(target = "paymentChannel", source = "paymentChannel")
    @Mapping(target = "gatewayTotalCount", source = "gatewayTotalCount")
    @Mapping(target = "gatewayTotalAmount", source = "gatewayTotalAmount")
    DoBankReconciliationGDTO toBankRequestGDTO(DoBankReconciliationRequestMessage soap);

    // 3. DoTransactionTypeAndBankReconciliation Mapping
    @Mapping(target = "gatewayMerchantId", source = "gatewayMerchantID")
    @Mapping(target = "date", source = "date", qualifiedByName = "xmlCalendarToString")
    @Mapping(target = "transactionType", source = "transactionType")
    @Mapping(target = "bankCode", source = "bankCode")
    @Mapping(target = "paymentChannel", source = "paymentChannel")
    @Mapping(target = "gatewayTotalCount", source = "gatewayTotalCount")
    @Mapping(target = "gatewayTotalAmount", source = "gatewayTotalAmount")
    DoTransactionTypeAndBankReconciliationGDTO toTxAndBankRequestGDTO(DoTransactionTypeAndBankReconciliationRequestMessage soap);

    // 4. GetPaymentsByBankAndTransactionType Listeleme Mapping
    @Mapping(target = "gatewayMerchantId", source = "gatewayMerchantID")
    @Mapping(target = "transactionType", source = "transactionType")
    @Mapping(target = "paymentChannel", source = "paymentChannel")
    @Mapping(target = "bankCode", source = "bankCode")
    @Mapping(target = "date", source = "date", qualifiedByName = "xmlCalendarToString")
    @Mapping(target = "pageNumber", source = "pageNumber")
    GetPaymentsByBankAndTransactionTypeGDTO toListRequestGDTO(PaymentsByBankAndTransactionTypeRequestMessage soap);

    /**
     * XMLGregorianCalendar tipindeki tarihi dd.MM.yyyy String formatına çeviren MapStruct yardımcısı
     */
    @Named("xmlCalendarToString")
    default String xmlCalendarToString(XMLGregorianCalendar calendar) {
        if (calendar == null) {
            return null;
        }
        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");
        return sdf.format(calendar.toGregorianCalendar().getTime());
    }
}