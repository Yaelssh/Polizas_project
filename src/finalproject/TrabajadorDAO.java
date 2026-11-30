package finalproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class TrabajadorDAO implements DAO<Trabajador> {

    private static final String SELECT_BASE =
            "SELECT t.id_trabajador, t.num_colaborador, t.tipo, "
          + "       p.id_persona, p.primer_nombre, p.segundo_nombre, "
          + "       p.apellido_paterno, p.apellido_materno, p.telefono, p.correo, "
          + "       a.id_agencia, a.nombre AS nombre_agencia, a.rfc AS rfc_agencia, "
          + "       a.correo AS correo_agencia, a.telefono AS telefono_agencia, a.ubicacion "
          + "FROM trabajador t "
          + "JOIN persona p ON p.id_persona = t.id_persona "
          + "JOIN agencia a ON a.id_agencia = t.id_agencia ";

    @Override
    public int create(Trabajador t) throws SQLException {
        String sqlPersona = "INSERT INTO persona (primer_nombre, segundo_nombre, apellido_paterno, apellido_materno, telefono, correo) VALUES (?, ?, ?, ?, ?, ?)";
        String sqlTrabajador = "INSERT INTO trabajador (num_colaborador, tipo, id_persona, id_agencia) VALUES (?, ?, ?, ?)";

        try (Connection cnx = Conexion.getConexion()) {
            cnx.setAutoCommit(false);
            try {
                int idPersona;
                try (PreparedStatement ps = cnx.prepareStatement(sqlPersona, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setString(1, t.getPrimerNombre());
                    ps.setString(2, t.getSegundoNombre());
                    ps.setString(3, t.getApellidoPaterno());
                    ps.setString(4, t.getApellidoMaterno());
                    ps.setString(5, t.getTelefono());
                    ps.setString(6, t.getCorreo());
                    ps.executeUpdate();
                    try (ResultSet rs = ps.getGeneratedKeys()) {
                        if (!rs.next()) throw new SQLException("No se generó id_persona.");
                        idPersona = rs.getInt(1);
                    }
                }

                int filas;
                try (PreparedStatement ps = cnx.prepareStatement(sqlTrabajador, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setString(1, t.getNumColaborador());
                    ps.setString(2, t.getRol().name());
                    ps.setInt(3, idPersona);
                    ps.setInt(4, t.getAgencia().getIdAgencia());
                    filas = ps.executeUpdate();
                    try (ResultSet rs = ps.getGeneratedKeys()) {
                        if (rs.next()) t.setIdTrabajador(rs.getInt(1));
                    }
                }

                t.setIdPersona(idPersona);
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
    public List<Trabajador> read() throws SQLException {
        List<Trabajador> lista = new ArrayList<>();
        String sql = SELECT_BASE + "ORDER BY p.apellido_paterno, p.apellido_materno, p.primer_nombre";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapearTrabajador(rs));
            }
        }
        return lista;
    }

    public List<Agente> readAgentes() throws SQLException {
        List<Agente> agentes = new ArrayList<>();
        String sql = SELECT_BASE + "WHERE t.tipo = 'AGENTE' ORDER BY p.apellido_paterno, p.primer_nombre";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Trabajador t = mapearTrabajador(rs);
                if (t instanceof Agente) {
                    agentes.add((Agente) t);
                }
            }
        }
        return agentes;
    }

    @Override
    public int update(Trabajador t) throws SQLException {
        String sqlPersona = "UPDATE persona SET primer_nombre = ?, segundo_nombre = ?, apellido_paterno = ?, apellido_materno = ?, telefono = ?, correo = ? WHERE id_persona = ?";
        String sqlTrabajador = "UPDATE trabajador SET num_colaborador = ?, tipo = ?, id_agencia = ? WHERE id_trabajador = ?";

        try (Connection cnx = Conexion.getConexion()) {
            cnx.setAutoCommit(false);
            try {
                try (PreparedStatement ps = cnx.prepareStatement(sqlPersona)) {
                    ps.setString(1, t.getPrimerNombre());
                    ps.setString(2, t.getSegundoNombre());
                    ps.setString(3, t.getApellidoPaterno());
                    ps.setString(4, t.getApellidoMaterno());
                    ps.setString(5, t.getTelefono());
                    ps.setString(6, t.getCorreo());
                    ps.setInt(7, t.getIdPersona());
                    ps.executeUpdate();
                }

                int filas;
                try (PreparedStatement ps = cnx.prepareStatement(sqlTrabajador)) {
                    ps.setString(1, t.getNumColaborador());
                    ps.setString(2, t.getRol().name());
                    ps.setInt(3, t.getAgencia().getIdAgencia());
                    ps.setInt(4, t.getIdTrabajador());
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
    public int delete(Trabajador t) throws SQLException {
        String sqlTrabajador = "DELETE FROM trabajador WHERE id_trabajador = ?";
        String sqlPersona = "DELETE FROM persona WHERE id_persona = ?";

        try (Connection cnx = Conexion.getConexion()) {
            cnx.setAutoCommit(false);
            try {
                int filas;
                try (PreparedStatement ps = cnx.prepareStatement(sqlTrabajador)) {
                    ps.setInt(1, t.getIdTrabajador());
                    filas = ps.executeUpdate();
                }

                if (t.getIdPersona() > 0) {
                    try (PreparedStatement ps = cnx.prepareStatement(sqlPersona)) {
                        ps.setInt(1, t.getIdPersona());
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

    private Trabajador mapearTrabajador(ResultSet rs) throws SQLException {
        Agencia agencia = new Agencia(
                rs.getInt("id_agencia"),
                rs.getString("nombre_agencia"),
                rs.getString("rfc_agencia"),
                rs.getString("correo_agencia"),
                rs.getString("telefono_agencia"),
                rs.getString("ubicacion")
        );

        int idTrabajador = rs.getInt("id_trabajador");
        int idPersona = rs.getInt("id_persona");
        String primerNombre = rs.getString("primer_nombre");
        String segundoNombre = rs.getString("segundo_nombre");
        String apellidoPaterno = rs.getString("apellido_paterno");
        String apellidoMaterno = rs.getString("apellido_materno");
        String telefono = rs.getString("telefono");
        String correo = rs.getString("correo");
        String numColaborador = rs.getString("num_colaborador");

        Rol rol = Rol.desdeBD(rs.getString("tipo"));
        if (rol == null) {
            throw new SQLException("Tipo de trabajador no válido en BD: " + rs.getString("tipo"));
        }

        switch (rol) {
            case ADMIN:
                return new Admin(idTrabajador, idPersona, primerNombre, segundoNombre,
                        apellidoPaterno, apellidoMaterno, telefono, correo, numColaborador, agencia);
            case AGENTE:
                return new Agente(idTrabajador, idPersona, primerNombre, segundoNombre,
                        apellidoPaterno, apellidoMaterno, telefono, correo, numColaborador, agencia);
            case VENDEDOR:
                return new Vendedor(idTrabajador, idPersona, primerNombre, segundoNombre,
                        apellidoPaterno, apellidoMaterno, telefono, correo, numColaborador, agencia);
            default:
                throw new SQLException("El rol " + rol + " no corresponde a un trabajador.");
        }
    }
}