package org.entegrasyon.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mapstruct.Named;
import org.slf4j.LoggerFactory;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementWrapper;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import javax.xml.namespace.QName;
import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Arrays;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.function.Supplier;

// JAXB yardımcı sınıfı
public class JAXBMapperUtil {

    // Log4j2 logger
    private static final Logger logger = LogManager.getLogger(JAXBMapperUtil.class);
    private static final SimpleDateFormat TURK_DATE_FORMAT = new SimpleDateFormat("dd.MM.yyyy");
    private static final SimpleDateFormat ISO_DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");
    private static final List<String> SUPPORTED_FORMATS = Arrays.asList("dd.MM.yyyy", "yyyy-MM-dd");

    // Tarih formatını JAXB için uygun formata dönüştürme (Date → XMLGregorianCalendar)
    public static JAXBElement<XMLGregorianCalendar> dateToJAXBElement(Date date) {
        try {
            if (date == null) {
                logger.warn("Verilen tarih null. Dönüşüm yapılmadı.");
                return null;
            }
            XMLGregorianCalendar calendar = DatatypeFactory.newInstance().newXMLGregorianCalendar(new SimpleDateFormat("yyyy-MM-dd").format(date));
            return new JAXBElement<>(new QName("date"), XMLGregorianCalendar.class, calendar);
        } catch (Exception e) {
            logger.error("Date → XMLGregorianCalendar dönüşüm hatası.", e);
            return null;
        }
    }

    // XMLGregorianCalendar → Date dönüştürme
    public static Date jaxbElementToDate(JAXBElement<XMLGregorianCalendar> jaxbElement) {
        try {
            if (jaxbElement == null || jaxbElement.getValue() == null) {
                logger.warn("JAXBElement veya değeri null. Dönüşüm yapılmadı.");
                return null;
            }
            return jaxbElement.getValue().toGregorianCalendar().getTime();
        } catch (Exception e) {
            logger.error("XMLGregorianCalendar → Date dönüşüm hatası.", e);
            return null;
        }
    }

    // Enum → String (XML için uygun enum değerini elde etme)
    public static String enumToString(Enum<?> enumVal) {
        if (enumVal != null) {
            return enumVal.name();
        }
        logger.warn("Enum değeri null. Dönüşüm yapılmadı.");
        return null;
    }

    // String → Enum (XML'den gelen stringi enum'a çevirme)
    public static <E extends Enum<E>> E stringToEnum(Class<E> enumClass, String value) {
        if (value == null) {
            logger.warn("Verilen string null, enum dönüşümü yapılamaz.");
            return null;
        }
        try {
            return Enum.valueOf(enumClass, value);
        } catch (IllegalArgumentException e) {
            logger.error("Hatalı enum değeri. Enum türü: {}, Değer: {}", enumClass.getSimpleName(), value, e);
            return null;
        }
    }

    // XML'deki tarih formatını Date olarak işleme
    public static Date xmlDateToDate(String xmlDate) {
        try {
            if (xmlDate == null) {
                logger.warn("Verilen XML tarihi null. Dönüşüm yapılmadı.");
                return null;
            }
            return new SimpleDateFormat("yyyy-MM-dd").parse(xmlDate);
        } catch (Exception e) {
            logger.error("XML tarihi Date'e dönüştürme hatası. XML Tarihi: {}", xmlDate, e);
            return null;
        }
    }

    // List of elements -> XML List dönüşümü (JAXB ile işlem yapmak için kullanılır)
    @XmlElementWrapper(name = "elements")
    @XmlElement(name = "element")
    public static <T> List<T> toXmlList(List<T> list) {
        return list;
    }

    // String → JAXBElement<String> dönüşümü
    @Named("stringToJAXBElement") // Ensure correct annotation
    public static JAXBElement<String> stringToJAXBElement(String value) {
        try {
            if (value == null) {
                logger.warn("Verilen string null. Dönüşüm yapılmadı.");
                return null;
            }
            return new JAXBElement<>(new QName("namespace", "localPart"), String.class, value);
        } catch (Exception e) {
            logger.error("String → JAXBElement dönüşüm hatası. Değer: {}", value, e);
            return null;
        }
    }

    // JAXBElement<String> → String dönüşümü
    @Named("stringFromJAXBElement") // Bu metodu @Named ile işaretliyoruz
    public static String stringFromJAXBElement(JAXBElement<String> value) {
        try {
            if (value == null || value.getValue() == null) {
                logger.warn("JAXBElement veya içeriği null. Dönüşüm yapılmadı.");
                return null;
            }
            return value.getValue();
        } catch (Exception e) {
            logger.error("JAXBElement → String dönüşüm hatası.", e);
            return null;
        }
    }

    // String → XMLGregorianCalendar dönüşümü
    @Named("mapToXmlDate")
    public static XMLGregorianCalendar mapToXmlDate(String dateStr) {
        try {
            if (dateStr == null) {
                logger.warn("Verilen tarih stringi null. Dönüşüm yapılmadı.");
                return null;
            }
            GregorianCalendar cal = GregorianCalendar.from(
                    LocalDate.parse(dateStr).atStartOfDay(ZoneId.systemDefault())
            );
            return DatatypeFactory.newInstance().newXMLGregorianCalendar(cal);
        } catch (Exception e) {
            logger.error("String → XMLGregorianCalendar dönüşüm hatası. Tarih: {}", dateStr, e);
            return null;
        }
    }
    public static   <T> T measure(String label, Supplier<T> action) {
        long start = System.currentTimeMillis();
        T result = action.get();
        long end = System.currentTimeMillis();
        System.out.println(label + " süresi: " + (end - start) + " ms");
        return result;
    }
    // ISO tarih stringinden Date üretir (örnek: "2025-01-31+03:00")
    public static Date parseIsoDateString(String isoString) {
        if (isoString == null || isoString.isEmpty()) return null;
        try {
            String onlyDate = isoString.split("\\+")[0]; // "2025-01-31"
            return ISO_DATE_FORMAT.parse(onlyDate);
        } catch (ParseException e) {
            e.printStackTrace(); // loglama varsa buraya yaz
            return null;
        }
    }

