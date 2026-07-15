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
public interface TahsilatMapper {

    TahakkukMapper INSTANCE = Mappers.getMapper(TahakkukMapper.class);

    @Mapping(source = "belediyeKodu", target = "belediyeKodu")
    @Mapping(source = "kullaniciAdi", target = "kullaniciAdi")
    @Mapping(source = "sifre", target = "sifre")
    @Mapping(source = "ipAdresi", target = "ipAdresi")
    @Mapping(source = "tcKimlikNo", target = "tcKimlikNo")
    @Mapping(source = "adinaIslemYapilanBilgileriDTO", target = "adinaIslemYapilanBilgileri")
    KisiselSorgulamaGType mapToSoapKisiselSorgulamaRequest(BorcBilgisiSorgulamaGDTO dto);

    @Mapping(source = "belediyeKodu", target = "belediyeKodu")
    @Mapping(source = "kullaniciAdi", target = "kullaniciAdi")
    @Mapping(source = "sifre", target = "sifre")
    @Mapping(source = "ipAdresi", target = "ipAdresi")
    @Mapping(source = "tcKimlikNo", target = "tcKimlikNo")
    @Mapping(source = "adinaIslemYapilanBilgileri", target = "adinaIslemYapilanBilgileriDTO")
    TahsilatBilgisiSorgulamaGDTO mapToTahsilatBilgisiSorgulamaGDto(TahsilatSorgulamaGType soapResponse);

    @Mapping(source = "adinaIslemYapilanTur", target = "adinaIslemYapilanTur")
    @Mapping(source = "adinaIslemYapilanDTO", target = "adinaislemYapilan")
    @Mapping(source = "yetkiKontrolKodu", target = "yetkiKontrolKodu")
    AdinaIslemYapilanBilgileriType mapToAdinaIslemYapilanBilgileri(AdinaIslemYapilanBilgileriDTO dto);

    @Mapping(source = "adinaIslemYapilanTur", target = "adinaIslemYapilanTur")
    @Mapping(source = "adinaislemYapilan", target = "adinaIslemYapilanDTO")
    @Mapping(source = "yetkiKontrolKodu", target = "yetkiKontrolKodu")
    AdinaIslemYapilanBilgileriDTO mapToAdinaIslemYapilanBilgileriDTO(AdinaIslemYapilanBilgileriType soapResponse);

    @Mapping(source = "adinaIslemYapilanGercekKisiBilgileri", target = "adinaIslemYapilanGercekKisiBilgileri")
    @Mapping(source = "adinaIslemYapilanTuzelKisiBilgileri", target = "adinaIslemYapilanTuzelKisiBilgileri")
    AdinaIslemYapilanBilgileriType.AdinaislemYapilan mapToAdinaIslemYapilan(AdinaIslemYapilanDTO dto);

    @Mapping(source = "adinaIslemYapilanGercekKisiBilgileri", target = "adinaIslemYapilanGercekKisiBilgileri")
    @Mapping(source = "adinaIslemYapilanTuzelKisiBilgileri", target = "adinaIslemYapilanTuzelKisiBilgileri")
    AdinaIslemYapilanDTO mapToAdinaIslemYapilan(AdinaIslemYapilanBilgileriType.AdinaislemYapilan dto);

    @Mapping(source = "islemYapanTur", target = "islemYapanTur")
    @Mapping(source = "adinaIslemYapilanTCKimlikNo", target = "adinaIslemYapilanTCKimlikNo")
    @Mapping(source = "adinaIslemYapilanAdi", target = "adinaIslemYapilanAdi")
    @Mapping(source = "adinaIslemYapilanSoyadi", target = "adinaIslemYapilanSoyadi")
    @Mapping(source = "adinaIslemYapilanDogumTarihi", target = "adinaIslemYapilanDogumTarihi", qualifiedByName = "stringToJAXBElement")
    AdinaIslemYapilanGercekKisiBilgileriType mapToAdinaIslemYapilanGercekKisiBilgileriTypeInfo(AdinaIslemYapilanGercekKisiBilgileriDTO dto);

