package finalproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AgenciaDAO implements DAO<Agencia> {

    private static final String SELECT_BASE =
            "SELECT id_agencia, nombre, rfc, correo, telefono, ubicacion FROM agencia ";

    @Override
    public int create(Agencia agencia) throws SQLException {
        String sql = "INSERT INTO agencia (nombre, rfc, correo, telefono, ubicacion) VALUES (?, ?, ?, ?, ?)";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setString(1, agencia.getNombre());
            ps.setString(2, agencia.getRfc());
            ps.setString(3, agencia.getCorreo());
            ps.setString(4, agencia.getTelefono());
            ps.setString(5, agencia.getUbicacion());
            return ps.executeUpdate();
        }
    }

    @Override
    public List<Agencia> read() throws SQLException {
        List<Agencia> lista = new ArrayList<>();
        String sql = SELECT_BASE + "ORDER BY nombre";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Agencia(
                        rs.getInt("id_agencia"),
                        rs.getString("nombre"),
                        rs.getString("rfc"),
                        rs.getString("correo"),
                        rs.getString("telefono"),
                        rs.getString("ubicacion")
                ));
            }
        }
        return lista;
    }

    @Override
    public int update(Agencia agencia) throws SQLException {
        String sql = "UPDATE agencia SET nombre = ?, rfc = ?, correo = ?, telefono = ?, ubicacion = ? WHERE id_agencia = ?";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setString(1, agencia.getNombre());
            ps.setString(2, agencia.getRfc());
            ps.setString(3, agencia.getCorreo());
            ps.setString(4, agencia.getTelefono());
            ps.setString(5, agencia.getUbicacion());
            ps.setInt(6, agencia.getIdAgencia());
            return ps.executeUpdate();
        }
    }

    @Override
    public int delete(Agencia agencia) throws SQLException {
        String sql = "DELETE FROM agencia WHERE id_agencia = ?";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1, agencia.getIdAgencia());
            return ps.executeUpdate();
        }
    }
}