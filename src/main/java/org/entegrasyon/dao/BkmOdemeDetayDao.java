package org.entegrasyon.dao;

import org.entegrasyon.model.PaymentDetailDTO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class BkmOdemeDetayDao {
    public void insertBkmOdemeDetay(
            Connection conn,
            Long bkmOdemeId,
            List<PaymentDetailDTO> detaylar)
            throws SQLException {

        String sql =
                "INSERT INTO BkmOdemeDetay(" +
                        "BkmOdemeId," +
                        "TahakkukRecordId," +
                        "AnaPara," +
                        "GecikmeTutari," +
                        "Tutar) " +
                        "VALUES(?,?,?,?,?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            for (PaymentDetailDTO detay : detaylar) {

                ps.setLong(1, bkmOdemeId);

                ps.setInt(2, detay.getRecordId());

                ps.setBigDecimal(3, detay.getAnaPara());

                ps.setBigDecimal(4, detay.getGecikmeTutari());

                ps.setBigDecimal(5, detay.getToplamTutar());

                ps.addBatch();
            }

            ps.executeBatch();
        }
    }
}
