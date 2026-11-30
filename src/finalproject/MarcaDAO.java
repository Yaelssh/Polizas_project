package finalproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MarcaDAO implements DAO<Marca> {

    private static final String SELECT_BASE =
            "SELECT id_marca, nombre_marca FROM marca ";

    @Override
    public int create(Marca marca) throws SQLException {
        String sql = "INSERT INTO marca (nombre_marca) VALUES (?)";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setString(1, marca.getNombreMarca());
            return ps.executeUpdate();
        }
    }

    @Override
    public List<Marca> read() throws SQLException {
        List<Marca> lista = new ArrayList<>();
        String sql = SELECT_BASE + "ORDER BY nombre_marca";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Marca(
                        rs.getInt("id_marca"),
                        rs.getString("nombre_marca")
                ));
            }
        }
        return lista;
    }

    @Override
    public int update(Marca marca) throws SQLException {
        String sql = "UPDATE marca SET nombre_marca = ? WHERE id_marca = ?";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setString(1, marca.getNombreMarca());
            ps.setInt(2, marca.getIdMarca());
            return ps.executeUpdate();
        }
    }

    @Override
    public int delete(Marca marca) throws SQLException {
        String sql = "DELETE FROM marca WHERE id_marca = ?";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1, marca.getIdMarca());
            return ps.executeUpdate();
        }
    }
}