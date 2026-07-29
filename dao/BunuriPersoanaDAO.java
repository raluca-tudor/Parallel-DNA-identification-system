package dao;
import modele.BunuriPersoana;
import database.ConexiuneBD;
import java.sql.*;
import java.util.List;

public class BunuriPersoanaDAO {

    public void insert(BunuriPersoana bun) throws SQLException {
        String sql = "INSERT INTO BunuriPersoana (IdPersoana, denumire_bun, valoare) VALUES (?, ?, ?)";

        try (Connection conn = ConexiuneBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, bun.getIdPersoana());
            stmt.setString(2, bun.getDenumire_bun());
            stmt.setDouble(3, bun.getValoare());

            stmt.executeUpdate();
        }
    }

    public void insertBatch(List<BunuriPersoana> bunuri) throws SQLException {
        String sql = "INSERT INTO BunuriPersoana (IdPersoana, denumire_bun, valoare) VALUES (?, ?, ?)";

        try (Connection conn = ConexiuneBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            conn.setAutoCommit(false);

            for (BunuriPersoana b : bunuri) {
                stmt.setInt(1, b.getIdPersoana());
                stmt.setString(2, b.getDenumire_bun());
                stmt.setDouble(3, b.getValoare());
                stmt.addBatch();
            }

            stmt.executeBatch();
            conn.commit();
        }
    }
}