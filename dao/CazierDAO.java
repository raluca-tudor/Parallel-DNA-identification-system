package dao;
import modele.Cazier;
import database.ConexiuneBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CazierDAO {

    public void insert(Cazier cazier) throws SQLException {
        String sql = "INSERT INTO Cazier (IdPersoana, IdCaz, pedeapsa, data_condamnare) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConexiuneBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, cazier.getIdPersoana());
            stmt.setInt(2, cazier.getIdCaz());
            stmt.setString(3, cazier.getPedeapsa());
            stmt.setDate(4, new java.sql.Date(cazier.getData_condamnare().getTime()));

            stmt.executeUpdate();
        }
    }

    public void insertBatch(List<Cazier> caziere) throws SQLException {
        String sql = "INSERT INTO Cazier (IdPersoana, IdCaz, pedeapsa, data_condamnare) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConexiuneBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            conn.setAutoCommit(false);

            for (Cazier c : caziere) {
                stmt.setInt(1, c.getIdPersoana());
                stmt.setInt(2, c.getIdCaz());
                stmt.setString(3, c.getPedeapsa());
                stmt.setDate(4, new java.sql.Date(c.getData_condamnare().getTime()));
                stmt.addBatch();
            }

            stmt.executeBatch();
            conn.commit();
        }
    }
}