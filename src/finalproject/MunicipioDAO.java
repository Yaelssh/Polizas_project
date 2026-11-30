package finalproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MunicipioDAO implements DAO<Municipio> {

    private static final String SELECT_BASE =
        "SELECT m.id_municipio, m.nombre_municipio, e.id_estado, e.nombre_estado "
      + "FROM municipio m "
      + "JOIN estado e ON e.id_estado = m.id_estado ";

    @Override
    public int create(Municipio municipio) throws SQLException {
        String sql = "INSERT INTO municipio (nombre_municipio, id_estado) VALUES (?, ?)";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setString(1, municipio.getNombreMunicipio());
            ps.setInt(2, municipio.getEstado().getIdEstado());
            return ps.executeUpdate();
        }
    }

    @Override
    public List<Municipio> read() throws SQLException {
        List<Municipio> lista = new ArrayList<>();
        String sql = SELECT_BASE + "ORDER BY e.nombre_estado, m.nombre_municipio";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        }
        return lista;
    }

    public List<Municipio> listarPorEstado(int idEstado) throws SQLException {
        List<Municipio> lista = new ArrayList<>();
        String sql = SELECT_BASE + "WHERE e.id_estado = ? ORDER BY m.nombre_municipio";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1, idEstado);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapear(rs));
                }
            }
        }
        return lista;
    }

    public Municipio buscarPorId(int id) throws SQLException {
        String sql = SELECT_BASE + "WHERE m.id_municipio = ?";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }
    }

    @Override
    public int update(Municipio municipio) throws SQLException {
        String sql = "UPDATE municipio SET nombre_municipio = ?, id_estado = ? WHERE id_municipio = ?";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setString(1, municipio.getNombreMunicipio());
            ps.setInt(2, municipio.getEstado().getIdEstado());
            ps.setInt(3, municipio.getIdMunicipio());
            return ps.executeUpdate();
        }
    }

    @Override
    public int delete(Municipio municipio) throws SQLException {
        String sql = "DELETE FROM municipio WHERE id_municipio = ?";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1, municipio.getIdMunicipio());
            return ps.executeUpdate();
        }
    }

    private Municipio mapear(ResultSet rs) throws SQLException {
        Estado estado = new Estado(rs.getInt("id_estado"), rs.getString("nombre_estado"));
        return new Municipio(rs.getInt("id_municipio"), rs.getString("nombre_municipio"), estado);
    }
}