    // Date → "31.01.2025" gibi string
    public static String formatDateToTurkish(Date date) {
        if (date == null) return null;
        return TURK_DATE_FORMAT.format(date);
    }

    // "31.01.2025" gibi string → Date
    public static Date parseTurkishDateString(String str) {
        if (str == null || str.isEmpty()) return null;
        try {
            return TURK_DATE_FORMAT.parse(str);
        } catch (ParseException e) {
            e.printStackTrace();
            return null;
        }
    }
//    public static Date parseDate(String dateStr) throws ParseException {
//        logger.info("Tarih parsing işlemi başlatıldı. Tarih: {}", dateStr);
//        SimpleDateFormat dateFormat = new SimpleDateFormat("dd.MM.yyyy");
//        try {
//            Date date = dateFormat.parse(dateStr);
//            logger.info("Tarih parsing işlemi başarılı. Sonuç: {}", date);
//            return date;
//        } catch (ParseException e) {
//            logger.error("Tarih parsing hatası. Hatalı tarih formatı: {}", dateStr, e);
//            throw e;
//        }
//    }
        public static Date parseDate(String dateStr) throws ParseException {
            if (dateStr == null || dateStr.trim().isEmpty()) {
                logger.error("Tarih parsing hatası: Girdi null veya boş.");
                throw new ParseException("Tarih değeri boş olamaz.", 0);
            }

            logger.info("Tarih parsing işlemi başlatıldı. Girdi: {}", dateStr);

            for (String format : SUPPORTED_FORMATS) {
                try {
                    SimpleDateFormat sdf = new SimpleDateFormat(format);
                    sdf.setLenient(false); // Geçersiz tarihleri kabul etmesin
                    Date parsedDate = sdf.parse(dateStr);
                    logger.info("Tarih başarıyla parse edildi. Format: '{}', Sonuç: {}", format, parsedDate);
                    return parsedDate;
                } catch (ParseException e) {
                    logger.debug("Format uyuşmadı: '{}'. Hata: {}", format, e.getMessage());
                    // Diğer formatlara geç
                }
            }

            logger.error("Tarih parsing başarısız. Hiçbir format uyuşmadı: {}", dateStr);
            throw new ParseException("Desteklenmeyen tarih formatı: " + dateStr, 0);
        }
    @Named("getLocalDate")
    public static LocalDate getLocalDate(ResultSet rs, String columnLabel) throws SQLException {
        java.sql.Date sqlDate = rs.getDate(columnLabel);
        return (sqlDate != null) ? sqlDate.toLocalDate() : null;
    }
    // string to java.util.Date
    public static Date toDate(String tarih) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        return sdf.parse(tarih);
    }

    public static Integer parseIntSafe(String value) {
        try {
            return value != null ? Integer.parseInt(value) : null;
        } catch (NumberFormatException e) {
            return null;
        }
    }
    public static Date convertLocalDateToDate(LocalDate localDate) {
        if (localDate == null) return null;
        return Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
    }

    public static boolean isEmpty(String s) {
        return s == null || s.trim().isEmpty();
    }


    public static BigDecimal safeBigDecimal(BigDecimal value) {
        return value == null ? BigDecimal.ZERO : value;
    }

    public static BigDecimal safeAdd(BigDecimal a, BigDecimal b) {
        return safeBigDecimal(a).add(safeBigDecimal(b));
    }
    @Named("stringToXmlGregorianCalendar")
    public static XMLGregorianCalendar stringToXmlGregorianCalendar(String dateStr) {
        if (dateStr == null || dateStr.trim().isEmpty()) {
            return null;
        }
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd"); // veya kullanılan format
            Date date = sdf.parse(dateStr);
            GregorianCalendar cal = new GregorianCalendar();
            cal.setTime(date);
            return DatatypeFactory.newInstance().newXMLGregorianCalendar(cal);
        } catch (Exception e) {
            // loglama yapılabilir
            return null;
        }
    }
    public LocalDate toLocalDate(XMLGregorianCalendar xmlDate) {

        if (xmlDate == null) {
            return null;
        }

        return xmlDate.toGregorianCalendar()
                .toZonedDateTime()
                .toLocalDate();
    }

    public LocalDateTime toLocalDateTime(XMLGregorianCalendar xmlDateTime) {

        if (xmlDateTime == null) {
            return null;
        }

        return xmlDateTime.toGregorianCalendar()
                .toZonedDateTime()
                .toLocalDateTime();
    }
    @Named("xmlGregorianCalendarToString")
    public static String xmlGregorianCalendarToString(XMLGregorianCalendar xmlDate) {

        if (xmlDate == null) {
            return null;
        }

        return xmlDate.toGregorianCalendar()
                .toZonedDateTime()
                .toLocalDate()
                .toString();
    }
}
