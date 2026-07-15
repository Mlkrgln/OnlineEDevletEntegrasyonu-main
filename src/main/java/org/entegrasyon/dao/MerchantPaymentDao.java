package org.entegrasyon.dao;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.entegrasyon.model.MerchantPaymentResultDTO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MerchantPaymentDao {

    private static final Logger logger = LogManager.getLogger(MerchantPaymentDao.class);

    public List<MerchantPaymentResultDTO> findMerchantPayments(Connection conn,
                                                               String tckn,
                                                               String merchantTransactionId)
            throws SQLException {

        List<MerchantPaymentResultDTO> resultList = new ArrayList<>();

        StringBuilder sql = new StringBuilder();

        sql.append(
                "SELECT " +
                        "O.MerchantTransactionId, " +
                        "O.OrderId, " +
                        "O.BankCode, " +
                        "O.PaymentAmount, " +
                        "O.PaymentCurrency, " +
                        "O.SurchargeAmount, " +
                        "O.PaymentChannel, " +
                        "O.Description, " +
                        "O.PaymentDate, " +
                        "O.ReconciliationDate, " +

                        "T.RecordId, " +
                        "T.TahakkukReferansNo, " +
                        "T.DekontNo, " +
                        "T.MSeri_No, " +
                        "T.MSira_No, " +
                        "T.Vezne " +

                        "FROM dbo.BTahsilat T " +

                        "INNER JOIN dbo.BkmOdemeDetay D " +
                        "ON D.TahakkukRecordId = T.TahakkukReferansNo " +

                        "INNER JOIN dbo.BkmOdeme O " +
                        "ON O.Id = D.BkmOdemeId " +

                        "WHERE T.SicilNo = (" +
                        "SELECT TOP(1) SicilNo " +
                        "FROM dbo.Sicil " +
                        "WHERE TC_Kimlik = ?)"
        );

        if (merchantTransactionId != null && !merchantTransactionId.trim().isEmpty()) {
            sql.append(" AND O.MerchantTransactionId = ?");
        }

        try (PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            ps.setString(1, tckn.trim());

            if (merchantTransactionId != null && !merchantTransactionId.trim().isEmpty()) {
                ps.setString(2, merchantTransactionId.trim());
            }

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    MerchantPaymentResultDTO dto = new MerchantPaymentResultDTO();

                    // BkmOdeme
                    dto.setMerchantTransactionId(rs.getString("MerchantTransactionId"));
                    dto.setOrderId(rs.getString("OrderId"));
                    dto.setBankCode(rs.getString("BankCode"));
                    dto.setPaymentAmount(rs.getBigDecimal("PaymentAmount"));
                    dto.setPaymentCurrency(rs.getString("PaymentCurrency"));
                    dto.setSurchargeAmount(rs.getBigDecimal("SurchargeAmount"));
                    dto.setPaymentChannel(rs.getString("PaymentChannel"));
                    dto.setDescription(rs.getString("Description"));

                    if (rs.getTimestamp("PaymentDate") != null) {
                        dto.setPaymentDate(
                                rs.getTimestamp("PaymentDate")
                                        .toLocalDateTime()
                                        .toLocalDate());
                    }

                    if (rs.getDate("ReconciliationDate") != null) {
                        dto.setReconciliationDate(
                                rs.getDate("ReconciliationDate")
                                        .toLocalDate());
                    }

                    // BTahsilat
                    dto.setRecordId(rs.getLong("RecordId"));
                    dto.setTahakkukReferansNo(rs.getLong("TahakkukReferansNo"));
                    dto.setDekontNo(rs.getString("DekontNo"));
                    dto.setmSeriNo(rs.getString("MSeri_No"));
                    dto.setmSiraNo(rs.getString("MSira_No"));
                    dto.setVezne(rs.getInt("Vezne"));

                    resultList.add(dto);
                }
            }
        }

        return resultList;
    }
}