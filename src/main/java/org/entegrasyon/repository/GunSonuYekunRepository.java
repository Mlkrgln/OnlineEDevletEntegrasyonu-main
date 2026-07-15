package org.entegrasyon.repository;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.entegrasyon.Enum.Database;
import org.entegrasyon.config.DatabaseConfig;
import org.entegrasyon.model.GunSonuYekunDTO;

import javax.sql.DataSource;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


public class GunSonuYekunRepository {

    private static final Logger logger = LogManager.getLogger(GunSonuYekunRepository.class);


    public GunSonuYekunRepository() {

    }

    public GunSonuYekunDTO getGunSonuYekun(String tarih, String gatewayMerchantId) {
        return getGunSonuYekunAdvanced("", "", tarih, gatewayMerchantId);
    }

    public GunSonuYekunDTO getGunSonuYekunByBank(String tarih, String bankaKodu) {
        return getGunSonuYekunAdvanced(bankaKodu, "", tarih, "");
    }

    public GunSonuYekunDTO getGunSonuYekunByBankAndTransactionType(String tarih, String bankaKodu, String transactionType) {
        return getGunSonuYekunAdvanced(bankaKodu, "", tarih, "");
    }

    private GunSonuYekunDTO getGunSonuYekunAdvanced(String subeKodu, String giseNo, String tarih, String gatewayMerchantId) {
        GunSonuYekunDTO dto = new GunSonuYekunDTO();
        dto.setMerchantTotalCount(0);
        dto.setMerchantTotalAmount(BigDecimal.ZERO);

        // yyyy-MM-dd (Örn: 2026-06-15) -> SQL Server için MM/dd/yyyy (06/15/2026) formatına dönüşüm
        String dbDate = tarih.substring(5, 7) + "/" + tarih.substring(8, 10) + "/" + tarih.substring(0, 4);

        StringBuilder sb = new StringBuilder();
        sb.append("SELECT ")
                .append("  ISNULL(SUM(aa.TahsilatMakbuzAdet), 0) - ISNULL(SUM(aa.IptalMakbuzAdet), 0) AS NetAdet, ")
                .append("  ISNULL(SUM(aa.TahsilatToplamTutar), 0) - ISNULL(SUM(aa.IptalToplam), 0) AS NetTutar ")
                .append("FROM ( ")
                .append("  SELECT 1 AS TahsilatMakbuzAdet, SUM(Tahsilat) AS TahsilatToplamTutar, 0 AS IptalMakbuzAdet, 0 AS IptalToplam ")
                .append("  FROM dbo.BTahsilat WHERE convert(date, Tarih) = ? AND AvantgardeIQVezneId = ? ");

        if (subeKodu != null && subeKodu.trim().length() > 0) {
            sb.append(" AND substring(DekontNo, 1, charindex('/', DekontNo + '/') - 1) = ? ");
        }
        if (giseNo != null && giseNo.trim().length() > 0) {
            sb.append(" AND substring(DekontNo, charindex('/', DekontNo + '/') + 1, 5) = ? ");
        }
        sb.append("  GROUP BY MSira_No ");

        sb.append("  UNION ALL ")
                .append("  SELECT 0 AS TahsilatMakbuzAdet, 0 AS TahsilatToplamTutar, 1 AS IptalMakbuzAdet, SUM(Tahsilat) AS IptalToplam ")
                .append("  FROM dbo.TahsilatIptal WHERE convert(date, Tarih) = ? AND AvantgardeIQVezneId = ? ");

        if (subeKodu != null && subeKodu.trim().length() > 0) {
            sb.append(" AND substring(DekontNo, 1, charindex('/', DekontNo + '/') - 1) = ? ");
        }
        if (giseNo != null && giseNo.trim().length() > 0) {
            sb.append(" AND substring(DekontNo, charindex('/', DekontNo + '/') + 1, 5) = ? ");
        }
        sb.append("  GROUP BY MSira_No ")
                .append(") AS aa");

        try (Connection con = DatabaseConfig.getConnection(Database.GENEL_TAHAKKUK);
             PreparedStatement ps = con.prepareStatement(sb.toString())) {

            int idx = 1;
            // Tahsilat Parametreleri
            ps.setString(idx++, dbDate);
            ps.setString(idx++, gatewayMerchantId);
            if (subeKodu != null && subeKodu.trim().length() > 0) ps.setString(idx++, subeKodu);
            if (giseNo != null && giseNo.trim().length() > 0) ps.setString(idx++, giseNo);

            // İptal Parametreleri
            ps.setString(idx++, dbDate);
            ps.setString(idx++, gatewayMerchantId);
            if (subeKodu != null && subeKodu.trim().length() > 0) ps.setString(idx++, subeKodu);
            if (giseNo != null && giseNo.trim().length() > 0) ps.setString(idx++, giseNo);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    dto.setMerchantTotalCount(rs.getInt("NetAdet"));
                    dto.setMerchantTotalAmount(rs.getBigDecimal("NetTutar") != null ?
                            rs.getBigDecimal("NetTutar").setScale(2, BigDecimal.ROUND_UP) : BigDecimal.ZERO);
                }
            }
        } catch (Exception e) {
            logger.error("getGunSonuYekunAdvanced sorgusu çalıştırılırken hata oluştu!", e);
        }

        return dto;
    }
}