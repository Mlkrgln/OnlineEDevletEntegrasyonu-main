package org.entegrasyon.mapper;

import org.entegrasyon.model.request.PreparePaymentOrderGDTO;
import org.entegrasyon.model.response.PreparePaymentOrderCDTO;
import org.entegrasyon.utils.JAXBMapperUtil;
import org.entegrasyon.wsdlOdeme.v1.ArrayOfParameterList;
import org.entegrasyon.wsdlOdeme.v1.ParameterListType;
import org.entegrasyon.wsdlOdeme.v1.PreparePaymentOrderCType;
import org.entegrasyon.wsdlOdeme.v1.PreparePaymentOrderGType;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.HashMap;
import java.util.Map;

@Mapper(componentModel = "default", uses = {JAXBMapperUtil.class})
public interface PreparePaymentMapper {

    PreparePaymentMapper INSTANCE =
            Mappers.getMapper(PreparePaymentMapper.class);

    // SOAP → DTO
    @Mapping(target = "gatewayMerchantId", source = "gatewayMerchantID")
    @Mapping(target = "parametreler",
            expression = "java(mapParameterListToMap(soap.getParametreListesi()))")
    PreparePaymentOrderGDTO toRequestDTO(PreparePaymentOrderGType soap);

    // DTO → SOAP
    @Mapping(target = "gatewayMerchantID", source = "gatewayMerchantId")
    @Mapping(target = "parametreListesi",
            expression = "java(mapMapToParameterList(dto.getParametreler()))")
    PreparePaymentOrderGType toSoapRequest(PreparePaymentOrderGDTO dto);

    // DTO → SOAP
    @Mapping(target = "merchantTransactionID", source = "merchantTransactionId")
    @Mapping(target = "paymentAmount", source = "paymentAmount")
    @Mapping(target = "paymentCurrency", source = "paymentCurrency")
    @Mapping(target = "paymentPreference", source = "paymentPreference")
    @Mapping(target = "paymentTransactionType", source = "paymentTransactionType")
    @Mapping(target = "detail", expression = "java(mapMapToParameterList(dto.getDetail()))")
    @Mapping(target = "returnCode", source = "returnCode")
    @Mapping(target = "returnMessage", source = "returnMessage")
    PreparePaymentOrderCType toSoapResponse(PreparePaymentOrderCDTO dto);

    // SOAP → DTO
    @Mapping(target = "merchantTransactionId", source = "merchantTransactionID")
    @Mapping(target = "paymentAmount", source = "paymentAmount")
    @Mapping(target = "paymentCurrency", source = "paymentCurrency")
    @Mapping(target = "paymentPreference", source = "paymentPreference")
    @Mapping(target = "paymentTransactionType", source = "paymentTransactionType")
    @Mapping(target = "detail", expression = "java(mapParameterListToMap(soap.getDetail()))")
    @Mapping(target = "returnCode", source = "returnCode")
    @Mapping(target = "returnMessage", source = "returnMessage")
    PreparePaymentOrderCDTO toResponseDTO(PreparePaymentOrderCType soap);

    default Map<String, String> mapParameterListToMap(
            ArrayOfParameterList array) {

        Map<String, String> map = new HashMap<>();

        if (array == null || array.getParameter() == null)
            return map;

        for (ParameterListType param : array.getParameter()) {

            if (param.getKey() != null) {
                map.put(param.getKey(), param.getValue());
            }
        }

        return map;
    }

    default ArrayOfParameterList mapMapToParameterList(
            Map<String, String> map) {

        ArrayOfParameterList array = new ArrayOfParameterList();

        if (map == null)
            return array;

        for (Map.Entry<String, String> entry : map.entrySet()) {

            ParameterListType param = new ParameterListType();
            param.setKey(entry.getKey());
            param.setValue(entry.getValue());

            array.getParameter().add(param);
        }

        return array;
    }
}