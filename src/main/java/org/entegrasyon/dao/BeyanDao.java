package org.entegrasyon.dao;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.entegrasyon.model.response.BeyanBilgisiDTO;
import org.entegrasyon.repository.BeyanBilgisiSorgulaRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BeyanDao {
    private static final Logger logger = LogManager.getLogger(BeyanDao.class);
    public List<BeyanBilgisiDTO> getBeyanListesi(Connection connection, String sicilNo, String tableName) throws SQLException {
        logger.debug("getBeyanListesi metodu başlatıldı. Sicil No: {}, Tablo: {}", sicilNo, tableName);

        String query;
        switch (tableName) {
            case "ArsaBildirim":
                query = "SELECT Kod,BTarih,Ada,Pafta_No,Parsel,Beyan_Rayic,Arsa_Yuzolcum,Hisse FROM [GenelTahakkuk].[dbo].[ArsaBildirim] WHERE SicilNo = ?";
                break;
            case "BinaBildirim":
                query = "SELECT Kod,BTarih,Ada,Pafta_No,Parsel,Beyan_Rayic,Arsa_Pay_Oran,Arsa_Alani FROM [GenelTahakkuk].[dbo].[BinaBildirim] WHERE SicilNo = ?";
                break;
            case "AraziBildirim":
                query = "SELECT Kod,BTarih,Ada,Pafta_No,Parsel,Beyan_Rayic,Arazi_Olcum,Hisse FROM [GenelTahakkuk].[dbo].[AraziBildirim] WHERE SicilNo = ?";
                break;
            default:
                return Collections.emptyList();
        }

        List<BeyanBilgisiDTO> list = new ArrayList<>();
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, sicilNo);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    BeyanBilgisiDTO dto = new BeyanBilgisiDTO();
                    dto.setBeyanNo(rs.getString("Kod"));
                    dto.setSicilNo(sicilNo);
                    dto.setBeyanTuru(tableName);
                    dto.setBeyanTarih(rs.getString("BTarih"));
                    dto.setAda(rs.getString("Ada"));
                    dto.setPafta(rs.getString("Pafta_No"));
                    dto.setParsel(rs.getString("Parsel"));
                    dto.setRayicBedel(rs.getString("Beyan_Rayic"));

                    if ("ArsaBildirim".equals(tableName)) {
                        dto.setArsaAlani(rs.getString("Arsa_Yuzolcum"));
                        dto.setArsaHisseOran(rs.getString("Hisse"));
                    } else if ("BinaBildirim".equals(tableName)) {
                        dto.setBinaAlani(rs.getString("Arsa_Alani"));
                        dto.setBinaHisseOran(rs.getString("Arsa_Pay_Oran"));
                    } else { // AraziBildirim
                        dto.setArsaAlani(rs.getString("Arazi_Yuzolcum"));
                        dto.setArsaHisseOran(rs.getString("Hisse"));
                    }

                    list.add(dto);
                }
            }
        }

        logger.debug("{} kaydı bulundu.", list.size());
        return list;
    }
}
