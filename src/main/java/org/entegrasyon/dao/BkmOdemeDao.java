package org.entegrasyon.dao;

import org.entegrasyon.entity.BkmOdeme;
import org.entegrasyon.model.request.NotifyPaymentGDTO;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BkmOdemeDao {

    public Long insertBkmOdeme(
            Connection conn,
            String merchantTransactionId,
            String gatewayMerchantId,
            BigDecimal paymentAmount,
            String paymentCurrency,
            String paymentPreference,
            String paymentTransactionType)
            throws SQLException {

        String sql =
                "INSERT INTO BkmOdeme (" +
                        "MerchantTransactionId," +
                        "GatewayMerchantId," +
                        "PaymentAmount," +
                        "PaymentCurrency," +
                        "PaymentPreference," +
                        "PaymentTransactionType," +
                        "PaymentStatus," +
                        "RetryCount," +
                        "OlusturmaTarihi) " +
                        "VALUES (?,?,?,?,?,?,?,0,GETDATE())";

        try (PreparedStatement ps =
                     conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, merchantTransactionId);
            ps.setString(2, gatewayMerchantId);
            ps.setBigDecimal(3, paymentAmount);
            ps.setString(4, paymentCurrency);
            ps.setString(5, paymentPreference);
            ps.setString(6, paymentTransactionType);
            ps.setInt(7, 10); // Bekliyor

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
        }

        throw new SQLException("BkmOdeme oluşturulamadı.");
    }

    private void updateMerchantTransactionId(
            Connection conn,
            Long id) throws SQLException {

        String sql =
                "UPDATE BkmOdeme " +
                        "SET MerchantTransactionId=? " +
                        "WHERE Id=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, String.valueOf(id));
            ps.setLong(2, id);

            ps.executeUpdate();
        }
    }

    public Integer getPaymentStatus(
            Connection conn,
            List<Integer> recordIds) throws SQLException {

        if (recordIds == null || recordIds.isEmpty()) {
            return null;
        }

        StringBuilder inSql = new StringBuilder();

        for (int i = 0; i < recordIds.size(); i++) {
            if (i > 0) {
                inSql.append(",");
            }
            inSql.append("?");
        }

        String sql =
                "IF EXISTS ( " +
                        "   SELECT 1 " +
                        "   FROM BkmOdemeDetay d " +
                        "   INNER JOIN BkmOdeme o ON o.Id = d.BkmOdemeId " +
                        "   WHERE o.PaymentStatus = 10 " +
                        "   AND d.TahakkukRecordId IN (" + inSql + ") " +
                        ") " +
                        "   SELECT 10 " +
                        "ELSE IF EXISTS ( " +
                        "   SELECT 1 " +
                        "   FROM BkmOdemeDetay d " +
                        "   INNER JOIN BkmOdeme o ON o.Id = d.BkmOdemeId " +
                        "   WHERE o.PaymentStatus = 20 " +
                        "   AND d.TahakkukRecordId IN (" + inSql + ") " +
                        ") " +
                        "   SELECT 20 " +
                        "ELSE " +
                        "   SELECT NULL";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            int index = 1;

            // İlk IN (...) için parametreler
            for (Integer id : recordIds) {
                ps.setInt(index++, id);
            }

            // İkinci IN (...) için parametreler
            for (Integer id : recordIds) {
                ps.setInt(index++, id);
            }

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    int status = rs.getInt(1);

                    if (!rs.wasNull()) {
                        return status;
                    }
                }
            }
        }

        return null;
    }
    public void updateToSuccess(
            Connection conn,
            Long id,
            NotifyPaymentGDTO request,
            String notificationReferenceNumber)
            throws SQLException {

        String sql =
                "UPDATE BkmOdeme SET " +
                        "PaymentStatus = ?, " +
                        "NotificationStatus = ?, " +
                        "BankCode = ?, " +
                        "OrderId = ?, " +
                        "Description = ?, " +
                        "PaymentChannel = ?, " +
                        "PaymentDate = ?, " +
                        "ReconciliationDate = ?, " +
                        "SurchargeAmount = ?, " +
                        "NotificationReferenceNumber = ?, " +
                        "TamamlanmaTarihi = GETDATE() " +
                        "WHERE Id = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, 20); // PaymentStatus
            ps.setInt(2, 20); // NotificationStatus

            ps.setString(3, request.getBankCode());
            ps.setString(4, request.getOrderId());
            ps.setString(5, request.getDescription());
            ps.setString(6, request.getPaymentChannel());

            ps.setTimestamp(
                    7,
                    Timestamp.valueOf(request.getPaymentDate()));

            ps.setDate(
                    8,
                    Date.valueOf(request.getReconciliationDate()));

            ps.setBigDecimal(9, request.getSurchargeAmount());

            ps.setString(10, notificationReferenceNumber);

            ps.setLong(11, id);

            ps.executeUpdate();
        }
    }

    public BkmOdeme findByMerchantTransactionId(
            Connection conn,
            String merchantTransactionId)
            throws SQLException {

        String sql =
                "SELECT * FROM BkmOdeme WHERE MerchantTransactionId=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, merchantTransactionId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    BkmOdeme odeme = new BkmOdeme();

                    odeme.setId(rs.getLong("Id"));
                    odeme.setMerchantTransactionId(rs.getString("MerchantTransactionId"));
                    odeme.setGatewayMerchantId(rs.getString("GatewayMerchantId"));
                    odeme.setOrderId(rs.getString("OrderId"));
                    odeme.setBankCode(rs.getString("BankCode"));
                    odeme.setPaymentChannel(rs.getString("PaymentChannel"));
                    odeme.setPaymentTransactionType(rs.getString("PaymentTransactionType"));
                    odeme.setDescription(rs.getString("Description"));
                    odeme.setPaymentAmount(rs.getBigDecimal("PaymentAmount"));
                    odeme.setSurchargeAmount(rs.getBigDecimal("SurchargeAmount"));
                    odeme.setPaymentCurrency(rs.getString("PaymentCurrency"));
                    odeme.setNotificationReferenceNumber(rs.getString("NotificationReferenceNumber"));
                    odeme.setBankTransactionId(rs.getString("BankTransactionId"));
                    odeme.setDekontNo(rs.getString("DekontNo"));
                    odeme.setSonucKodu(rs.getString("SonucKodu"));
                    odeme.setSonucMesaji(rs.getString("SonucMesaji"));
                    odeme.setRetryCount(rs.getInt("RetryCount"));
                    odeme.setPaymentStatus(rs.getInt("PaymentStatus"));
                    int notificationStatus = rs.getInt("NotificationStatus");

                    if (rs.wasNull()) {
                        odeme.setNotificationStatus(null);
                    } else {
                        odeme.setNotificationStatus(notificationStatus);
                    }

                    return odeme;
                }
            }
        }

        return null;
    }

    public List<Long> getRecordIdsFromDetay(
            Connection conn,
            Long bkmOdemeId)
            throws SQLException {

        List<Long> list = new ArrayList<>();

        String sql =
                "SELECT TahakkukRecordId " +
                        "FROM BkmOdemeDetay " +
                        "WHERE BkmOdemeId=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, bkmOdemeId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    list.add(rs.getLong("TahakkukRecordId"));
                }
            }
        }

        return list;
    }
