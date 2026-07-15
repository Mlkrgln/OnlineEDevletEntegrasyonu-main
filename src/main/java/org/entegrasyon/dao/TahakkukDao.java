package org.entegrasyon.dao;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.entegrasyon.entity.Tahakkuk;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.entegrasyon.model.PaymentDetailDTO;
import org.entegrasyon.model.response.BorcBilgisiDTO;
import org.entegrasyon.model.response.GecikmeFaiziSonucuDTO;
import org.entegrasyon.utils.GecikmeFaiziHesaplama;
import org.entegrasyon.utils.JAXBMapperUtil;

public class TahakkukDao {
    private static final Logger logger = LogManager.getLogger(TahakkukDao.class);
    public List<Tahakkuk> findBySicilNoYil(Connection conn, String sicilNo, BigDecimal tahakkukYil) throws SQLException {
        List<Tahakkuk> tahakkukList = new ArrayList<>();
        String query = "SELECT * FROM Tahakkuk WHERE SicilNo = ? AND Yil = ?";

        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, sicilNo);
            stmt.setBigDecimal(2, tahakkukYil);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Tahakkuk tahakkuk = new Tahakkuk();
                    tahakkuk.setSicilNo(rs.getInt("SicilNo"));
                    tahakkuk.setAboneno(rs.getInt("Aboneno"));
                    tahakkuk.setGelirKod(rs.getString("GelirKod"));
                    tahakkuk.setBeyan(rs.getInt("Beyan"));
                    tahakkuk.setSonTarih(JAXBMapperUtil.getLocalDate(rs, "SonTarih"));
                    tahakkuk.setYil(rs.getInt("Yil"));
                    tahakkuk.setAy(rs.getString("Ay"));
                    tahakkuk.setSira(rs.getInt("Sira"));
                    tahakkuk.setMatrah(rs.getBigDecimal("Matrah"));
                    tahakkuk.setOran(rs.getBigDecimal("Oran"));
                    tahakkuk.setTahakkuk(rs.getBigDecimal("Tahakkuk"));
                    tahakkuk.setOdeme(rs.getBigDecimal("Odeme"));
                    tahakkuk.setFaiz(rs.getBigDecimal("Faiz"));
                    tahakkuk.setGenelToplam(rs.getBigDecimal("GenelToplam"));
                    tahakkuk.setTur(rs.getString("Tur"));
                    tahakkuk.setSeri(rs.getString("Seri"));
                    tahakkuk.setSiraNo(rs.getString("Sira_No"));
                    tahakkuk.setmSiraNo(rs.getString("MSira_No"));
                    tahakkuk.setmSeriNo(rs.getString("MSeri_No"));
                    tahakkuk.setThkTarih(JAXBMapperUtil.getLocalDate(rs, "Thk_Tarih"));
                    tahakkuk.setAdi(rs.getString("Adi"));
                    tahakkuk.setTaksitli(rs.getBoolean("Taksitli"));
                    tahakkuk.setFark(rs.getBigDecimal("Fark"));
                    tahakkuk.setAciklama(rs.getString("Aciklama"));
                    tahakkuk.setThsTarih(JAXBMapperUtil.getLocalDate(rs, "Ths_Tarih"));
                    tahakkuk.setAcik(rs.getString("Acik"));
                    tahakkuk.setIlkIndex(rs.getInt("IlkIndex"));
                    tahakkuk.setSonIndex(rs.getInt("SonIndex"));
                    tahakkuk.setKulNo(rs.getString("Kul_no"));
                    tahakkuk.setMuhTarih(JAXBMapperUtil.getLocalDate(rs, "Muh_Tarih"));
                    tahakkuk.setOde(rs.getString("Ode"));
                    tahakkuk.setMahsup(rs.getBigDecimal("Mahsup"));
                    tahakkuk.setBilgisayar(rs.getString("Bilgisayar"));
                    tahakkuk.setAf(rs.getBoolean("Af"));
                    tahakkuk.setRecordId(rs.getInt("RecordId"));
                    tahakkuk.setDekontNo(rs.getString("DekontNo"));
                    tahakkuk.setOdemeEmriNo(rs.getString("OdemeEmriNo"));
                    tahakkuk.setIcraNo(rs.getString("IcraNo"));
                    tahakkuk.setReferansKayit(rs.getString("ReferansKayit"));

