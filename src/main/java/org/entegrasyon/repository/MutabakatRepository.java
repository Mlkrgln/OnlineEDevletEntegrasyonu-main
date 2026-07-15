package org.entegrasyon.repository;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.entegrasyon.Enum.Database;
import org.entegrasyon.config.DatabaseConfig;
import org.entegrasyon.model.GunSonuYekunDTO;
import org.entegrasyon.model.MutabakatLogDTO;
import org.entegrasyon.model.request.DoGeneralReconciliationGDTO;

import javax.sql.DataSource;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalTime;

public class MutabakatRepository {

    private static final Logger logger = LogManager.getLogger(MutabakatRepository.class);


    public MutabakatRepository() {

    }

    public boolean isEndOfDayReached() {
        // Kurumun gün sonu mutabakat kabul saati sınırı (Örn: 23:00)
        LocalTime endOfDayLimit = LocalTime.of(23, 0);
        return LocalTime.now().isAfter(endOfDayLimit);
    }

    public boolean isAlreadyReconciled(String tarih, String gatewayMerchantId) {
        // yyyy-MM-dd -> MM/dd/yyyy dönüşümü
        String dbDate = tarih.substring(5, 7) + "/" + tarih.substring(8, 10) + "/" + tarih.substring(0, 4);
        String query = "SELECT COUNT(1) FROM Gelir.MutabakatOnay WHERE convert(date, Tarih) = ? AND VezneHariciId = ?";

        try (Connection con = DatabaseConfig.getConnection(Database.GENEL_TAHAKKUK);
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setString(1, dbDate);
            ps.setString(2, gatewayMerchantId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (Exception e) {
            logger.error("isAlreadyReconciled mükerrerlik sorgu hatası!", e);
        }
        return false;
    }

    public boolean compareTotals(GunSonuYekunDTO merchant, DoGeneralReconciliationGDTO gateway) {
        if (merchant == null || gateway == null) return false;

        int gatewayCount = Integer.parseInt(gateway.getGatewayTotalCount());
        BigDecimal gatewayAmount = new BigDecimal(gateway.getGatewayTotalAmount());

        boolean countCheck = merchant.getMerchantTotalCount().equals(gatewayCount);
        boolean amountCheck = merchant.getMerchantTotalAmount().compareTo(gatewayAmount) == 0;

        return countCheck && amountCheck;
    }

    public void saveMutabakat(MutabakatLogDTO dto) {
        String dbDate = dto.getTarih().substring(5, 7) + "/" + dto.getTarih().substring(8, 10) + "/" + dto.getTarih().substring(0, 4);
        String query = "INSERT INTO [Gelir].[MutabakatOnay] (VezneHariciId, Tarih, Adet, Toplam, IptalAdet, IptalTutar, Onay, KullaniciKod) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DatabaseConfig.getConnection(Database.GENEL_TAHAKKUK);
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, dto.getGatewayMerchantId());
            ps.setString(2, dbDate);
            ps.setInt(3, dto.getAdet());
            ps.setBigDecimal(4, dto.getToplam());
            ps.setInt(5, 0);
            ps.setBigDecimal(6, BigDecimal.ZERO);
            ps.setBoolean(7, dto.isOnay());
            ps.setInt(8, -1);

            ps.executeUpdate();
        } catch (Exception e) {
            logger.error("saveMutabakat insert hatası!", e);
            throw new RuntimeException(e);
        }
    }
}