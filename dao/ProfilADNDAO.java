package dao;
import modele.ProfilADN;
import database.ConexiuneBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProfilADNDAO {

    public int insert(ProfilADN profil) throws SQLException {
        String sql = "INSERT INTO ProfilADN (IdPersoana, D3S1358_a1, D3S1358_a2, vWA_a1, vWA_a2, " +
                "FGA_a1, FGA_a2, D8S1179_a1, D8S1179_a2, sursa_proba, data_prelevarii) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexiuneBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, profil.getIdPersoana());
            stmt.setDouble(2, profil.getD3S1358_a1());
            stmt.setDouble(3, profil.getD3S1358_a2());
            stmt.setDouble(4, profil.getvWA_a1());
            stmt.setDouble(5, profil.getvWA_a2());
            stmt.setDouble(6, profil.getFGA_a1());
            stmt.setDouble(7, profil.getFGA_a2());
            stmt.setDouble(8, profil.getD8S1179_a1());
            stmt.setDouble(9, profil.getD8S1179_a2());
            stmt.setString(10, profil.getSursaProba());
            stmt.setDate(11, new java.sql.Date(profil.getDataPrelevarii().getTime()));

            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }
            return -1;
        }
    }

    public void insertBatch(List<ProfilADN> profile) throws SQLException {
        String sql = "INSERT INTO ProfilADN (IdPersoana, D3S1358_a1, D3S1358_a2, vWA_a1, vWA_a2, " +
                "FGA_a1, FGA_a2, D8S1179_a1, D8S1179_a2, sursa_proba, data_prelevarii) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexiuneBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            conn.setAutoCommit(false);

            for (ProfilADN p : profile) {
                stmt.setInt(1, p.getIdPersoana());
                stmt.setDouble(2, p.getD3S1358_a1());
                stmt.setDouble(3, p.getD3S1358_a2());
                stmt.setDouble(4, p.getvWA_a1());
                stmt.setDouble(5, p.getvWA_a2());
                stmt.setDouble(6, p.getFGA_a1());
                stmt.setDouble(7, p.getFGA_a2());
                stmt.setDouble(8, p.getD8S1179_a1());
                stmt.setDouble(9, p.getD8S1179_a2());
                stmt.setString(10, p.getSursaProba());
                stmt.setDate(11, new java.sql.Date(p.getDataPrelevarii().getTime()));
                stmt.addBatch();
            }

            stmt.executeBatch();
            conn.commit();
        }
    }
}