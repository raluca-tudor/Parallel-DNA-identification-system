package dao;

import modele.Amprenta;
import database.ConexiuneBD;
import java.sql.*;
import java.util.List;

public class AmprentaDAO {

    public void insert(Amprenta amprenta) throws SQLException {
        String sql = "INSERT INTO Amprenta (IdPersoana, Tip_Deget, Template_Hash, Scor_Calitate, DataPrelevare) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConexiuneBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, amprenta.getIdPersoana());
            stmt.setString(2, amprenta.getTip_deget());
            stmt.setString(3, amprenta.getTemplate_hash());
            stmt.setInt(4, amprenta.getScor_calitate());
            stmt.setDate(5, new java.sql.Date(amprenta.getData_prelevare().getTime()));

            stmt.executeUpdate();
        }
    }

    public void insertBatch(List<Amprenta> amprente) throws SQLException {
        String sql = "INSERT INTO Amprenta (IdPersoana, Tip_Deget, Template_Hash, Scor_Calitate, DataPrelevare) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConexiuneBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            conn.setAutoCommit(false);

            for (Amprenta a : amprente) {
                stmt.setInt(1, a.getIdPersoana());
                stmt.setString(2, a.getTip_deget());
                stmt.setString(3, a.getTemplate_hash());
                stmt.setInt(4, a.getScor_calitate());
                stmt.setDate(5, new java.sql.Date(a.getData_prelevare().getTime()));
                stmt.addBatch();
            }

            stmt.executeBatch();
            conn.commit();
        }
    }
}