                    tahakkukList.add(tahakkuk);
                }
            }
        }
        return tahakkukList;
    }
    public List<Tahakkuk> findBySicilNo(Connection conn, String sicilNo) throws SQLException {
        List<Tahakkuk> tahakkukList = new ArrayList<>();
        String query = "SELECT * FROM dbo.Tahakkuk WHERE SicilNo = ?";

        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, sicilNo);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Tahakkuk tahakkuk = new Tahakkuk();
                    tahakkuk.setSicilNo(rs.getInt("SicilNo"));
                    tahakkuk.setAboneno(rs.getInt("Aboneno"));
                    tahakkuk.setGelirKod(rs.getString("GelirKod"));
                    tahakkuk.setBeyan(rs.getInt("Beyan"));
                    tahakkuk.setSonTarih(JAXBMapperUtil.getLocalDate(rs, "SonTarih"));
                    tahakkuk.setYil(rs.getInt("Yil"));
                    tahakkuk.setAy(rs.getString("Ay"));
                    tahakkuk.setSira(rs.getInt("Sira"));
                    tahakkuk.setMatrah(rs.getBigDecimal("Matrah"));
                    tahakkuk.setOran(rs.getBigDecimal("Oran"));
                    tahakkuk.setTahakkuk(rs.getBigDecimal("Tahakkuk"));
                    tahakkuk.setOdeme(rs.getBigDecimal("Odeme"));
                    tahakkuk.setFaiz(rs.getBigDecimal("Faiz"));
                    tahakkuk.setGenelToplam(rs.getBigDecimal("GenelToplam"));
                    tahakkuk.setTur(rs.getString("Tur"));
                    tahakkuk.setSeri(rs.getString("Seri"));
                    tahakkuk.setSiraNo(rs.getString("Sira_No"));
                    String mSiraNo = rs.getString("MSira_No");
                    tahakkuk.setmSiraNo(mSiraNo);
                    tahakkuk.setmSeriNo(rs.getString("MSeri_No"));
                    tahakkuk.setThkTarih(JAXBMapperUtil.getLocalDate(rs, "Thk_Tarih"));
                    tahakkuk.setAdi(rs.getString("Adi"));
                    tahakkuk.setTaksitli(rs.getBoolean("Taksitli"));
                    tahakkuk.setFark(rs.getBigDecimal("Fark"));
                    tahakkuk.setAciklama(rs.getString("Aciklama"));
                    tahakkuk.setThsTarih(JAXBMapperUtil.getLocalDate(rs, "Ths_Tarih"));
                    tahakkuk.setAcik(rs.getString("Acik"));
                    tahakkuk.setIlkIndex(rs.getInt("IlkIndex"));
                    tahakkuk.setSonIndex(rs.getInt("SonIndex"));
                    tahakkuk.setKulNo(rs.getString("Kul_no"));
                    tahakkuk.setMuhTarih(JAXBMapperUtil.getLocalDate(rs, "Muh_Tarih"));
                    tahakkuk.setOde(rs.getString("Ode"));
                    tahakkuk.setMahsup(rs.getBigDecimal("Mahsup"));
                    tahakkuk.setBilgisayar(rs.getString("Bilgisayar"));
                    tahakkuk.setAf(rs.getBoolean("Af"));
                    tahakkuk.setRecordId(rs.getInt("RecordId"));
                    tahakkuk.setDekontNo(rs.getString("DekontNo"));
                    tahakkuk.setOdemeEmriNo(rs.getString("OdemeEmriNo"));
                    tahakkuk.setIcraNo(rs.getString("IcraNo"));
                    tahakkuk.setReferansKayit(rs.getString("ReferansKayit"));
                    if (mSiraNo == null || mSiraNo.trim().equals("0")) {
                        tahakkukList.add(tahakkuk);
                    }
                }
            }
        }

        return tahakkukList.isEmpty() ? null : tahakkukList;

    }

    public boolean validateOwnership(
            Connection conn,
            Integer sicilNo,
            List<Integer> recordIds) throws SQLException {

        if (recordIds == null || recordIds.isEmpty()) {
            return false;
        }

        String inSql = recordIds.stream()
                .map(id -> "?")
                .collect(Collectors.joining(","));

        String sql =
                "SELECT COUNT(*) " +
                        "FROM Tahakkuk " +
                        "WHERE SicilNo = ? " +
                        "AND MSira_No = 0 " +
                        "AND RecordId IN (" + inSql + ")";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            int index = 1;

            ps.setInt(index++, sicilNo);

            for (Integer recordId : recordIds) {
                ps.setInt(index++, recordId);
            }

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt(1) == recordIds.size();
                }
            }
        }

        return false;
    }
    public BigDecimal calculateTotal(Connection conn,
                                     List<Integer> recordIds) throws SQLException {

        String inSql = recordIds.stream()
                .map(id -> "?")
                .collect(Collectors.joining(","));

        String sql = "SELECT SUM(Odeme) " +
                "FROM Tahakkuk " +
                "WHERE RecordId IN (" + inSql + ")";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            for (int i = 0; i < recordIds.size(); i++) {
                ps.setInt(i + 1, recordIds.get(i));
            }

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                BigDecimal total = rs.getBigDecimal(1);
                return total != null ? total : BigDecimal.ZERO;
            }
        }

        return BigDecimal.ZERO;
    }
    public Tahakkuk findByIdForPayment(Connection conn, Integer recordId) throws SQLException {
        // SP'deki SELECT mantığının birebir Java karşılığı
        String query = "SELECT T.SicilNo, T.Aboneno, T.Beyan, T.SonTarih, T.Yil, T.Ay, T.RecordId, T.GelirKod as OrijinalGelirKod, " +
                "case when T.AboneNo > 0 then isnull(b.Gelir_Kod, T.GelirKod) else T.GelirKod end as GelirKod, " +
                "case when T.AboneNo > 0 and T.GelirKod = '31258' then isnull(b.Tutar, T.Odeme) else T.Odeme end as Odeme, " +
                "case when T.AboneNo > 0 then isnull(b.Aciklama, T.Aciklama) else T.Aciklama end as Aciklama " +
                "FROM Tahakkuk AS T " +
                "LEFT JOIN dbo.TSuTahak b ON b.AboneNo = T.AboneNo AND b.TahakkukNo = T.Beyan " +
                "WHERE T.RecordId = ? AND T.MSira_No = 0"; // SP'deki 'and T.MSira_No = 0' kontrolü

        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, recordId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Tahakkuk t = new Tahakkuk();
                    t.setSicilNo(rs.getInt("SicilNo"));
                    t.setAboneno(rs.getInt("Aboneno"));
                    t.setBeyan(rs.getInt("Beyan"));
                    t.setSonTarih(JAXBMapperUtil.getLocalDate(rs, "SonTarih"));
                    t.setYil(rs.getInt("Yil"));
                    t.setAy(rs.getString("Ay"));
                    t.setRecordId(rs.getInt("RecordId"));
                    t.setGelirKod(rs.getString("GelirKod")); // SP'deki case-when sonucu
                    t.setOdeme(rs.getBigDecimal("Odeme"));   // SP'deki case-when sonucu
                    t.setAciklama(rs.getString("Aciklama")); // SP'deki case-when sonucu
                    return t;
                }
            }
        }
        return null;
    }

    public void updateTahakkukForPaymentFull(Connection conn, int recordId, String sicilNo, String dekontNo,
                                             String mSeri, int mSira, java.time.LocalDateTime thsTarih) throws SQLException {
        // SP: SET DekontNo=..., MSeri_No=..., MSira_No=..., Ths_Tarih=..., Faiz=..., GenelToplam=...
        // SP'deki Faiz ve GenelToplam hesaplaması tetikleyici (trigger) veya fonksiyonla yapıldığı için burada parametrik geçiyoruz.
        String sql = "UPDATE Tahakkuk SET " +
                "DekontNo = ?, MSeri_No = ?, MSira_No = ?, Ths_Tarih = ?, " +
                "Faiz = ROUND(dbo.Faiz2Hesapla(SonTarih, Odeme, GETDATE(), GelirKod, AboneNo), 2) - Odeme, " +
                "GenelToplam = ROUND(dbo.Faiz2Hesapla(SonTarih, Odeme, GETDATE(), GelirKod, Aboneno), 2) " +
                "WHERE SicilNo = ? AND RecordId = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, dekontNo);
            ps.setString(2, mSeri);
            ps.setInt(3, mSira);
            ps.setDate(4, java.sql.Date.valueOf(thsTarih.toLocalDate()));
            ps.setString(5, sicilNo);
            ps.setInt(6, recordId);
            long start = System.currentTimeMillis();
            ps.executeUpdate();
            logger.info("Tahakkuk UPDATE {} ms",
                    System.currentTimeMillis() - start);
        }
    }
    public BigDecimal calculatePaymentAmount(
            Connection conn,
            List<Integer> recordIds) throws SQLException {

        BigDecimal toplam = BigDecimal.ZERO;

        for (Integer recordId : recordIds) {

            Tahakkuk tahakkuk =
                    findByIdForPayment(conn, recordId);

            if (tahakkuk == null) {
                continue;
            }

            BorcBilgisiDTO borc =
                    new BorcBilgisiDTO();

            borc.setOdenecekTutar(tahakkuk.getOdeme());

            borc.setSonOdemeTarihi(
                    JAXBMapperUtil.convertLocalDateToDate(
                            tahakkuk.getSonTarih()));

            borc.setTahakkukTarihi(
                    JAXBMapperUtil.convertLocalDateToDate(
                            tahakkuk.getThkTarih()));

            GecikmeFaiziSonucuDTO sonuc =
                    GecikmeFaiziHesaplama
                            .hesaplaBorcGecikmeFaizi(borc);

            if (sonuc != null) {

                toplam =
                        toplam.add(sonuc.getBorcTutar());

            } else {

                toplam =
                        toplam.add(tahakkuk.getOdeme());
            }
        }

        return toplam;
    }
    public List<PaymentDetailDTO> calculatePaymentDetails(
            Connection conn,
            List<Integer> recordIds) throws SQLException {

        List<PaymentDetailDTO> result = new ArrayList<>();

        List<Tahakkuk> tahakkukList = findByRecordIds(conn, recordIds);

        for (Tahakkuk tahakkuk : tahakkukList) {

            BorcBilgisiDTO borc = new BorcBilgisiDTO();

            borc.setSonOdemeTarihi(
                    JAXBMapperUtil.convertLocalDateToDate(
                            tahakkuk.getSonTarih()));

            borc.setOdenecekTutar(
                    tahakkuk.getOdeme());

            GecikmeFaiziSonucuDTO faiz =
                    GecikmeFaiziHesaplama.hesaplaBorcGecikmeFaizi(borc);

            PaymentDetailDTO dto = new PaymentDetailDTO();

            dto.setRecordId(tahakkuk.getRecordId());

            dto.setAnaPara(tahakkuk.getOdeme());

            dto.setGecikmeTutari(
                    faiz != null
                            ? faiz.getGecikmeZammiTutari()
                            : BigDecimal.ZERO);

            dto.setToplamTutar(
                    dto.getAnaPara().add(dto.getGecikmeTutari()));

            result.add(dto);
        }

        return result;
    }
    public List<Tahakkuk> findByRecordIds(
            Connection conn,
            List<Integer> recordIds) throws SQLException {

        List<Tahakkuk> list = new ArrayList<>();

        if (recordIds == null || recordIds.isEmpty()) {
            return list;
        }

        String inSql = recordIds.stream()
                .map(id -> "?")
                .collect(Collectors.joining(","));

        String sql =
                "SELECT * " +
                        "FROM Tahakkuk " +
                        "WHERE RecordId IN (" + inSql + ")";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            int index = 1;

            for (Integer recordId : recordIds) {
                ps.setInt(index++, recordId);
            }

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Tahakkuk t = new Tahakkuk();

                    t.setRecordId(rs.getInt("RecordId"));
                    t.setOdeme(rs.getBigDecimal("Odeme"));
                    t.setSonTarih(JAXBMapperUtil.getLocalDate(rs,"SonTarih"));
                    t.setThkTarih(JAXBMapperUtil.getLocalDate(rs,"Thk_Tarih"));
                    t.setGelirKod(rs.getString("GelirKod"));
                    t.setAboneno(rs.getInt("Aboneno"));

                    list.add(t);
                }
            }
        }

        return list;
    }
    // Kod tekrarını önlemek için mapping yardımcısı
