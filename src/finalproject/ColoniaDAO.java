package finalproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ColoniaDAO implements DAO<Colonia> {

    private static final String SELECT_BASE =
        "SELECT c.id_colonia, c.nombre_colonia, c.codigo_postal, "
      + "       m.id_municipio, m.nombre_municipio, e.id_estado, e.nombre_estado "
      + "FROM colonia c "
      + "JOIN municipio m ON m.id_municipio = c.id_municipio "
      + "JOIN estado e ON e.id_estado = m.id_estado ";

    @Override
    public int create(Colonia colonia) throws SQLException {
        String sql = "INSERT INTO colonia (nombre_colonia, codigo_postal, id_municipio) VALUES (?, ?, ?)";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setString(1, colonia.getNombreColonia());
            ps.setString(2, colonia.getCodigoPostal());
            ps.setInt(3, colonia.getMunicipio().getIdMunicipio());
            return ps.executeUpdate();
        }
    }

    @Override
    public List<Colonia> read() throws SQLException {
        List<Colonia> lista = new ArrayList<>();
        String sql = SELECT_BASE + "ORDER BY e.nombre_estado, m.nombre_municipio, c.nombre_colonia";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        }
        return lista;
    }

    public List<Colonia> listarPorMunicipio(int idMunicipio) throws SQLException {
        List<Colonia> lista = new ArrayList<>();
        String sql = SELECT_BASE + "WHERE m.id_municipio = ? ORDER BY c.nombre_colonia";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1, idMunicipio);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapear(rs));
                }
            }
        }
        return lista;
    }

    public Colonia buscarPorId(int id) throws SQLException {
        String sql = SELECT_BASE + "WHERE c.id_colonia = ?";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }
    }

    @Override
    public int update(Colonia colonia) throws SQLException {
        String sql = "UPDATE colonia SET nombre_colonia = ?, codigo_postal = ?, id_municipio = ? "
                   + "WHERE id_colonia = ?";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setString(1, colonia.getNombreColonia());
            ps.setString(2, colonia.getCodigoPostal());
            ps.setInt(3, colonia.getMunicipio().getIdMunicipio());
            ps.setInt(4, colonia.getIdColonia());
            return ps.executeUpdate();
        }
    }

    @Override
    public int delete(Colonia colonia) throws SQLException {
        String sql = "DELETE FROM colonia WHERE id_colonia = ?";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1, colonia.getIdColonia());
            return ps.executeUpdate();
        }
    }

    private Colonia mapear(ResultSet rs) throws SQLException {
        Estado estado = new Estado(rs.getInt("id_estado"), rs.getString("nombre_estado"));
        Municipio municipio = new Municipio(rs.getInt("id_municipio"),
                rs.getString("nombre_municipio"), estado);
        return new Colonia(rs.getInt("id_colonia"), rs.getString("nombre_colonia"),
                rs.getString("codigo_postal"), municipio);
    }
}