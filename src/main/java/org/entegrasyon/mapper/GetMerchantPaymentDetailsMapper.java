package org.entegrasyon.mapper;

import org.entegrasyon.model.request.GetMerchantPaymentDetailsGDTO;
import org.entegrasyon.model.response.GetMerchantPaymentDetailsCDTO;
import org.entegrasyon.model.response.MerchantPaymentDTO;
import org.entegrasyon.utils.JAXBMapperUtil;
import org.entegrasyon.wsdlOdeme.v1.ArrayOfMerchantPaymentType;
import org.entegrasyon.wsdlOdeme.v1.GetMerchantPaymentDetailsCType;
import org.entegrasyon.wsdlOdeme.v1.GetMerchantPaymentDetailsGType;
import org.entegrasyon.wsdlOdeme.v1.MerchantPaymentType;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.ArrayList;
import java.util.List;

@Mapper(componentModel = "default", uses = {JAXBMapperUtil.class})
// KESİN ÇÖZÜM: Burayı 'class' yerine 'interface' yapıyoruz.
public interface GetMerchantPaymentDetailsMapper {

    GetMerchantPaymentDetailsMapper INSTANCE =
            Mappers.getMapper(GetMerchantPaymentDetailsMapper.class);
    // SOAP → DTO
    @Mapping(target = "gatewayMerchantId", source = "gatewayMerchantID")
    GetMerchantPaymentDetailsGDTO toRequestDTO(GetMerchantPaymentDetailsGType soap);

    // DTO → SOAP
    @Mapping(target = "gatewayMerchantID", source = "gatewayMerchantId")
    GetMerchantPaymentDetailsGType toSoapRequest(GetMerchantPaymentDetailsGDTO dto);

    // DTO → SOAP
    @Mapping(target = "gatewayMerchantID", source = "gatewayMerchantId")
    @Mapping(target = "returnCode", source = "returnCode")
    @Mapping(target = "returnMessage", source = "returnMessage")
    @Mapping(target = "merchantPaymentList", source = "merchantPaymentList")
    GetMerchantPaymentDetailsCType toSoapResponse(GetMerchantPaymentDetailsCDTO dto);

    // SOAP → DTO
    @Mapping(target = "gatewayMerchantId", source = "gatewayMerchantID")
    @Mapping(target = "returnCode", source = "returnCode")
    @Mapping(target = "returnMessage", source = "returnMessage")
    @Mapping(target = "merchantPaymentList", source = "merchantPaymentList")
    GetMerchantPaymentDetailsCDTO toResponseDTO(GetMerchantPaymentDetailsCType soap);

    MerchantPaymentDTO toMerchantPaymentDTO(MerchantPaymentType soapElement);
    MerchantPaymentType toMerchantPaymentType(MerchantPaymentDTO dtoElement);


    default List<MerchantPaymentDTO> mapArrayToDtoList(ArrayOfMerchantPaymentType soapArray) {
        if (soapArray == null || soapArray.getMerchantPayment() == null) {
            return new ArrayList<>();
        }

        List<MerchantPaymentDTO> list = new ArrayList<>();
        for (MerchantPaymentType payment : soapArray.getMerchantPayment()) {
            list.add(toMerchantPaymentDTO(payment));
        }
        return list;
    }

    default ArrayOfMerchantPaymentType mapDtoListToSoapArray(List<MerchantPaymentDTO> dtoList) {
        ArrayOfMerchantPaymentType soapArray = new ArrayOfMerchantPaymentType();
        if (dtoList == null) {
            return soapArray;
        }

        for (MerchantPaymentDTO dto : dtoList) {
            soapArray.getMerchantPayment().add(toMerchantPaymentType(dto));
        }
        return soapArray;
    }
}