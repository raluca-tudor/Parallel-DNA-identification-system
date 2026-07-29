package dao;
import modele.Utilizator;
import database.ConexiuneBD;
import java.sql.*;
import java.util.List;

public class UtilizatorDAO {

    public int insert(Utilizator utilizator) throws SQLException {
        String sql = "INSERT INTO Utilizator (Nume, ParolaHash, Rol) VALUES (?, ?, ?)";

        try (Connection conn = ConexiuneBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, utilizator.getNume());
            stmt.setString(2, utilizator.getParolaHash());
            stmt.setString(3, utilizator.getRol());

            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }
            return -1;
        }
    }

    public void insertBatch(List<Utilizator> utilizatori) throws SQLException {
        String sql = "INSERT INTO Utilizator (Nume, ParolaHash, Rol) VALUES (?, ?, ?)";

        try (Connection conn = ConexiuneBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            conn.setAutoCommit(false);

            for (Utilizator u : utilizatori) {
                stmt.setString(1, u.getNume());
                stmt.setString(2, u.getParolaHash());
                stmt.setString(3, u.getRol());
                stmt.addBatch();
            }

            stmt.executeBatch();
            conn.commit();
        }
    }
}