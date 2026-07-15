package org.entegrasyon.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.entegrasyon.mapper.*;
import org.entegrasyon.model.request.*;
import org.entegrasyon.model.response.*;
import org.entegrasyon.repository.*;
import org.entegrasyon.utils.CheckAndSetInfo;
import org.entegrasyon.utils.ErrorResult;
import org.entegrasyon.wsdl.*;
import org.mapstruct.factory.Mappers;
import org.entegrasyon.utils.JAXBMapperUtil;

public class EdevletServiceImpl implements EdevletService {

    private final SicilBilgisiSorgulaRepository sicilRepository;
    private final BorcBilgisiSorgulaRepository borcRepository;
    private final BeyanBilgisiSorgulaRepository beyanRepository;
    private final TahakkukBilgisiSorgulaRepository tahakkukRepository;
    private final TahsilatBilgisiSorgulaRepository tahsilatRepository;

    public EdevletServiceImpl(SicilBilgisiSorgulaRepository sicilRepository,
                              BorcBilgisiSorgulaRepository borcRepository,
                              BeyanBilgisiSorgulaRepository beyanRepository,
                              TahakkukBilgisiSorgulaRepository tahakkukRepository,
                              TahsilatBilgisiSorgulaRepository tahsilatRepository) {
        this.sicilRepository = sicilRepository;
        this.borcRepository = borcRepository;
        this.beyanRepository = beyanRepository;
        this.tahakkukRepository = tahakkukRepository;
        this.tahsilatRepository = tahsilatRepository;
    }
    private static final SicilMapper SICIL_MAPPER = Mappers.getMapper(SicilMapper.class);
    private static final BorcMapper BORC_MAPPER = Mappers.getMapper(BorcMapper.class);
    private static final BeyanMapper BEYAN_MAPPER = Mappers.getMapper(BeyanMapper.class);
    private static final TahakkukMapper TAHAKKUK_MAPPER = Mappers.getMapper(TahakkukMapper.class);
    private static final TahsilatMapper TAHSILAT_MAPPER = Mappers.getMapper(TahsilatMapper.class);
    // Log4j2 Logger Tanımı
    private static final Logger logger = LogManager.getLogger(BeyanBilgisiSorgulaRepository.class);
    // Genel tcKimlikNo kontrolü ve setleme metodu
    // Ortak metot

    @Override
    public SicilSorgulamaCType sicilSorgula(KisiselSorgulamaGType soapInput) {
        SicilBilgisiSorgulamaGDTO dto = JAXBMapperUtil.measure("Sicil DTO dönüşümü", () ->
                SICIL_MAPPER.maptoSicilBilgisiSorgulamaGDTO(soapInput) );
        IslemSonucDTO usersControlDto = new IslemSonucDTO();
        SicilSorgulamaCDTO internalDto = new SicilSorgulamaCDTO();
        if (!CheckAndSetInfo.isValidUser(dto.getBelediyeKodu(), dto.getKullaniciAdi(), dto.getSifre())) {
            logger.warn("Kullanıcı doğrulaması başarısız.");
            IslemSonucDTO sonuc= ErrorResult.errorResultControl(usersControlDto, "0002", "Hatalı Parametre.");
            internalDto.setSonucAciklamasi(sonuc.getSonucAciklamasi());
            internalDto.setBelediyeKodu(sonuc.getBelediyeKodu());
            internalDto.setSonucKodu(sonuc.getSonucKodu());
            return SICIL_MAPPER.toSicilSorgulamaCType(internalDto);
        }
        IslemSonucDTO result = new SicilSorgulamaCDTO(); // Veya Sicil/Borc'e göre
        if (!CheckAndSetInfo.PersonelInfoCheck(dto, result)) {
            IslemSonucDTO sonuc= ErrorResult.errorResultControl(usersControlDto, "0002", "Hatalı Parametre.");
            internalDto.setSonucAciklamasi(sonuc.getSonucAciklamasi());
            internalDto.setBelediyeKodu(sonuc.getBelediyeKodu());
            internalDto.setSonucKodu(sonuc.getSonucKodu());
            return SICIL_MAPPER.toSicilSorgulamaCType(internalDto);
        }
        internalDto = JAXBMapperUtil.measure("Sicil sorgulama metot ", () ->
                sicilRepository.sicilSorgula(dto));
        return SICIL_MAPPER.toSicilSorgulamaCType(internalDto);
    }

