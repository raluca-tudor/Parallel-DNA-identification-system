package dao;
import modele.CorelareProba;
import database.ConexiuneBD;
import java.sql.*;
import java.util.List;

public class CorelareProbaDAO {

    public void insert(CorelareProba corelare) throws SQLException {
        String sql = "INSERT INTO CorelareProba (IdProba, IdADN, Scor_Potrivire, Metoda_Potrivire, status_corelare) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConexiuneBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, corelare.getIdProba());
            stmt.setInt(2, corelare.getIdADN());
            stmt.setInt(3, corelare.getScor_potrivire());
            stmt.setString(4, corelare.getMetoda_potrivire());
            stmt.setString(5, corelare.getStatus_corelare());

            stmt.executeUpdate();
        }
    }

    public void insertBatch(List<CorelareProba> corelari) throws SQLException {
        String sql = "INSERT INTO CorelareProba (IdProba, IdADN, Scor_Potrivire, Metoda_Potrivire, status_corelare) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConexiuneBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            conn.setAutoCommit(false);

            for (CorelareProba c : corelari) {
                stmt.setInt(1, c.getIdProba());
                stmt.setInt(2, c.getIdADN());
                stmt.setInt(3, c.getScor_potrivire());
                stmt.setString(4, c.getMetoda_potrivire());
                stmt.setString(5, c.getStatus_corelare());
                stmt.addBatch();
            }

            stmt.executeBatch();
            conn.commit();
        }
    }
}