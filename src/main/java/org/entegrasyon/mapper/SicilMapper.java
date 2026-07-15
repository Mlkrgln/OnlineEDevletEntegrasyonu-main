package org.entegrasyon.mapper;

import org.entegrasyon.model.request.*;
import org.entegrasyon.model.response.SicilBilgisiDTO;
import org.entegrasyon.model.response.SicilSorgulamaCDTO;
import org.entegrasyon.utils.JAXBMapperUtil;
import org.entegrasyon.wsdl.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "default", uses = {JAXBMapperUtil.class})
public interface SicilMapper {

    SicilMapper INSTANCE = Mappers.getMapper(SicilMapper.class);

    // 1. BeyanBilgisiSorgulamaGDTO -> SOAP Request
    @Mapping(source = "belediyeKodu", target = "belediyeKodu")
    @Mapping(source = "kullaniciAdi", target = "kullaniciAdi")
    @Mapping(source = "sifre", target = "sifre")
    @Mapping(source = "ipAdresi", target = "ipAdresi")
    @Mapping(source = "tcKimlikNo", target = "tcKimlikNo")
    @Mapping(source = "adinaIslemYapilanBilgileriDTO", target = "adinaIslemYapilanBilgileri")
    KisiselSorgulamaGType mapToSoapKisiselSorgulamaRequest(SicilBilgisiSorgulamaGDTO dto);

    // 2. SOAP Response -> BeyanBilgisiSorgulamaGDTO
    @Mapping(source = "belediyeKodu", target = "belediyeKodu")
    @Mapping(source = "kullaniciAdi", target = "kullaniciAdi")
    @Mapping(source = "sifre", target = "sifre")
    @Mapping(source = "ipAdresi", target = "ipAdresi")
    @Mapping(source = "tcKimlikNo", target = "tcKimlikNo")
    @Mapping(source = "adinaIslemYapilanBilgileri", target = "adinaIslemYapilanBilgileriDTO")
    SicilBilgisiSorgulamaGDTO maptoSicilBilgisiSorgulamaGDTO(KisiselSorgulamaGType soapResponse);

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

    // 8. Input to SOAP response root mapping
    @Mapping(target = "belediyeKodu", source = "belediyeKodu")
    @Mapping(target = "sonucKodu", source = "sonucKodu")
    @Mapping(target = "sonucAciklamasi", source = "sonucAciklamasi")
    @Mapping(target = "sicilListesi", source = "sicilListesi")
    SicilSorgulamaCType toSicilSorgulamaCType(SicilSorgulamaCDTO source);

    // 9. One-to-One Record Mapping to SOAP Type for SicilBilgisi
    @Mapping(target = "sicilNo", source = "sicilNo")
    @Mapping(target = "adi", source = "adi")
    @Mapping(target = "soyadi", source = "soyadi")
    @Mapping(target = "babaAdi", source = "babaAdi")
    @Mapping(target = "anaAdi", source = "anaAdi")
    @Mapping(target = "dogumTarih", source = "dogumTarih", qualifiedByName = "stringToXmlGregorianCalendar")
    @Mapping(target = "telefonListesi", source = "telefonListesi")
    @Mapping(target = "adresListesi", source = "adresListesi")
    @Mapping(target = "eposta", source = "epostaNo")
    @Mapping(target = "aciklama", source = "aciklama")
    @Mapping(target = "detayListesi", source = "detayListesi")
    SicilBilgisiType toSicilBilgisiType(SicilBilgisiDTO dto);

    // 10. List to ArrayOf SicilBilgisi Mapping
    default ArrayOfSicilBilgisiType map(List<SicilBilgisiDTO> list) {
        ArrayOfSicilBilgisiType ao = new ArrayOfSicilBilgisiType();
        if (list != null) {
            list.stream()
                    .map(this::toSicilBilgisiType)
                    .forEach(ao.getSicilBilgisi()::add);
        }
        return ao;
    }

    // 11. Telefon List Mapping
    @Mapping(target = "telefonTuru", source = "telefonTuru")
    @Mapping(target = "ulkeKodu", source = "ulkeKodu")
    @Mapping(target = "telefonNo", source = "telefonNo")
    TelefonBilgisiType toTelefonBilgisiType(org.entegrasyon.model.response.TelefonBilgisiDTO dto);

    default ArrayOfTelefonBilgisi mapTelefonList(List<org.entegrasyon.model.response.TelefonBilgisiDTO> list) {
        ArrayOfTelefonBilgisi ao = new ArrayOfTelefonBilgisi();
        if (list != null) {
            list.stream()
                    .map(this::toTelefonBilgisiType)
                    .forEach(ao.getTelefonBilgisiType()::add);
        }
        return ao;
    }

    // 12. Adres List Mapping
    @Mapping(target = "adresTuru", source = "adresTuru")
    @Mapping(target = "acikAdres", source = "acikAdres")
    @Mapping(target = "NVIadresNo", source = "NVIadresNo")
    AdresBilgisiType toAdresBilgisiType(org.entegrasyon.model.response.AdresBilgisiDTO dto);

    default ArrayOfAdresBilgisi mapAdresList(List<org.entegrasyon.model.response.AdresBilgisiDTO> list) {
        ArrayOfAdresBilgisi ao = new ArrayOfAdresBilgisi();
        if (list != null) {
            list.stream()
                    .map(this::toAdresBilgisiType)
                    .forEach(ao.getAdresBilgisi()::add);
        }
        return ao;
    }

    // 13. Detay List Mapping
    @Mapping(target = "group", source = "group")
    @Mapping(target = "key", source = "key")
    @Mapping(target = "value", source = "value")
    DetailType toDetailType(org.entegrasyon.model.response.DetayDTO dto);

    default ArrayOfDetailType mapDetailList(List<org.entegrasyon.model.response.DetayDTO> list) {
        ArrayOfDetailType ao = new ArrayOfDetailType();
        if (list != null) {
            list.stream()
                    .map(this::toDetailType)
                    .forEach(ao.getDetay()::add);
        }
        return ao;
    }
}
