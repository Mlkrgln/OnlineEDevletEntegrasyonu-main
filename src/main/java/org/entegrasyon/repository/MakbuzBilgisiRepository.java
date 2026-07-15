package org.entegrasyon.repository;

import org.entegrasyon.model.MakbuzNoInfo;
import java.sql.*;

public class MakbuzBilgisiRepository {

    /**
     * SP'deki ilk SELECT işlemini yapar.
     * ROWLOCK ve XLOCK kullanarak aynı anda başka bir işlemin aynı makbuz numarasını almasını engeller.
     */
    public MakbuzNoInfo getNextMakbuzNoAndLock(Connection conn, int vezneId) throws SQLException {

        String sql =
                "SELECT MakbuzSiraNo, MakbuzSeriNo " +
                        "FROM Gelir.Vezne WITH (ROWLOCK, XLOCK) " +
                        "WHERE VezneId = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, vezneId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new MakbuzNoInfo(
                            rs.getInt("MakbuzSiraNo"),
                            rs.getString("MakbuzSeriNo")
                    );
                }

                throw new SQLException("Vezne kaydı bulunamadı! Vezne ID: " + vezneId);
            }
        }
    }

    /**
     * SP'nin en sonundaki UPDATE işlemini yapar.
     */
    public void incrementMakbuzSiraNo(Connection conn, int vezneId) throws SQLException {
        String sql = "UPDATE Gelir.Vezne SET MakbuzSiraNo = ISNULL(MakbuzSiraNo, 0) + 1 WHERE VezneId = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, vezneId);
            ps.executeUpdate();
        }
    }
}