//    private Tahakkuk mapResultSetToTahakkuk(ResultSet rs) throws SQLException {
//        Tahakkuk tahakkuk = new Tahakkuk();
//        tahakkuk.setSicilNo(rs.getInt("SicilNo"));
//        tahakkuk.setAboneno(rs.getInt("Aboneno"));
//        tahakkuk.setGelirKod(rs.getString("GelirKod"));
//        tahakkuk.setBeyan(rs.getInt("Beyan"));
//        tahakkuk.setSonTarih(JAXBMapperUtil.getLocalDate(rs, "SonTarih"));
//        tahakkuk.setYil(rs.getInt("Yil"));
//        tahakkuk.setAy(rs.getString("Ay"));
//        tahakkuk.setOdeme(rs.getBigDecimal("Odeme"));
//        tahakkuk.setFaiz(rs.getBigDecimal("Faiz"));
//        tahakkuk.setGenelToplam(rs.getBigDecimal("GenelToplam"));
//        tahakkuk.setAciklama(rs.getString("Aciklama"));
//        tahakkuk.setRecordId(rs.getInt("RecordId"));
//        tahakkuk.setDekontNo(rs.getString("DekontNo"));
//        tahakkuk.setmSiraNo(rs.getString("MSira_No"));
//        tahakkuk.setmSeriNo(rs.getString("MSeri_No"));
//        // ... diğer setleme işlemleri aynı kalacak
//        return tahakkuk;
//    }

}
