
package dao;
import modele.CazPenal;
import database.ConexiuneBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CazPenalDAO {

    public int insert(CazPenal caz) throws SQLException {
        String sql = "INSERT INTO CazPenal (tip_infractiune, gravitate, locatie, data_fapta, status_caz) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConexiuneBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, caz.getTip_infractiune());
            stmt.setString(2, caz.getGravitate());
            stmt.setString(3, caz.getLocatie());
            stmt.setDate(4, new java.sql.Date(caz.getData_fapta().getTime()));
            stmt.setString(5, caz.getStatus_caz());

            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                int id = rs.getInt(1);
                caz.setId(id);
                return id;
            }
            return -1;
        }
    }

    public List<Integer> insertBatch(List<CazPenal> cazuri) throws SQLException {
        String sql = "INSERT INTO CazPenal (tip_infractiune, gravitate, locatie, data_fapta, status_caz) " +
                "VALUES (?, ?, ?, ?, ?)";
        List<Integer> iduri = new ArrayList<>();

        try (Connection conn = ConexiuneBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            conn.setAutoCommit(false);

            for (CazPenal c : cazuri) {
                stmt.setString(1, c.getTip_infractiune());
                stmt.setString(2, c.getGravitate());
                stmt.setString(3, c.getLocatie());
                stmt.setDate(4, new java.sql.Date(c.getData_fapta().getTime()));
                stmt.setString(5, c.getStatus_caz());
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