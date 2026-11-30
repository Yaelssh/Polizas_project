package finalproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO implements DAO<Cliente> {

    private static final String SELECT_BASE =
            "SELECT cl.id_cliente, cl.rfc, "
          + "       p.id_persona, p.primer_nombre, p.segundo_nombre, "
          + "       p.apellido_paterno, p.apellido_materno, p.telefono, p.correo, "
          + "       d.id_domicilio, d.calle, d.num_exterior, d.num_interior, "
          + "       co.id_colonia, co.nombre_colonia, co.codigo_postal, "
          + "       m.id_municipio, m.nombre_municipio, "
          + "       e.id_estado, e.nombre_estado "
          + "FROM cliente cl "
          + "JOIN persona p ON p.id_persona = cl.id_persona "
          + "JOIN domicilio d ON d.id_domicilio = cl.id_domicilio "
          + "JOIN colonia co ON co.id_colonia = d.id_colonia "
          + "JOIN municipio m ON m.id_municipio = co.id_municipio "
          + "JOIN estado e ON e.id_estado = m.id_estado ";

    @Override
    public int create(Cliente c) throws SQLException {
        String sqlPersona = "INSERT INTO persona (primer_nombre, segundo_nombre, apellido_paterno, apellido_materno, telefono, correo) VALUES (?, ?, ?, ?, ?, ?)";
        String sqlDomicilio = "INSERT INTO domicilio (calle, num_exterior, num_interior, id_colonia) VALUES (?, ?, ?, ?)";
        String sqlCliente = "INSERT INTO cliente (rfc, id_persona, id_domicilio) VALUES (?, ?, ?)";

        try (Connection cnx = Conexion.getConexion()) {
            cnx.setAutoCommit(false);
            try {
                int idPersona;
                try (PreparedStatement ps = cnx.prepareStatement(sqlPersona, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setString(1, c.getPrimerNombre());
                    ps.setString(2, c.getSegundoNombre());
                    ps.setString(3, c.getApellidoPaterno());
                    ps.setString(4, c.getApellidoMaterno());
                    ps.setString(5, c.getTelefono());
                    ps.setString(6, c.getCorreo());
                    ps.executeUpdate();
                    try (ResultSet rs = ps.getGeneratedKeys()) {
                        if (!rs.next()) throw new SQLException("No se generó id_persona.");
                        idPersona = rs.getInt(1);
                    }
                }

                int idDomicilio;
                Domicilio d = c.getDomicilio();
                try (PreparedStatement ps = cnx.prepareStatement(sqlDomicilio, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setString(1, d.getCalle());
                    ps.setString(2, d.getNumExterior());
                    ps.setString(3, d.getNumInterior());
                    ps.setInt(4, d.getColonia().getIdColonia());
                    ps.executeUpdate();
                    try (ResultSet rs = ps.getGeneratedKeys()) {
                        if (!rs.next()) throw new SQLException("No se generó id_domicilio.");
                        idDomicilio = rs.getInt(1);
                    }
                }

                int filas;
                try (PreparedStatement ps = cnx.prepareStatement(sqlCliente, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setString(1, c.getRfc());
                    ps.setInt(2, idPersona);
                    ps.setInt(3, idDomicilio);
                    filas = ps.executeUpdate();
                    try (ResultSet rs = ps.getGeneratedKeys()) {
                        if (rs.next()) c.setIdCliente(rs.getInt(1));
                    }
                }

                c.setIdPersona(idPersona);
                d.setIdDomicilio(idDomicilio);
                cnx.commit();
                return filas;
            } catch (SQLException ex) {
                cnx.rollback();
                throw ex;
            } finally {
                cnx.setAutoCommit(true);
            }
        }
    }

    @Override
    public List<Cliente> read() throws SQLException {
        List<Cliente> lista = new ArrayList<>();
        String sql = SELECT_BASE + "ORDER BY p.apellido_paterno, p.apellido_materno, p.primer_nombre";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Estado estado = new Estado();
                estado.setIdEstado(rs.getInt("id_estado"));
                estado.setNombreEstado(rs.getString("nombre_estado"));

                Municipio municipio = new Municipio();
                municipio.setIdMunicipio(rs.getInt("id_municipio"));
                municipio.setNombreMunicipio(rs.getString("nombre_municipio"));
                municipio.setEstado(estado);

                Colonia colonia = new Colonia();
                colonia.setIdColonia(rs.getInt("id_colonia"));
                colonia.setNombreColonia(rs.getString("nombre_colonia"));
                colonia.setCodigoPostal(rs.getString("codigo_postal"));
                colonia.setMunicipio(municipio);

                Domicilio domicilio = new Domicilio();
                domicilio.setIdDomicilio(rs.getInt("id_domicilio"));
                domicilio.setCalle(rs.getString("calle"));
                domicilio.setNumExterior(rs.getString("num_exterior"));
                domicilio.setNumInterior(rs.getString("num_interior"));
                domicilio.setColonia(colonia);

                Cliente cliente = new Cliente(
                        rs.getInt("id_cliente"),
                        rs.getInt("id_persona"),
                        rs.getString("primer_nombre"),
                        rs.getString("segundo_nombre"),
                        rs.getString("apellido_paterno"),
                        rs.getString("apellido_materno"),
                        rs.getString("telefono"),
                        rs.getString("correo"),
                        rs.getString("rfc"),
                        domicilio
                );
                lista.add(cliente);
            }
        }
        return lista;
    }

    @Override
    public int update(Cliente c) throws SQLException {
        String sqlPersona = "UPDATE persona SET primer_nombre = ?, segundo_nombre = ?, apellido_paterno = ?, apellido_materno = ?, telefono = ?, correo = ? WHERE id_persona = ?";
        String sqlDomicilio = "UPDATE domicilio SET calle = ?, num_exterior = ?, num_interior = ?, id_colonia = ? WHERE id_domicilio = ?";
        String sqlCliente = "UPDATE cliente SET rfc = ? WHERE id_cliente = ?";

        try (Connection cnx = Conexion.getConexion()) {
            cnx.setAutoCommit(false);
            try {
                try (PreparedStatement ps = cnx.prepareStatement(sqlPersona)) {
                    ps.setString(1, c.getPrimerNombre());
                    ps.setString(2, c.getSegundoNombre());
                    ps.setString(3, c.getApellidoPaterno());
                    ps.setString(4, c.getApellidoMaterno());
                    ps.setString(5, c.getTelefono());
                    ps.setString(6, c.getCorreo());
                    ps.setInt(7, c.getIdPersona());
                    ps.executeUpdate();
                }

                Domicilio d = c.getDomicilio();
                try (PreparedStatement ps = cnx.prepareStatement(sqlDomicilio)) {
                    ps.setString(1, d.getCalle());
                    ps.setString(2, d.getNumExterior());
                    ps.setString(3, d.getNumInterior());
                    ps.setInt(4, d.getColonia().getIdColonia());
                    ps.setInt(5, d.getIdDomicilio());
                    ps.executeUpdate();
                }

                int filas;
                try (PreparedStatement ps = cnx.prepareStatement(sqlCliente)) {
                    ps.setString(1, c.getRfc());
                    ps.setInt(2, c.getIdCliente());
                    filas = ps.executeUpdate();
                }

                cnx.commit();
                return filas;
            } catch (SQLException ex) {
                cnx.rollback();
                throw ex;
            } finally {
                cnx.setAutoCommit(true);
            }
        }
    }

    @Override
    public int delete(Cliente c) throws SQLException {
        String sqlCliente = "DELETE FROM cliente WHERE id_cliente = ?";
        String sqlDomicilio = "DELETE FROM domicilio WHERE id_domicilio = ?";
        String sqlPersona = "DELETE FROM persona WHERE id_persona = ?";

        try (Connection cnx = Conexion.getConexion()) {
            cnx.setAutoCommit(false);
            try {
                int filas;
                try (PreparedStatement ps = cnx.prepareStatement(sqlCliente)) {
                    ps.setInt(1, c.getIdCliente());
                    filas = ps.executeUpdate();
                }

                if (c.getDomicilio() != null && c.getDomicilio().getIdDomicilio() > 0) {
                    try (PreparedStatement ps = cnx.prepareStatement(sqlDomicilio)) {
                        ps.setInt(1, c.getDomicilio().getIdDomicilio());
                        ps.executeUpdate();
                    }
                }

                if (c.getIdPersona() > 0) {
                    try (PreparedStatement ps = cnx.prepareStatement(sqlPersona)) {
                        ps.setInt(1, c.getIdPersona());
                        ps.executeUpdate();
                    }
                }

                cnx.commit();
                return filas;
            } catch (SQLException ex) {
                cnx.rollback();
                throw ex;
            } finally {
                cnx.setAutoCommit(true);
            }
        }
    }
}