    @Override
    public BorcSorgulamaCType borcSorgula(KisiselSorgulamaGType soapInput) {
        BorcBilgisiSorgulamaGDTO dto = JAXBMapperUtil.measure("Borc DTO dönüşümü", () ->
                BORC_MAPPER.mapToBorcBilgisiSorgulamaGDto(soapInput));
        IslemSonucDTO usersControlDto = new IslemSonucDTO();
        BorcBilgisiSorgulamaCDTO internalDto = new BorcBilgisiSorgulamaCDTO();
        if (!CheckAndSetInfo.isValidUser(dto.getBelediyeKodu(), dto.getKullaniciAdi(), dto.getSifre())) {
            logger.warn("Kullanıcı doğrulaması başarısız.");
            IslemSonucDTO sonuc= ErrorResult.errorResultControl(usersControlDto, "0002", "Hatalı Parametre.");
            internalDto.setSonucAciklamasi(sonuc.getSonucAciklamasi());
            internalDto.setBelediyeKodu(sonuc.getBelediyeKodu());
            internalDto.setSonucKodu(sonuc.getSonucKodu());
            return BORC_MAPPER.toBorcSorgulamaCType(internalDto);
        }
        IslemSonucDTO result = new BorcBilgisiSorgulamaCDTO(); // Veya Sicil/Borc'e göre
        if (!CheckAndSetInfo.PersonelInfoCheck(dto, result)) {
            IslemSonucDTO sonuc= ErrorResult.errorResultControl(usersControlDto, "0002", "Hatalı Parametre.");
            internalDto.setSonucAciklamasi(sonuc.getSonucAciklamasi());
            internalDto.setBelediyeKodu(sonuc.getBelediyeKodu());
            internalDto.setSonucKodu(sonuc.getSonucKodu());
            return BORC_MAPPER.toBorcSorgulamaCType(internalDto);
        }
            internalDto =JAXBMapperUtil.measure("Borc sorgulama metot ", () ->
                borcRepository.borcSorgula(dto));
        return BORC_MAPPER.toBorcSorgulamaCType(internalDto);
    }

    @Override
    public BeyanBilgileriSorgulamaCType beyanSorgula(KisiselSorgulamaGType soapInput) {
        BeyanBilgisiSorgulamaGDTO dto = JAXBMapperUtil.measure("Beyan DTO dönüşümü", () ->
                BEYAN_MAPPER.mapToBeyanBilgisiSorgulamaGDto(soapInput));
        //         Kullanıcı doğrulaması yapılacak
        IslemSonucDTO usersControlDto = new IslemSonucDTO();
        BeyanBilgisiSorgulamaCDTO internalDto = new  BeyanBilgisiSorgulamaCDTO();
        if (!CheckAndSetInfo.isValidUser(dto.getBelediyeKodu(), dto.getKullaniciAdi(), dto.getSifre())) {
            logger.warn("Kullanıcı doğrulaması başarısız.");
            IslemSonucDTO sonuc= ErrorResult.errorResultControl(usersControlDto, "0002", "Hatalı Parametre.");
            internalDto.setSonucAciklamasi(sonuc.getSonucAciklamasi());
            internalDto.setBelediyeKodu(sonuc.getBelediyeKodu());
            internalDto.setSonucKodu(sonuc.getSonucKodu());
            return BEYAN_MAPPER.toBeyanBilgileriSorgulamaCType(internalDto);
        }
        IslemSonucDTO result = new BeyanBilgisiSorgulamaCDTO(); // Veya Sicil/Borc'e göre
        if (!CheckAndSetInfo.PersonelInfoCheck(dto, result)) {
            IslemSonucDTO sonuc= ErrorResult.errorResultControl(usersControlDto, "0002", "Hatalı Parametre.");
            internalDto.setSonucAciklamasi(sonuc.getSonucAciklamasi());
            internalDto.setBelediyeKodu(sonuc.getBelediyeKodu());
            internalDto.setSonucKodu(sonuc.getSonucKodu());
            return BEYAN_MAPPER.toBeyanBilgileriSorgulamaCType(internalDto);
        }
        internalDto = JAXBMapperUtil.measure("Beyan sorgulama metot ", () ->
                beyanRepository.beyanSorgula(dto));
        return BEYAN_MAPPER.toBeyanBilgileriSorgulamaCType(internalDto);
    }