    @Mapping(source = "islemYapanTur", target = "islemYapanTur")
    @Mapping(source = "adinaIslemYapilanTCKimlikNo", target = "adinaIslemYapilanTCKimlikNo")
    @Mapping(source = "adinaIslemYapilanAdi", target = "adinaIslemYapilanAdi")
    @Mapping(source = "adinaIslemYapilanSoyadi", target = "adinaIslemYapilanSoyadi")
    @Mapping(source = "adinaIslemYapilanDogumTarihi", target = "adinaIslemYapilanDogumTarihi")
    AdinaIslemYapilanGercekKisiBilgileriDTO mapToAdinaIslemYapilanGercekKisiBilgileriTypeInfo(AdinaIslemYapilanGercekKisiBilgileriType dto);

    @Mapping(source = "islemYapanYetkiTur", target = "islemYapanYetkiTur")
    @Mapping(source = "sicilNumarasi", target = "sicilNumarasi")
    @Mapping(source = "unvan", target = "unvan")
    @Mapping(source = "vergiDairesi", target = "vergiDairesi")
    @Mapping(source = "vergiNumarasi", target = "vergiNumarasi")
    AdinaIslemYapilanTuzelKisiBilgileriType mapToAdinaIslemYapilanTuzelKisiBilgileriTypeInfo(AdinaIslemYapilanTuzelKisiBilgileriDTO dto);

    @Mapping(source = "islemYapanYetkiTur", target = "islemYapanYetkiTur")
    @Mapping(source = "sicilNumarasi", target = "sicilNumarasi")
    @Mapping(source = "unvan", target = "unvan")
    @Mapping(source = "vergiDairesi", target = "vergiDairesi")
    @Mapping(source = "vergiNumarasi", target = "vergiNumarasi")
    AdinaIslemYapilanTuzelKisiBilgileriDTO mapAdinaIslemYapilanTuzelKisiBilgileriDTOInfo(AdinaIslemYapilanTuzelKisiBilgileriType dto);

    // Ana dönüşüm: BorcBilgisiSorgulamaCDTO → BorcSorgulamaCType
    @Mapping(target = "tahsilatListesi", expression = "java(mapTahsilatBilgisi(source.getTahsilatListesi()))")
    @Mapping(target = "sonucKodu", source = "sonucKodu")
    @Mapping(target = "sonucAciklamasi", source = "sonucAciklamasi")
    @Mapping(target = "belediyeKodu", source = "belediyeKodu")
    TahsilatSorgulamaCType toTahsilatSorgulamaCType(TahsilatBilgisiSorgulamaCDTO source);

    // Borç bilgisi dönüşümü
    @Mapping(target = "sicilNo", source = "sicilNo")
    @Mapping(target = "tahsilatNo", source = "tahsilatNo")
    @Mapping(target = "adSoyadUnvan", source = "adSoyadUnvan")
    @Mapping(target = "tahsilatTarihi", expression = "java(JAXBMapperUtil.mapToXmlDate(dto.getTahsilatTarihi() != null ? new java.text.SimpleDateFormat(\"yyyy-MM-dd\").format(dto.getTahsilatTarihi()) : null))")
    @Mapping(target = "tahakkukAdi", source = "tahakkukAdi")
    @Mapping(target = "yilDonem", source = "yilDonem")
    @Mapping(target = "tahakkukTutar", source = "tahakkukTutar")
    @Mapping(target = "gecikmeZammi", source = "gecikmeZammi")
    @Mapping(target = "tahsilatTutar", source = "tahsilatTutar")
    @Mapping(target = "makbuzBilgisi", source = "makbuzBilgisi")
    TahsilatBilgisiType toTahsilatBilgisiType(TahsilatBilgisiDTO dto);

    // Detay dönüşümü
    @Mapping(target = "group", source = "group")
    @Mapping(target = "key", source = "key")
    @Mapping(target = "value", source = "value")
    DetailType toDetailType(DetayDTO dto);

    // Liste dönüşümleri
    default ArrayOfTahsilatBilgisi mapTahsilatBilgisi(List<TahsilatBilgisiDTO> dtoList) {
        ArrayOfTahsilatBilgisi array = new ArrayOfTahsilatBilgisi();
        if (dtoList != null) {
            for (TahsilatBilgisiDTO dto : dtoList) {
                array.getTahsilatBilgisi().add(toTahsilatBilgisiType(dto));
            }
        }
        return array;
    }

    default ArrayOfDetailType mapDetayListesi(List<DetayDTO> dtoList) {
        ArrayOfDetailType array = new ArrayOfDetailType();
        if (dtoList != null) {
            for (DetayDTO dto : dtoList) {
                array.getDetay().add(toDetailType(dto));
            }
        }
        return array;
    }
}
