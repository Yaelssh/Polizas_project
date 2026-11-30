package finalproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO implements DAO<Cliente> {

    @Override
    public int create(Cliente c) throws SQLException {
        try (Connection cnx = Conexion.getConexion()) {
            cnx.setAutoCommit(false);
            try {
                String sqlPer = "INSERT INTO persona (primer_nombre, telefono, correo) VALUES (?, ?, ?)";
                try (PreparedStatement psPer = cnx.prepareStatement(sqlPer, Statement.RETURN_GENERATED_KEYS)) {
                    psPer.setString(1, c.getNombreCompleto());
                    psPer.setString(2, c.getTelefono());
                    psPer.setString(3, c.getCorreo());
                    psPer.executeUpdate();
                    try (ResultSet rs = psPer.getGeneratedKeys()) {
                        if (rs.next()) c.setIdPersona(rs.getInt(1));
                    }
                }

                String sqlCli = "INSERT INTO cliente (edad, rfc, id_persona) VALUES (?, ?, ?)";
                int filas;
                try (PreparedStatement psCli = cnx.prepareStatement(sqlCli, Statement.RETURN_GENERATED_KEYS)) {
                    psCli.setInt(1, c.getEdad());
                    psCli.setString(2, c.getRfc());
                    psCli.setInt(3, c.getIdPersona());
                    filas = psCli.executeUpdate();
                    try (ResultSet rs = psCli.getGeneratedKeys()) {
                        if (rs.next()) c.setIdCliente(rs.getInt(1));
                    }
                }
                cnx.commit();
                return filas;
            } catch (SQLException ex) {
                cnx.rollback();
                throw ex;
            }
        }
    }

    @Override
    public List<Cliente> read() throws SQLException {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT cl.id_cliente, cl.edad, cl.rfc, "
                   + "       p.id_persona, p.primer_nombre, p.telefono, p.correo "
                   + "FROM cliente cl "
                   + "JOIN persona p ON p.id_persona = cl.id_persona "
                   + "ORDER BY p.primer_nombre";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Cliente(
                        rs.getInt("id_cliente"),
                        rs.getInt("id_persona"),
                        rs.getString("primer_nombre"),
                        rs.getInt("edad"),
                        rs.getString("rfc"),
                        rs.getString("telefono"),
                        rs.getString("correo")
                ));
            }
        }
        return lista;
    }

    @Override
    public int update(Cliente c) throws SQLException {
        try (Connection cnx = Conexion.getConexion()) {
            cnx.setAutoCommit(false);
            try {
                try (PreparedStatement psPer = cnx.prepareStatement(
                        "UPDATE persona SET primer_nombre = ?, telefono = ?, correo = ? WHERE id_persona = ?")) {
                    psPer.setString(1, c.getNombreCompleto());
                    psPer.setString(2, c.getTelefono());
                    psPer.setString(3, c.getCorreo());
                    psPer.setInt(4, c.getIdPersona());
                    psPer.executeUpdate();
                }
                int filas;
                try (PreparedStatement psCli = cnx.prepareStatement(
                        "UPDATE cliente SET edad = ?, rfc = ? WHERE id_cliente = ?")) {
                    psCli.setInt(1, c.getEdad());
                    psCli.setString(2, c.getRfc());
                    psCli.setInt(3, c.getIdCliente());
                    filas = psCli.executeUpdate();
                }
                cnx.commit();
                return filas;
            } catch (SQLException ex) {
                cnx.rollback();
                throw ex;
            }
        }
    }

    @Override
    public int delete(Cliente c) throws SQLException {
        try (Connection cnx = Conexion.getConexion()) {
            cnx.setAutoCommit(false);
            try {
                int filas;
                try (PreparedStatement psCli = cnx.prepareStatement("DELETE FROM cliente WHERE id_cliente = ?")) {
                    psCli.setInt(1, c.getIdCliente());
                    filas = psCli.executeUpdate();
                }
                if (c.getIdPersona() > 0) {
                    try (PreparedStatement psPer = cnx.prepareStatement("DELETE FROM persona WHERE id_persona = ?")) {
                        psPer.setInt(1, c.getIdPersona());
                        psPer.executeUpdate();
                    }
                }
                cnx.commit();
                return filas;
            } catch (SQLException ex) {
                cnx.rollback();
                throw ex;
            }
        }
    }
}