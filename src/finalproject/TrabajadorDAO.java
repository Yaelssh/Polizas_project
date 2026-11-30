package finalproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class TrabajadorDAO implements DAO<Trabajador> {

    @Override
    public int create(Trabajador t) throws SQLException {
        try (Connection cnx = Conexion.getConexion()) {
            cnx.setAutoCommit(false);
            try {
                int idAgencia = obtenerOCrearAgencia(cnx, t.getAgencia().getNombre());
                t.getAgencia().setIdAgencia(idAgencia);

                String sqlPer = "INSERT INTO persona (primer_nombre, telefono, correo) VALUES (?, ?, ?)";
                try (PreparedStatement psPer = cnx.prepareStatement(sqlPer, Statement.RETURN_GENERATED_KEYS)) {
                    psPer.setString(1, t.getNombreCompleto());
                    psPer.setString(2, t.getTelefono());
                    psPer.setString(3, t.getCorreo());
                    psPer.executeUpdate();
                    try (ResultSet rs = psPer.getGeneratedKeys()) {
                        if (rs.next()) t.setIdPersona(rs.getInt(1));
                    }
                }

                String sqlTrab = "INSERT INTO trabajador (num_colaborador, tipo, id_persona, id_agencia) VALUES (?, ?, ?, ?)";
                int filas;
                try (PreparedStatement psTrab = cnx.prepareStatement(sqlTrab, Statement.RETURN_GENERATED_KEYS)) {
                    psTrab.setString(1, t.getNumColaborador());
                    psTrab.setString(2, t.getRol().name());
                    psTrab.setInt(3, t.getIdPersona());
                    psTrab.setInt(4, idAgencia);
                    filas = psTrab.executeUpdate();
                    try (ResultSet rs = psTrab.getGeneratedKeys()) {
                        if (rs.next()) t.setIdTrabajador(rs.getInt(1));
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
    public List<Trabajador> read() throws SQLException {
        List<Trabajador> lista = new ArrayList<>();
        String sql = "SELECT t.id_trabajador, t.num_colaborador, t.tipo, "
                   + "       p.id_persona, p.primer_nombre, p.telefono, p.correo, "
                   + "       a.id_agencia, a.nombre AS nombre_agencia, a.rfc, a.correo AS correo_ag, a.telefono AS tel_ag, a.ubicacion "
                   + "FROM trabajador t "
                   + "JOIN persona p ON p.id_persona = t.id_persona "
                   + "JOIN agencia a ON a.id_agencia = t.id_agencia "
                   + "ORDER BY p.primer_nombre";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Agencia ag = new Agencia(
                        rs.getInt("id_agencia"),
                        rs.getString("nombre_agencia"),
                        rs.getString("rfc"),
                        rs.getString("correo_ag"),
                        rs.getString("tel_ag"),
                        rs.getString("ubicacion")
                );
                Rol rol = Rol.desdeBD(rs.getString("tipo"));
                int idTrab = rs.getInt("id_trabajador");
                int idPer = rs.getInt("id_persona");
                String nom = rs.getString("primer_nombre");
                String tel = rs.getString("telefono");
                String cor = rs.getString("correo");
                String num = rs.getString("num_colaborador");

                if (rol == Rol.ADMIN) {
                    lista.add(new Admin(idTrab, idPer, nom, tel, cor, num, ag));
                } else if (rol == Rol.VENDEDOR) {
                    lista.add(new Vendedor(idTrab, idPer, nom, tel, cor, num, ag));
                } else {
                    lista.add(new Agente(idTrab, idPer, nom, tel, cor, num, ag));
                }
            }
        }
        return lista;
    }

    public List<Agente> readAgentes() throws SQLException {
        List<Agente> agentes = new ArrayList<>();
        for (Trabajador t : read()) {
            if (t instanceof Agente) {
                agentes.add((Agente) t);
            }
        }
        return agentes;
    }

    @Override
    public int update(Trabajador t) throws SQLException {
        try (Connection cnx = Conexion.getConexion()) {
            cnx.setAutoCommit(false);
            try {
                int idAgencia = obtenerOCrearAgencia(cnx, t.getAgencia().getNombre());
                try (PreparedStatement psPer = cnx.prepareStatement(
                        "UPDATE persona SET primer_nombre = ?, telefono = ?, correo = ? WHERE id_persona = ?")) {
                    psPer.setString(1, t.getNombreCompleto());
                    psPer.setString(2, t.getTelefono());
                    psPer.setString(3, t.getCorreo());
                    psPer.setInt(4, t.getIdPersona());
                    psPer.executeUpdate();
                }
                int filas;
                try (PreparedStatement psTrab = cnx.prepareStatement(
                        "UPDATE trabajador SET num_colaborador = ?, tipo = ?, id_agencia = ? WHERE id_trabajador = ?")) {
                    psTrab.setString(1, t.getNumColaborador());
                    psTrab.setString(2, t.getRol().name());
                    psTrab.setInt(3, idAgencia);
                    psTrab.setInt(4, t.getIdTrabajador());
                    filas = psTrab.executeUpdate();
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
    public int delete(Trabajador t) throws SQLException {
        try (Connection cnx = Conexion.getConexion()) {
            cnx.setAutoCommit(false);
            try {
                int filas;
                try (PreparedStatement psTrab = cnx.prepareStatement("DELETE FROM trabajador WHERE id_trabajador = ?")) {
                    psTrab.setInt(1, t.getIdTrabajador());
                    filas = psTrab.executeUpdate();
                }
                if (t.getIdPersona() > 0) {
                    try (PreparedStatement psPer = cnx.prepareStatement("DELETE FROM persona WHERE id_persona = ?")) {
                        psPer.setInt(1, t.getIdPersona());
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

    private int obtenerOCrearAgencia(Connection cnx, String nombre) throws SQLException {
        try (PreparedStatement ps = cnx.prepareStatement("SELECT id_agencia FROM agencia WHERE LOWER(nombre) = LOWER(?)")) {
            ps.setString(1, nombre.trim());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        try (PreparedStatement ps = cnx.prepareStatement("INSERT INTO agencia (nombre) VALUES (?)", Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, nombre.trim());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        throw new SQLException("No se pudo registrar la agencia.");
    }
}