//    public boolean existsWaitingPayment(
//            Connection conn,
//            List<Integer> recordIds) throws SQLException {
//
//        if (recordIds == null || recordIds.isEmpty()) {
//            return false;
//        }
//
//        StringBuilder inSql = new StringBuilder();
//
//        for (int i = 0; i < recordIds.size(); i++) {
//            if (i > 0) {
//                inSql.append(",");
//            }
//            inSql.append("?");
//        }
//
//        String sql =
//                "SELECT COUNT(*) " +
//                        "FROM BkmOdemeDetay d " +
//                        "INNER JOIN BkmOdeme o ON o.Id = d.BkmOdemeId " +
//                        "WHERE o.PaymentStatus IN (10,20) " +
//                        "AND d.TahakkukRecordId IN (" + inSql.toString() + ")";
//
//        PreparedStatement ps = conn.prepareStatement(sql);
//
//        int index = 1;
//
//        // 10 = Bekliyor
//        ps.setInt(index++, 10);
//
//        for (Integer id : recordIds) {
//            ps.setInt(index++, id);
//        }
//
//        ResultSet rs = ps.executeQuery();
//
//        boolean sonuc = false;
//
//        if (rs.next()) {
//            sonuc = rs.getInt(1) > 0;
//        }
//
//        rs.close();
//        ps.close();
//
//        return sonuc;
//    }
}