package org.entegrasyon.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Map;

public class BkmOdemeParametreDao {
    public void insertBkmOdemeParametre(Connection conn, Long bkmOdemeId, Map<String,String> params) throws SQLException {
        String sql = "INSERT INTO BkmOdemeParametre (BkmOdemeId, ParamKey, ParamValue) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            for(Map.Entry<String,String> entry : params.entrySet()){
                ps.setLong(1, bkmOdemeId);
                ps.setString(2, entry.getKey());
                ps.setString(3, entry.getValue());
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }
}
