package finalproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DomicilioDAO implements DAO<Domicilio> {

    @Override
    public int create(Domicilio d) throws SQLException {
        try (Connection cnx = Conexion.getConexion()) {
            Colonia col = d.getColonia();
            Municipio mun = col.getMunicipio();
            Estado est = mun.getEstado();

            int idEstado = obtenerOCrearEstado(cnx, est.getNombreEstado());
            est.setIdEstado(idEstado);

            int idMunicipio = obtenerOCrearMunicipio(cnx, mun.getNombreMunicipio(), idEstado);
            mun.setIdMunicipio(idMunicipio);

            int idColonia = obtenerOCrearColonia(cnx, col.getNombreColonia(), col.getCodigoPostal(), idMunicipio);
            col.setIdColonia(idColonia);

            String sql = "INSERT INTO domicilio (calle, num_exterior, num_interior, id_colonia) VALUES (?, ?, ?, ?)";
            try (PreparedStatement ps = cnx.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, d.getCalle());
                ps.setString(2, d.getNumExterior());
                ps.setString(3, d.getNumInterior() != null ? d.getNumInterior() : "");
                ps.setInt(4, idColonia);
                int filas = ps.executeUpdate();
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) d.setIdDomicilio(rs.getInt(1));
                }
                return filas;
            }
        }
    }

    @Override
    public List<Domicilio> read() throws SQLException {
        List<Domicilio> lista = new ArrayList<>();
        String sql = "SELECT d.id_domicilio, d.calle, d.num_exterior, d.num_interior, "
                   + "       c.id_colonia, c.nombre_colonia, c.codigo_postal, "
                   + "       m.id_municipio, m.nombre_municipio, "
                   + "       e.id_estado, e.nombre_estado "
                   + "FROM domicilio d "
                   + "JOIN colonia c ON c.id_colonia = d.id_colonia "
                   + "JOIN municipio m ON m.id_municipio = c.id_municipio "
                   + "JOIN estado e ON e.id_estado = m.id_estado "
                   + "ORDER BY d.id_domicilio DESC";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Estado est = new Estado(rs.getInt("id_estado"), rs.getString("nombre_estado"));
                Municipio mun = new Municipio(rs.getInt("id_municipio"), rs.getString("nombre_municipio"), est);
                Colonia col = new Colonia(rs.getInt("id_colonia"), rs.getString("nombre_colonia"), rs.getString("codigo_postal"), mun);
                lista.add(new Domicilio(
                        rs.getInt("id_domicilio"),
                        rs.getString("calle"),
                        rs.getString("num_exterior"),
                        rs.getString("num_interior"),
                        col
                ));
            }
        }
        return lista;
    }

    @Override
    public int update(Domicilio d) throws SQLException {
        try (Connection cnx = Conexion.getConexion()) {
            Colonia col = d.getColonia();
            Municipio mun = col.getMunicipio();
            Estado est = mun.getEstado();

            int idEstado = obtenerOCrearEstado(cnx, est.getNombreEstado());
            int idMunicipio = obtenerOCrearMunicipio(cnx, mun.getNombreMunicipio(), idEstado);
            int idColonia = obtenerOCrearColonia(cnx, col.getNombreColonia(), col.getCodigoPostal(), idMunicipio);

            String sql = "UPDATE domicilio SET calle = ?, num_exterior = ?, num_interior = ?, id_colonia = ? WHERE id_domicilio = ?";
            try (PreparedStatement ps = cnx.prepareStatement(sql)) {
                ps.setString(1, d.getCalle());
                ps.setString(2, d.getNumExterior());
                ps.setString(3, d.getNumInterior() != null ? d.getNumInterior() : "");
                ps.setInt(4, idColonia);
                ps.setInt(5, d.getIdDomicilio());
                return ps.executeUpdate();
            }
        }
    }

    @Override
    public int delete(Domicilio d) throws SQLException {
        String sql = "DELETE FROM domicilio WHERE id_domicilio = ?";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1, d.getIdDomicilio());
            return ps.executeUpdate();
        }
    }

    private int obtenerOCrearEstado(Connection cnx, String nombre) throws SQLException {
        try (PreparedStatement ps = cnx.prepareStatement("SELECT id_estado FROM estado WHERE LOWER(nombre_estado) = LOWER(?)")) {
            ps.setString(1, nombre.trim());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        try (PreparedStatement ps = cnx.prepareStatement("INSERT INTO estado (nombre_estado) VALUES (?)", Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, nombre.trim());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        throw new SQLException("Error al registrar estado.");
    }

    private int obtenerOCrearMunicipio(Connection cnx, String nombre, int idEstado) throws SQLException {
        try (PreparedStatement ps = cnx.prepareStatement(
                "SELECT id_municipio FROM municipio WHERE LOWER(nombre_municipio) = LOWER(?) AND id_estado = ?")) {
            ps.setString(1, nombre.trim());
            ps.setInt(2, idEstado);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        try (PreparedStatement ps = cnx.prepareStatement(
                "INSERT INTO municipio (nombre_municipio, id_estado) VALUES (?, ?)", Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, nombre.trim());
            ps.setInt(2, idEstado);
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        throw new SQLException("Error al registrar municipio.");
    }

    private int obtenerOCrearColonia(Connection cnx, String nombre, String cp, int idMunicipio) throws SQLException {
        try (PreparedStatement ps = cnx.prepareStatement(
                "SELECT id_colonia FROM colonia WHERE LOWER(nombre_colonia) = LOWER(?) AND id_municipio = ?")) {
            ps.setString(1, nombre.trim());
            ps.setInt(2, idMunicipio);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        try (PreparedStatement ps = cnx.prepareStatement(
                "INSERT INTO colonia (nombre_colonia, codigo_postal, id_municipio) VALUES (?, ?, ?)", Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, nombre.trim());
            ps.setString(2, cp != null ? cp.trim() : "");
            ps.setInt(3, idMunicipio);
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        throw new SQLException("Error al registrar colonia.");
    }
}