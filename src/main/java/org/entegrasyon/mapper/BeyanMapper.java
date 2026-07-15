package org.entegrasyon.mapper;

import org.entegrasyon.model.request.*;
import org.entegrasyon.model.response.*;
import org.entegrasyon.utils.JAXBMapperUtil;
import org.entegrasyon.wsdl.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "default", uses = {JAXBMapperUtil.class})
public interface BeyanMapper {

    BeyanMapper INSTANCE = Mappers.getMapper(BeyanMapper.class);

    // 1. BeyanBilgisiSorgulamaGDTO -> SOAP Request
    @Mapping(source = "belediyeKodu", target = "belediyeKodu")
    @Mapping(source = "kullaniciAdi", target = "kullaniciAdi")
    @Mapping(source = "sifre", target = "sifre")
    @Mapping(source = "ipAdresi", target = "ipAdresi")
    @Mapping(source = "tcKimlikNo", target = "tcKimlikNo")
    @Mapping(source = "adinaIslemYapilanBilgileriDTO", target = "adinaIslemYapilanBilgileri")
    KisiselSorgulamaGType mapToSoapKisiselSorgulamaRequest(BeyanBilgisiSorgulamaGDTO dto);

    // 2. SOAP Response -> BeyanBilgisiSorgulamaGDTO
    @Mapping(source = "belediyeKodu", target = "belediyeKodu")
    @Mapping(source = "kullaniciAdi", target = "kullaniciAdi")
    @Mapping(source = "sifre", target = "sifre")
    @Mapping(source = "ipAdresi", target = "ipAdresi")
    @Mapping(source = "tcKimlikNo", target = "tcKimlikNo")
    @Mapping(source = "adinaIslemYapilanBilgileri", target = "adinaIslemYapilanBilgileriDTO")
    BeyanBilgisiSorgulamaGDTO mapToBeyanBilgisiSorgulamaGDto(KisiselSorgulamaGType soapResponse);

    // 3. AdinaIslemYapilanBilgileriDTO -> SOAP Request
    @Mapping(source = "adinaIslemYapilanTur", target = "adinaIslemYapilanTur")
    @Mapping(source = "adinaIslemYapilanDTO", target = "adinaislemYapilan")
    @Mapping(source = "yetkiKontrolKodu", target = "yetkiKontrolKodu")
    AdinaIslemYapilanBilgileriType mapToAdinaIslemYapilanBilgileri(AdinaIslemYapilanBilgileriDTO dto);

    // 4. SOAP Response -> AdinaIslemYapilanBilgileriDTO
    @Mapping(source = "adinaIslemYapilanTur", target = "adinaIslemYapilanTur")
    @Mapping(source = "adinaislemYapilan", target = "adinaIslemYapilanDTO")
    @Mapping(source = "yetkiKontrolKodu", target = "yetkiKontrolKodu")
    AdinaIslemYapilanBilgileriDTO mapToAdinaIslemYapilanBilgileriDTO(AdinaIslemYapilanBilgileriType soapResponse);

    // 5. AdinaIslemYapilan -> AdinaIslemYapilanDTO
    @Mapping(source = "adinaIslemYapilanGercekKisiBilgileri", target = "adinaIslemYapilanGercekKisiBilgileri")
    @Mapping(source = "adinaIslemYapilanTuzelKisiBilgileri", target = "adinaIslemYapilanTuzelKisiBilgileri")
    AdinaIslemYapilanBilgileriType.AdinaislemYapilan mapToAdinaIslemYapilan(AdinaIslemYapilanDTO dto);

    // 6. AdinaIslemYapilanDTO -> AdinaIslemYapilan
    @Mapping(source = "adinaIslemYapilanGercekKisiBilgileri", target = "adinaIslemYapilanGercekKisiBilgileri")
    @Mapping(source = "adinaIslemYapilanTuzelKisiBilgileri", target = "adinaIslemYapilanTuzelKisiBilgileri")
    AdinaIslemYapilanDTO mapToAdinaIslemYapilan(AdinaIslemYapilanBilgileriType.AdinaislemYapilan dto);

    // 7. Gerçek Kişi Bilgileri -> SOAP
    @Mapping(source = "islemYapanTur", target = "islemYapanTur")
    @Mapping(source = "adinaIslemYapilanTCKimlikNo", target = "adinaIslemYapilanTCKimlikNo")
    @Mapping(source = "adinaIslemYapilanAdi", target = "adinaIslemYapilanAdi")
    @Mapping(source = "adinaIslemYapilanSoyadi", target = "adinaIslemYapilanSoyadi")
    @Mapping(source = "adinaIslemYapilanDogumTarihi", target = "adinaIslemYapilanDogumTarihi", qualifiedByName = "stringToJAXBElement")
    AdinaIslemYapilanGercekKisiBilgileriType mapToAdinaIslemYapilanGercekKisiBilgileriTypeInfo(AdinaIslemYapilanGercekKisiBilgileriDTO dto);

    // 8. Gerçek Kişi Bilgileri -> DTO
    @Mapping(source = "islemYapanTur", target = "islemYapanTur")
    @Mapping(source = "adinaIslemYapilanTCKimlikNo", target = "adinaIslemYapilanTCKimlikNo")
    @Mapping(source = "adinaIslemYapilanAdi", target = "adinaIslemYapilanAdi")
    @Mapping(source = "adinaIslemYapilanSoyadi", target = "adinaIslemYapilanSoyadi")
    @Mapping(source = "adinaIslemYapilanDogumTarihi", target = "adinaIslemYapilanDogumTarihi", qualifiedByName = "stringFromJAXBElement")
    AdinaIslemYapilanGercekKisiBilgileriDTO mapToAdinaIslemYapilanGercekKisiBilgileriTypeInfo(AdinaIslemYapilanGercekKisiBilgileriType dto);

