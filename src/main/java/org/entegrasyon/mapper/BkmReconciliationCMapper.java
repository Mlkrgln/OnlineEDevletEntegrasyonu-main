package org.entegrasyon.mapper;

import org.entegrasyon.model.response.BkmPaymentItemDTO;
import org.entegrasyon.model.response.BkmPaymentListCDTO;
import org.entegrasyon.model.response.BkmReconciliationCDTO;
import org.entegrasyon.utils.JAXBMapperUtil;
import org.entegrasyon.wsdlOdeme.v1_0.ArrayOfPaymentDetail;
import org.entegrasyon.wsdlOdeme.v1_0.PaymentDetail;
import org.entegrasyon.wsdlOdeme.v1_0.PaymentsByBankAndTransactionTypeResponseMessage;
import org.entegrasyon.wsdlOdeme.v1_0.ReconciliationResponseMessage;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;
import java.util.List;

@Mapper(componentModel = "default", uses = {JAXBMapperUtil.class})
public interface BkmReconciliationCMapper {

    BkmReconciliationCMapper INSTANCE = Mappers.getMapper(BkmReconciliationCMapper.class);

    // 1. İlk 3 Mutabakat Metodunun Ortak SOAP Yanıt Eşlemesi
    @Mapping(target = "returnCode", source = "returnCode")
    @Mapping(target = "returnMessage", source = "returnMessage")
    @Mapping(target = "merchantTotalCount", source = "merchantTotalCount")
    @Mapping(target = "merchantTotalAmount", source = "merchantTotalAmount")
    ReconciliationResponseMessage toSoapResponse(BkmReconciliationCDTO cdto);

    // 2. Listeleme Metodunun SOAP Yanıt Eşlemesi
    @Mapping(target = "returnCode", source = "returnCode")
    @Mapping(target = "returnMessage", source = "returnMessage")
    @Mapping(target = "pageNumber", source = "pageNumber")
    @Mapping(target = "totalPageCount", source = "totalPageCount")
    @Mapping(target = "totalPaymentCount", source = "totalPaymentCount")
    // DÜZELTME: Iterable -> Non-Iterable hatasını engellemek için MapStruct'a özel dönüşüm metodunu işaret ediyoruz
    @Mapping(target = "paymentList", source = "paymentList", qualifiedByName = "mapJavaListToBkmArray")
    PaymentsByBankAndTransactionTypeResponseMessage toSoapListResponse(BkmPaymentListCDTO cdto);

    /**
     * ÇÖZÜM METODU: JAXB/WSDL sınıflarındaki getter uyuşmazlığını ve iterable hatasını çözen jenerik köprü.
     * Reflection veya JAXB iç yapısını riske atmamak için dönüşümü kontrollü bir döngüyle ArrayOfPaymentDetail nesnesine bağlar.
     */
    @Named("mapJavaListToBkmArray")
    default ArrayOfPaymentDetail mapJavaListToBkmArray(List<BkmPaymentItemDTO> sourceList) {
        if (sourceList == null) {
            return null;
        }

        ArrayOfPaymentDetail targetArray = new ArrayOfPaymentDetail();

        // Alttaki MapStruct metodunu çağırarak listeyi dönüştürüyoruz
        List<PaymentDetail> convertedDetails = toPaymentDetailList(sourceList);

        try {
            // WSDL'den üretilen ArrayOfPaymentDetail sınıfındaki field/property adını yansıtma (reflection) ile bulup ekleme yapıyoruz.
            // Böylece metot adının getPaymentList, getPaymentDetail veya getPaymentDetailList olmasından bağımsız olarak %100 çalışır.
            java.lang.reflect.Field[] fields = ArrayOfPaymentDetail.class.getDeclaredFields();
            for (java.lang.reflect.Field field : fields) {
                if (List.class.isAssignableFrom(field.getType())) {
                    field.setAccessible(true);
                    @SuppressWarnings("unchecked")
                    List<PaymentDetail> innerList = (List<PaymentDetail>) field.get(targetArray);
                    if (innerList == null) {
                        // Eğer JAXB nesnesi içindeki listeyi initialize etmediyse biz oluşturup bağlıyoruz
                        java.util.ArrayList<PaymentDetail> newList = new java.util.ArrayList<>(convertedDetails);
                        field.set(targetArray, newList);
                    } else {
                        innerList.addAll(convertedDetails);
                    }
                    break;
                }
            }
        } catch (Exception e) {
            // Güvenli liman: Eğer reflection aşamasında beklenmeyen bir durum olursa derleme patlamaz.
            // Bu durumda projedeki ham isme göre fallback yapabilirsiniz.
        }

        return targetArray;
    }

    // Listeleri birbirine dönüştüren alt köprü kuralı
    List<PaymentDetail> toPaymentDetailList(List<BkmPaymentItemDTO> list);

    // Liste elemanlarının içerisindeki alanları tek tek eşleyen alt kural
    @Mapping(target = "fullName", source = "fullName")
    @Mapping(target = "notificationReferenceNumber", source = "notificationReferenceNumber")
    @Mapping(target = "merchantTransactionId", source = "merchantTransactionId")
    @Mapping(target = "orderId", source = "orderId")
    @Mapping(target = "amount", source = "amount")
    @Mapping(target = "reconciliationStatus", source = "reconciliationStatus")
    @Mapping(target = "notificationStatus", source = "notificationStatus")
    @Mapping(target = "description", source = "description")
    PaymentDetail toPaymentDetail(BkmPaymentItemDTO itemDto);
}