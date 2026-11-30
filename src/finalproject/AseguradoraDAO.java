package finalproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AseguradoraDAO implements DAO<Aseguradora> {

    private static final String SELECT_BASE =
            "SELECT id_aseguradora, nombre, rfc, correo, telefono FROM aseguradora ";

    @Override
    public int create(Aseguradora aseguradora) throws SQLException {
        String sql = "INSERT INTO aseguradora (nombre, rfc, correo, telefono) VALUES (?, ?, ?, ?)";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setString(1, aseguradora.getNombre());
            ps.setString(2, aseguradora.getRfc());
            ps.setString(3, aseguradora.getCorreo());
            ps.setString(4, aseguradora.getTelefono());
            return ps.executeUpdate();
        }
    }

    @Override
    public List<Aseguradora> read() throws SQLException {
        List<Aseguradora> lista = new ArrayList<>();
        String sql = SELECT_BASE + "ORDER BY nombre";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Aseguradora(
                        rs.getInt("id_aseguradora"),
                        rs.getString("nombre"),
                        rs.getString("rfc"),
                        rs.getString("correo"),
                        rs.getString("telefono")
                ));
            }
        }
        return lista;
    }

    @Override
    public int update(Aseguradora aseguradora) throws SQLException {
        String sql = "UPDATE aseguradora SET nombre = ?, rfc = ?, correo = ?, telefono = ? WHERE id_aseguradora = ?";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setString(1, aseguradora.getNombre());
            ps.setString(2, aseguradora.getRfc());
            ps.setString(3, aseguradora.getCorreo());
            ps.setString(4, aseguradora.getTelefono());
            ps.setInt(5, aseguradora.getIdAseguradora());
            return ps.executeUpdate();
        }
    }

    @Override
    public int delete(Aseguradora aseguradora) throws SQLException {
        String sql = "DELETE FROM aseguradora WHERE id_aseguradora = ?";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1, aseguradora.getIdAseguradora());
            return ps.executeUpdate();
        }
    }
}