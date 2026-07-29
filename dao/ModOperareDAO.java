package dao;
import modele.ModOperare;
import database.ConexiuneBD;
import java.sql.*;
import java.util.List;

public class ModOperareDAO {

    public void insert(ModOperare mod) throws SQLException {
        String sql = "INSERT INTO ModOperare (IdCaz, metoda_intrare, instrumente_folosite, semnatura_specifica) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection conn = ConexiuneBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, mod.getIdCaz());
            stmt.setString(2, mod.getMetoda_intrare());
            stmt.setString(3, mod.getInstrumente_folosite());
            stmt.setString(4, mod.getSemnatura_specifica());

            stmt.executeUpdate();
        }
    }

    public void insertBatch(List<ModOperare> moduri) throws SQLException {
        String sql = "INSERT INTO ModOperare (IdCaz, metoda_intrare, instrumente_folosite, semnatura_specifica) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection conn = ConexiuneBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            conn.setAutoCommit(false);

            for (ModOperare m : moduri) {
                stmt.setInt(1, m.getIdCaz());
                stmt.setString(2, m.getMetoda_intrare());
                stmt.setString(3, m.getInstrumente_folosite());
                stmt.setString(4, m.getSemnatura_specifica());
                stmt.addBatch();
            }

            stmt.executeBatch();
            conn.commit();
        }
    }
}