package finalproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DomicilioDAO implements DAO<Domicilio> {

    // Consulta base: domicilio con colonia, municipio y estado
    private static final String SELECT_BASE =
        "SELECT d.id_domicilio, d.calle, d.num_exterior, d.num_interior, "
      + "       c.id_colonia, c.nombre_colonia, c.codigo_postal, "
      + "       m.id_municipio, m.nombre_municipio, e.id_estado, e.nombre_estado "
      + "FROM domicilio d "
      + "JOIN colonia c ON c.id_colonia = d.id_colonia "
      + "JOIN municipio m ON m.id_municipio = c.id_municipio "
      + "JOIN estado e ON e.id_estado = m.id_estado ";


    @Override
    public int create(Domicilio domicilio) throws SQLException {
        try (Connection cnx = Conexion.getConexion()) {
            return create(cnx, domicilio);
        }
    }


    public int create(Connection cnx, Domicilio domicilio) throws SQLException {
        String sql = "INSERT INTO domicilio (calle, num_exterior, num_interior, id_colonia) "
                   + "VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = cnx.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, domicilio.getCalle());
            ps.setString(2, domicilio.getNumExterior());
            ps.setString(3, domicilio.getNumInterior());
            ps.setInt(4, domicilio.getColonia().getIdColonia());
            int filas = ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    domicilio.setIdDomicilio(rs.getInt(1));
                }
            }
            return filas;
        }
    }


    @Override
    public List<Domicilio> read() throws SQLException {
        List<Domicilio> lista = new ArrayList<>();
        String sql = SELECT_BASE + "ORDER BY d.id_domicilio";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        }
        return lista;
    }

    public Domicilio buscarPorId(int id) throws SQLException {
        String sql = SELECT_BASE + "WHERE d.id_domicilio = ?";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }
    }


    @Override
    public int update(Domicilio domicilio) throws SQLException {
        try (Connection cnx = Conexion.getConexion()) {
            return update(cnx, domicilio);
        }
    }

    public int update(Connection cnx, Domicilio domicilio) throws SQLException {
        String sql = "UPDATE domicilio SET calle = ?, num_exterior = ?, num_interior = ?, "
                   + "id_colonia = ? WHERE id_domicilio = ?";
        try (PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setString(1, domicilio.getCalle());
            ps.setString(2, domicilio.getNumExterior());
            ps.setString(3, domicilio.getNumInterior());
            ps.setInt(4, domicilio.getColonia().getIdColonia());
            ps.setInt(5, domicilio.getIdDomicilio());
            return ps.executeUpdate();
        }
    }


    @Override
    public int delete(Domicilio domicilio) throws SQLException {
        try (Connection cnx = Conexion.getConexion()) {
            return delete(cnx, domicilio);
        }
    }

    public int delete(Connection cnx, Domicilio domicilio) throws SQLException {
        String sql = "DELETE FROM domicilio WHERE id_domicilio = ?";
        try (PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1, domicilio.getIdDomicilio());
            return ps.executeUpdate();
        }
    }

    private Domicilio mapear(ResultSet rs) throws SQLException {
        Estado estado = new Estado(rs.getInt("id_estado"), rs.getString("nombre_estado"));
        Municipio municipio = new Municipio(rs.getInt("id_municipio"),
                rs.getString("nombre_municipio"), estado);
        Colonia colonia = new Colonia(rs.getInt("id_colonia"), rs.getString("nombre_colonia"),
                rs.getString("codigo_postal"), municipio);
        return new Domicilio(rs.getInt("id_domicilio"), rs.getString("calle"),
                rs.getString("num_exterior"), rs.getString("num_interior"), colonia);
    }
}