    @Override
    public TahakkukSorgulamaCType tahakkuksorgula(TahakkukSorgulamaGType soapInput) {
        TahakkukBilgisiSorgulamaGDTO dto = JAXBMapperUtil.measure("Borc DTO dönüşümü", () ->
                TAHAKKUK_MAPPER.mapToTahakkukBilgisiSorgulamaGDto(soapInput));
        IslemSonucDTO usersControlDto = new IslemSonucDTO();
        TahakkukBilgisiSorgulamaCDTO internalDto = new TahakkukBilgisiSorgulamaCDTO();
        if (!CheckAndSetInfo.isValidUser(dto.getBelediyeKodu(), dto.getKullaniciAdi(), dto.getSifre())) {
            logger.warn("Kullanıcı doğrulaması başarısız.");
            IslemSonucDTO sonuc= ErrorResult.errorResultControl(usersControlDto, "0002", "Hatalı Parametre.");
            internalDto.setSonucAciklamasi(sonuc.getSonucAciklamasi());
            internalDto.setBelediyeKodu(sonuc.getBelediyeKodu());
            internalDto.setSonucKodu(sonuc.getSonucKodu());
            return TAHAKKUK_MAPPER.toTahakkukSorgulamaCType(internalDto);
        }
        IslemSonucDTO result = new BorcBilgisiSorgulamaCDTO(); // Veya Sicil/Borc'e göre
        if (!CheckAndSetInfo.PersonelInfoCheck(dto, result)) {
            IslemSonucDTO sonuc= ErrorResult.errorResultControl(usersControlDto, "0002", "Hatalı Parametre.");
            internalDto.setSonucAciklamasi(sonuc.getSonucAciklamasi());
            internalDto.setBelediyeKodu(sonuc.getBelediyeKodu());
            internalDto.setSonucKodu(sonuc.getSonucKodu());
            return TAHAKKUK_MAPPER.toTahakkukSorgulamaCType(internalDto);
        }
        internalDto =JAXBMapperUtil.measure("Tahakkuk sorgulama metot ", () ->
                tahakkukRepository.tahakkukSorgula(dto));
        return TAHAKKUK_MAPPER.toTahakkukSorgulamaCType(internalDto);
    }

    @Override
    public TahsilatSorgulamaCType tahsilatSorgula(TahsilatSorgulamaGType soapInput) {
        TahsilatBilgisiSorgulamaGDTO dto = JAXBMapperUtil.measure("Borc DTO dönüşümü", () ->
                TAHSILAT_MAPPER.mapToTahsilatBilgisiSorgulamaGDto(soapInput));
        IslemSonucDTO usersControlDto = new IslemSonucDTO();
        TahsilatBilgisiSorgulamaCDTO internalDto = new TahsilatBilgisiSorgulamaCDTO();
        if (!CheckAndSetInfo.isValidUser(dto.getBelediyeKodu(), dto.getKullaniciAdi(), dto.getSifre())) {
            logger.warn("Kullanıcı doğrulaması başarısız.");
            IslemSonucDTO sonuc= ErrorResult.errorResultControl(usersControlDto, "0002", "Hatalı Parametre.");
            internalDto.setSonucAciklamasi(sonuc.getSonucAciklamasi());
            internalDto.setBelediyeKodu(sonuc.getBelediyeKodu());
            internalDto.setSonucKodu(sonuc.getSonucKodu());
            return TAHSILAT_MAPPER.toTahsilatSorgulamaCType(internalDto);
        }
        IslemSonucDTO result = new TahsilatBilgisiSorgulamaCDTO(); // Veya Sicil/Borc'e göre
        if (!CheckAndSetInfo.PersonelInfoCheck(dto, result)) {
            IslemSonucDTO sonuc= ErrorResult.errorResultControl(usersControlDto, "0002", "Hatalı Parametre.");
            internalDto.setSonucAciklamasi(sonuc.getSonucAciklamasi());
            internalDto.setBelediyeKodu(sonuc.getBelediyeKodu());
            internalDto.setSonucKodu(sonuc.getSonucKodu());
            return TAHSILAT_MAPPER.toTahsilatSorgulamaCType(internalDto);
        }
        internalDto =JAXBMapperUtil.measure("Tahsilat sorgulama metot ", () ->
                tahsilatRepository.tahsilatSorgula(dto));
        return TAHSILAT_MAPPER.toTahsilatSorgulamaCType(internalDto);
    }


}