package finalproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EstadoDAO implements DAO<Estado> {

    @Override
    public int create(Estado estado) throws SQLException {
        String sql = "INSERT INTO estado (nombre_estado) VALUES (?)";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setString(1, estado.getNombreEstado());
            return ps.executeUpdate();
        }
    }

    @Override
    public List<Estado> read() throws SQLException {
        List<Estado> lista = new ArrayList<>();
        String sql = "SELECT id_estado, nombre_estado FROM estado ORDER BY nombre_estado";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        }
        return lista;
    }

    public Estado buscarPorId(int id) throws SQLException {
        String sql = "SELECT id_estado, nombre_estado FROM estado WHERE id_estado = ?";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }
    }

    @Override
    public int update(Estado estado) throws SQLException {
        String sql = "UPDATE estado SET nombre_estado = ? WHERE id_estado = ?";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setString(1, estado.getNombreEstado());
            ps.setInt(2, estado.getIdEstado());
            return ps.executeUpdate();
        }
    }

    @Override
    public int delete(Estado estado) throws SQLException {
        String sql = "DELETE FROM estado WHERE id_estado = ?";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1, estado.getIdEstado());
            return ps.executeUpdate();
        }
    }

    private Estado mapear(ResultSet rs) throws SQLException {
        return new Estado(rs.getInt("id_estado"), rs.getString("nombre_estado"));
    }
}