    // 9. Tüzel Kişi Bilgileri -> SOAP
    @Mapping(source = "islemYapanYetkiTur", target = "islemYapanYetkiTur")
    @Mapping(source = "sicilNumarasi", target = "sicilNumarasi")
    @Mapping(source = "unvan", target = "unvan")
    @Mapping(source = "vergiDairesi", target = "vergiDairesi")
    @Mapping(source = "vergiNumarasi", target = "vergiNumarasi")
    AdinaIslemYapilanTuzelKisiBilgileriType mapToAdinaIslemYapilanTuzelKisiBilgileriTypeInfo(AdinaIslemYapilanTuzelKisiBilgileriDTO dto);

    // 10. Tüzel Kişi Bilgileri -> DTO
    @Mapping(source = "islemYapanYetkiTur", target = "islemYapanYetkiTur")
    @Mapping(source = "sicilNumarasi", target = "sicilNumarasi")
    @Mapping(source = "unvan", target = "unvan")
    @Mapping(source = "vergiDairesi", target = "vergiDairesi")
    @Mapping(source = "vergiNumarasi", target = "vergiNumarasi")
    AdinaIslemYapilanTuzelKisiBilgileriDTO mapAdinaIslemYapilanTuzelKisiBilgileriDTOInfo(AdinaIslemYapilanTuzelKisiBilgileriType dto);

    // 11. BeyanBilgileriSorgulamaCType -> DTO
    @Mapping(target = "belediyeKodu", source = "belediyeKodu")
    @Mapping(target = "sonucKodu", source = "sonucKodu")
    @Mapping(target = "sonucAciklamasi", source = "sonucAciklamasi")
    @Mapping(target = "beyanListesi", expression = "java(mapBeyanList(source.getBeyanListesi()))")
    BeyanBilgileriSorgulamaCType toBeyanBilgileriSorgulamaCType(BeyanBilgisiSorgulamaCDTO source);


    // 12. Tek Beyan DTO -> SOAP
    @Mapping(target = "beyanNo", source = "beyanNo")
    @Mapping(target = "sicilNo", source = "sicilNo")
    @Mapping(target = "beyanTuru", source = "beyanTuru")
    @Mapping(target = "beyanTarih", source = "beyanTarih", qualifiedByName = "mapToXmlDate")
    @Mapping(target = "adresListesi", expression = "java(mapAdresList(dto.getAdresListesi()))")
    @Mapping(target = "ada", source = "ada")
    @Mapping(target = "pafta", source = "pafta")
    @Mapping(target = "parsel", source = "parsel")
    @Mapping(target = "rayicBedel", source = "rayicBedel")
    @Mapping(target = "edinmeTarihi", source = "edinmeTarihi", qualifiedByName = "mapToXmlDate")
    @Mapping(target = "arsaAlani", source = "arsaAlani")
    @Mapping(target = "arsaHisseOran", source = "arsaHisseOran")
    @Mapping(target = "binaAlani", source = "binaAlani")
    @Mapping(target = "binaHisseOran", source = "binaHisseOran")
    @Mapping(target = "aciklama", source = "aciklama")
    @Mapping(target = "detayListesi", expression = "java(mapDetayList(dto.getDetayListesi()))")
    BeyanBilgisiType toBeyanBilgisiType(BeyanBilgisiDTO dto);

    // 13. Liste Dönüşümleri
    default ArrayOfBeyanBilgisi mapBeyanList(List<BeyanBilgisiDTO> list) {
        if (list == null) return null;
        ArrayOfBeyanBilgisi ao = new ArrayOfBeyanBilgisi();
        for (BeyanBilgisiDTO dto : list) {
            ao.getBeyanBilgisi().add(toBeyanBilgisiType(dto));
        }
        return ao;
    }

    default ArrayOfAdresBilgisi mapAdresList(List<AdresBilgisiDTO> list) {
        if (list == null) return null;
        ArrayOfAdresBilgisi ao = new ArrayOfAdresBilgisi();
        for (AdresBilgisiDTO dto : list) {
            ao.getAdresBilgisi().add(toAdresBilgisiType(dto));
        }
        return ao;
    }

    default ArrayOfDetailType mapDetayList(List<DetayDTO> list) {
        if (list == null) return null;
        ArrayOfDetailType ao = new ArrayOfDetailType();
        for (DetayDTO dto : list) {
            ao.getDetay().add(toDetayType(dto));
        }
        return ao;
    }

    // Ek alanlar: Detay ve Adres dönüşümleri
    @Mapping(target = "group", source = "group")
    @Mapping(target = "key", source = "key")
    @Mapping(target = "value", source = "value")
    DetailType toDetayType(DetayDTO dto);

    @Mapping(target = "adresTuru", source = "adresTuru")
    @Mapping(target = "acikAdres", source = "acikAdres")
    @Mapping(target = "NVIadresNo", source = "NVIadresNo")
    AdresBilgisiType toAdresBilgisiType(AdresBilgisiDTO dto);
}
