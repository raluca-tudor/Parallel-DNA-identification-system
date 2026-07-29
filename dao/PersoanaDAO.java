package dao;
import modele.Persoana;
import database.ConexiuneBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PersoanaDAO {

    // Inserare o singură persoană
    public int insert(Persoana persoana) throws SQLException {
        String sql = "INSERT INTO Persoana (Nume, Prenume, CNP, Adresa, Sex, Ocupatie) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexiuneBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, persoana.getNume());
            stmt.setString(2, persoana.getPrenume());
            stmt.setString(3, persoana.getCnp());
            stmt.setString(4, persoana.getAdresa());
            stmt.setString(5, persoana.getSex());
            stmt.setString(6, persoana.getOcupatie());

            stmt.executeUpdate();

            // Obtinem ID-ul generat
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                int id = rs.getInt(1);
                persoana.setId(id);
                return id;
            }
            return -1;
        }
    }

    // Inserare mai multe persoane (batch)
    public List<Integer> insertBatch(List<Persoana> persoane) throws SQLException {
        String sql = "INSERT INTO Persoana (Nume, Prenume, CNP, Adresa, Sex, Ocupatie) VALUES (?, ?, ?, ?, ?, ?)";
        List<Integer> iduri = new ArrayList<>();

        try (Connection conn = ConexiuneBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            conn.setAutoCommit(false); // Pentru performanță

            for (Persoana p : persoane) {
                stmt.setString(1, p.getNume());
                stmt.setString(2, p.getPrenume());
                stmt.setString(3, p.getCnp());
                stmt.setString(4, p.getAdresa());
                stmt.setString(5, p.getSex());
                stmt.setString(6, p.getOcupatie());
                stmt.addBatch();
            }

            stmt.executeBatch();
            conn.commit();

            // Obtinem ID-urile generate
            ResultSet rs = stmt.getGeneratedKeys();
            while (rs.next()) {
                iduri.add(rs.getInt(1));
            }

            return iduri;
        }
    }
}