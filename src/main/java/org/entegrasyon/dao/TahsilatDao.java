package org.entegrasyon.dao;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.entegrasyon.entity.BTahsilat;
import org.entegrasyon.entity.Tahakkuk;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TahsilatDao {
    private static final Logger logger = LogManager.getLogger(TahsilatDao.class);

    public List<BTahsilat> findBySicilNoYil(Connection conn, String sicilNo, BigDecimal tahsilatYil) throws SQLException {
        List<BTahsilat> tahsilatList = new ArrayList<>();
        String query = "SELECT * FROM [GenelTahakkuk].[dbo].[BTahsilat] WHERE SicilNo = ? AND Yil = ?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, sicilNo.trim());
            ps.setFloat(2, tahsilatYil.floatValue());

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    BTahsilat tahsilat = new BTahsilat();
                    tahsilat.setmSiraNo(rs.getString("MSira_No"));
                    tahsilat.setmSeriNo(rs.getString("MSeri_No"));
                    tahsilat.setGelirKod(rs.getDouble("Gelir_Kod"));
                    tahsilat.setDonem(rs.getString("Donem"));
                    tahsilat.setSicilNo(rs.getInt("SicilNo"));
                    tahsilat.setAboneno(rs.getInt("Aboneno"));
                    tahsilat.setBeyan(rs.getInt("Beyan"));
                    tahsilat.setTahsilat(rs.getBigDecimal("Tahsilat"));
                    tahsilat.setMahsup(rs.getBigDecimal("Mahsup"));
                    tahsilat.setTarih(rs.getDate("Tarih") != null ? rs.getDate("Tarih").toLocalDate() : null);
                    tahsilat.setVezne(rs.getInt("Vezne"));
                    tahsilat.setAciklama(rs.getString("Aciklama"));
                    tahsilat.setOdendi(rs.getString("Odendi"));
                    tahsilat.setCeza(rs.getDouble("Ceza"));
                    tahsilat.setG_Faiz(rs.getBigDecimal("G_Faiz"));
                    tahsilat.setIslemKod(rs.getShort("Islem_Kod"));
                    tahsilat.setIslemTuru(rs.getShort("Islem_Turu"));
                    tahsilat.setAdi(rs.getString("Adi"));
                    tahsilat.setKod(rs.getDouble("Kod"));
                    tahsilat.setAboneTipi(rs.getShort("Abone_Tipi"));
                    tahsilat.setSonOdeme(rs.getString("Son_Odeme"));
                    tahsilat.setE1(rs.getString("E1"));
                    tahsilat.setE2(rs.getString("E2"));
                    tahsilat.setE3(rs.getString("E3"));
                    tahsilat.setE4(rs.getString("E4"));
                    tahsilat.setE5(rs.getString("E5"));
                    tahsilat.setHes(rs.getString("Hes"));
                    tahsilat.setAcik(rs.getString("Acik"));
                    tahsilat.setYil(rs.getFloat("Yil"));
                    tahsilat.setAy(rs.getString("Ay"));
                    tahsilat.setIrsno(rs.getInt("Irsno"));
                    tahsilat.setMuhTarih(rs.getDate("Muh_Tarih") != null ? rs.getDate("Muh_Tarih").toLocalDate() : null);
                    tahsilat.setYevmiye(rs.getInt("Yevmiye"));
                    tahsilat.setBilgisayar(rs.getString("Bilgisayar"));
                    tahsilat.setRecordId(rs.getLong("RecordId"));
                    tahsilat.setTahakkukReferansNo(rs.getLong("TahakkukReferansNo"));
                    tahsilat.setDekontNo(rs.getString("DekontNo"));
                    tahsilat.setAvantgardeIQVezneId(rs.getShort("AvantgardeIQVezneId"));

                    tahsilatList.add(tahsilat);
                }
            }
        }
        return tahsilatList;
    }
    public void insertTahsilatFromSp(Connection conn, String dekontNo, int mSira, String mSeri,
                                     Tahakkuk borc, BigDecimal tutar, String gelirKod,
                                     java.time.LocalDateTime thsTarih, int kayitId, String aciklama) throws SQLException {

        // SP'deki tüm kolonlar: DekontNo, MSira_No, MSeri_No, Gelir_Kod, Donem, SicilNo, Beyan, Tahsilat,
        // Mahsup, Tarih, AvantgardeIQVezneId, Aciklama, Odendi, TahakkukReferansNo, Aboneno, Islem_Kod, Vezne
        String sql = "INSERT INTO BTahsilat (DekontNo, MSira_No, MSeri_No, Gelir_Kod, Donem, SicilNo, " +
                "Beyan, Tahsilat, Mahsup, Tarih, AvantgardeIQVezneId, Aciklama, Odendi, " +
                "TahakkukReferansNo, Aboneno, Islem_Kod, Vezne) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, 0, ?, ?, ?, 2, ?, ?, 3, 108)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            String donem = borc.getYil() + "-" + borc.getAy();

            ps.setString(1, dekontNo);
            ps.setInt(2, mSira);
            ps.setString(3, mSeri);
            ps.setString(4, gelirKod);
            ps.setString(5, donem);
            ps.setInt(6, borc.getSicilNo());
            ps.setInt(7, borc.getBeyan());
            ps.setBigDecimal(8, tutar);
            ps.setDate(9, java.sql.Date.valueOf(thsTarih.toLocalDate()));
            ps.setInt(10, kayitId); // SP'deki @kayitId
            ps.setString(11, aciklama);
            ps.setLong(12, (long) borc.getRecordId());
            ps.setInt(13, borc.getAboneno());
            logger.info("DekontNo={} len={}", dekontNo,
                    dekontNo == null ? 0 : dekontNo.length());

            logger.info("MSeri={} len={}", mSeri,
                    mSeri == null ? 0 : mSeri.length());

            logger.info("GelirKod={} len={}", gelirKod,
                    gelirKod == null ? 0 : gelirKod.length());

            logger.info("Donem={} len={}", donem,
                    donem == null ? 0 : donem.length());

            logger.info("Aciklama={} len={}", aciklama,
                    aciklama == null ? 0 : aciklama.length());

            int count = ps.executeUpdate();

            logger.info("BTahsilat inserted rows={}", count);
        }
    }
    public void insertGecikmeTahsilati(Connection conn,
                                       String dekontNo,
                                       int mSira,
                                       String mSeri,
                                       Tahakkuk borc,
                                       java.time.LocalDateTime tahsilatTarihi,
                                       int kayitId) throws SQLException {

        String sql =
                "INSERT INTO BTahsilat (" +
                        "DekontNo, MSira_No, MSeri_No, Gelir_Kod, Donem, SicilNo, " +
                        "Beyan, Tahsilat, Mahsup, Tarih, AvantgardeIQVezneId, " +
                        "Aciklama, Odendi, TahakkukReferansNo, Aboneno, Islem_Kod" +
                        ") " +
                        "VALUES (" +
                        "?, ?, ?, " +
                        "53401, " +
                        "?, ?, ?, " +
                        "ROUND(dbo.Faiz2Hesapla(?, ?, ?, ?, ?),2) - ?, " +
                        "0, ?, ?, " +
                        "'Vergi ve Amme Alacaklari G.Zam', " +
                        "2, ?, ?, 3" +
                        ")";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            String donem = borc.getYil() + "-" + borc.getAy();

            int i = 1;

            ps.setString(i++, dekontNo);
            ps.setInt(i++, mSira);
            ps.setString(i++, mSeri);

            ps.setString(i++, donem);
            ps.setInt(i++, borc.getSicilNo());
            ps.setInt(i++, borc.getBeyan());

            // Faiz2Hesapla parametreleri
            ps.setDate(i++, java.sql.Date.valueOf(borc.getSonTarih()));
            ps.setBigDecimal(i++, borc.getOdeme());
            ps.setDate(i++, java.sql.Date.valueOf(tahsilatTarihi.toLocalDate()));
            ps.setString(i++, borc.getGelirKod());
            ps.setInt(i++, borc.getAboneno());

            // Çıkartılacak Odeme
            ps.setBigDecimal(i++, borc.getOdeme());

            // Tarih
            ps.setDate(i++, java.sql.Date.valueOf(tahsilatTarihi.toLocalDate()));

            // AvantgardeIQVezneId
            ps.setInt(i++, kayitId);

            // TahakkukReferansNo
            ps.setLong(i++, borc.getRecordId());

            // AboneNo
            ps.setInt(i++, borc.getAboneno());

            long start = System.currentTimeMillis();
            ps.executeUpdate();
            logger.info("gecikme UPDATE {} ms",
                    System.currentTimeMillis() - start);
        }
    }
}

