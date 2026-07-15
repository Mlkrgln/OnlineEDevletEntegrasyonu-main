package org.entegrasyon.mapper;

import org.entegrasyon.model.request.*;
import org.entegrasyon.model.response.BorcBilgisiSorgulamaCDTO;
import org.entegrasyon.model.response.BorcBilgisiDTO;
import org.entegrasyon.model.response.DetayDTO;
import org.entegrasyon.model.response.OzetBorcBilgileriDTO;
import org.entegrasyon.utils.JAXBMapperUtil;
import org.entegrasyon.wsdl.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "default", uses = {JAXBMapperUtil.class})
public interface BorcMapper {

    BorcMapper INSTANCE = Mappers.getMapper(BorcMapper.class);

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
    BorcBilgisiSorgulamaGDTO mapToBorcBilgisiSorgulamaGDto(KisiselSorgulamaGType soapResponse);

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
    @Mapping(target = "ozetBorcBilgisi", source = "ozetBorcBilgisi")
    @Mapping(target = "borcListesi", expression = "java(mapBorcListesi(source.getBorcListesi()))")
    @Mapping(target = "odemeYerleri", source = "odemeYerleri")
    @Mapping(target = "detayListesi", expression = "java(mapDetayListesi(source.getDetayListesi()))")
    @Mapping(target = "sonucKodu", source = "sonucKodu")
    @Mapping(target = "sonucAciklamasi", source = "sonucAciklamasi")
    @Mapping(target = "belediyeKodu", source = "belediyeKodu")
    BorcSorgulamaCType toBorcSorgulamaCType(BorcBilgisiSorgulamaCDTO source);

    // Özet borç bilgisi dönüşümü
    @Mapping(target = "vadesiGecmisToplamBorcTutari", source = "vadesiGecmisToplamBorcTutari")
    @Mapping(target = "toplamGecikmeZammiTutari", source = "toplamGecikmeZammiTutari")
    @Mapping(target = "vadesiGelmemisBorcTutari", source = "vadesiGelmemisBorcTutari")
    @Mapping(target = "toplamBorcTutari", source = "toplamBorcTutari")
    OzetBorcBilgileriType toOzetBorcBilgileriType(OzetBorcBilgileriDTO dto);

    // Borç bilgisi dönüşümü
    @Mapping(target = "sicilNo", source = "sicilNo")
    @Mapping(target = "tahakkukNo", source = "tahakkukNo")
    @Mapping(target = "odemeyeEsasNumara", source = "odemeyeEsasNumara")
    @Mapping(target = "adSoyadUnvan", source = "adSoyadUnvan")
    @Mapping(target = "adresBilgisi", source = "adresBilgisi")
    @Mapping(target = "tahakkukTarihi", expression = "java(JAXBMapperUtil.mapToXmlDate(dto.getTahakkukTarihi() != null ? new java.text.SimpleDateFormat(\"yyyy-MM-dd\").format(dto.getTahakkukTarihi()) : null))")
    @Mapping(target = "tahakkukAdi", source = "tahakkukAdi")
    @Mapping(target = "yilDonem", source = "yilDonem")
    @Mapping(target = "tahakkukTutar", source = "tahakkukTutar")
    @Mapping(target = "gecikmeZammi", source = "gecikmeZammi")
    @Mapping(target = "toplamTutar", source = "toplamTutar")
    @Mapping(target = "odenenTutar", source = "odenenTutar")
    @Mapping(target = "odenecekTutar", source = "odenecekTutar")
    @Mapping(target = "sonOdemeTarihi", expression = "java(JAXBMapperUtil.mapToXmlDate(dto.getSonOdemeTarihi() != null ? new java.text.SimpleDateFormat(\"yyyy-MM-dd\").format(dto.getSonOdemeTarihi()) : null))")
    @Mapping(target = "tahakkukDurumu", source = "tahakkukDurumu")
    @Mapping(target = "bagliBorcOdemeyeEsasNumara", source = "bagliBorcOdemeyeEsasNumara")
    @Mapping(target = "aciklama", source = "aciklama")
    @Mapping(target = "detayListesi", expression = "java(mapDetayListesi(dto.getDetayListesi()))")
    BorcBilgileriType toBorcBilgisiType(BorcBilgisiDTO dto);

    // Detay dönüşümü
    @Mapping(target = "group", source = "group")
    @Mapping(target = "key", source = "key")
    @Mapping(target = "value", source = "value")
    DetailType toDetailType(DetayDTO dto);

    // Liste dönüşümleri
    default ArrayOfBorcBilgisi mapBorcListesi(List<BorcBilgisiDTO> dtoList) {
        ArrayOfBorcBilgisi array = new ArrayOfBorcBilgisi();
        if (dtoList != null) {
            for (BorcBilgisiDTO dto : dtoList) {
                array.getBorcBilgisi().add(toBorcBilgisiType(dto));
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
