package dao;
import modele.Proba;
import database.ConexiuneBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProbaDAO {

    public int insert(Proba proba) throws SQLException {
        String sql = "INSERT INTO Proba (IdCaz, tip_proba, descriere, data_colectare) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConexiuneBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, proba.getIdCaz());
            stmt.setString(2, proba.getTip_proba());
            stmt.setString(3, proba.getDescriere());
            stmt.setDate(4, new java.sql.Date(proba.getData_colectare().getTime()));

            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }
            return -1;
        }
    }

    public List<Integer> insertBatch(List<Proba> probe) throws SQLException {
        String sql = "INSERT INTO Proba (IdCaz, tip_proba, descriere, data_colectare) VALUES (?, ?, ?, ?)";
        List<Integer> iduri = new ArrayList<>();

        try (Connection conn = ConexiuneBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            conn.setAutoCommit(false);

            for (Proba p : probe) {
                stmt.setInt(1, p.getIdCaz());
                stmt.setString(2, p.getTip_proba());
                stmt.setString(3, p.getDescriere());
                stmt.setDate(4, new java.sql.Date(p.getData_colectare().getTime()));
                stmt.addBatch();
            }

            stmt.executeBatch();
            conn.commit();

            ResultSet rs = stmt.getGeneratedKeys();
            while (rs.next()) {
                iduri.add(rs.getInt(1));
            }

            return iduri;
        }
    }
}