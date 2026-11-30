package finalproject;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PolizaDAO implements DAO<Poliza> {

    private static final String SELECT_BASE =
            "SELECT po.id_poliza, po.num_poliza, po.precio, po.fecha_inicio, po.fecha_fin, po.estado AS estado_poliza, "
          + "       v.id_vehiculo, v.placas, v.numero_serie, v.anio, "
          + "       cl.id_cliente, cl.rfc AS rfc_cliente, "
          + "       pc.id_persona AS id_persona_cliente, pc.primer_nombre AS nom1_cliente, pc.segundo_nombre AS nom2_cliente, "
          + "       pc.apellido_paterno AS ap1_cliente, pc.apellido_materno AS ap2_cliente, pc.telefono AS tel_cliente, pc.correo AS correo_cliente, "
          + "       tv.id_tipo, tv.tipo AS tipo_vehiculo, "
          + "       mo.id_modelo, mo.nombre_modelo, "
          + "       ma.id_marca, ma.nombre_marca, "
          + "       ag.id_agencia, ag.nombre AS nombre_agencia, ag.rfc AS rfc_agencia, "
          + "       ag.correo AS correo_agencia, ag.telefono AS tel_agencia, ag.ubicacion, "
          + "       ase.id_aseguradora, ase.nombre AS nombre_aseguradora, ase.rfc AS rfc_aseguradora, "
          + "       ase.correo AS correo_aseguradora, ase.telefono AS tel_aseguradora, "
          + "       cob.id_cobertura, cob.tipo AS tipo_cobertura, cob.monto, cob.vigencia, "
          + "       t.id_trabajador, t.num_colaborador, "
          + "       pt.id_persona AS id_persona_agente, pt.primer_nombre AS nom1_agente, pt.segundo_nombre AS nom2_agente, "
          + "       pt.apellido_paterno AS ap1_agente, pt.apellido_materno AS ap2_agente, pt.telefono AS tel_agente, pt.correo AS correo_agente "
          + "FROM poliza po "
          + "JOIN vehiculo v ON v.id_vehiculo = po.id_vehiculo "
          + "JOIN cliente cl ON cl.id_cliente = v.id_cliente "
          + "JOIN persona pc ON pc.id_persona = cl.id_persona "
          + "JOIN tipo_vehiculo tv ON tv.id_tipo = v.id_tipo "
          + "JOIN modelo mo ON mo.id_modelo = v.id_modelo "
          + "JOIN marca ma ON ma.id_marca = mo.id_marca "
          + "JOIN agencia ag ON ag.id_agencia = po.id_agencia "
          + "JOIN aseguradora ase ON ase.id_aseguradora = po.id_aseguradora "
          + "JOIN cobertura cob ON cob.id_cobertura = po.id_cobertura "
          + "JOIN trabajador t ON t.id_trabajador = po.id_trabajador "
          + "JOIN persona pt ON pt.id_persona = t.id_persona ";

    @Override
    public int create(Poliza p) throws SQLException {
        String sql = "INSERT INTO poliza (num_poliza, precio, fecha_inicio, fecha_fin, estado, "
                   + "id_vehiculo, id_agencia, id_aseguradora, id_cobertura, id_trabajador) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, p.getNumPoliza());
            ps.setDouble(2, p.getPrecio());
            ps.setDate(3, Date.valueOf(p.getFechaInicio()));
            ps.setDate(4, Date.valueOf(p.getFechaFin()));
            ps.setString(5, p.getEstado().name());
            ps.setInt(6, p.getVehiculo().getIdVehiculo());
            ps.setInt(7, p.getAgencia().getIdAgencia());
            ps.setInt(8, p.getAseguradora().getIdAseguradora());
            ps.setInt(9, p.getCobertura().getIdCobertura());
            ps.setInt(10, p.getAgente().getIdTrabajador());

            int filas = ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    p.setIdPoliza(rs.getInt(1));
                }
            }
            return filas;
        }
    }

    @Override
    public List<Poliza> read() throws SQLException {
        List<Poliza> lista = new ArrayList<>();
        String sql = SELECT_BASE + "ORDER BY po.id_poliza DESC";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapearPoliza(rs));
            }
        }
        return lista;
    }

    public List<Poliza> readByCliente(int idCliente) throws SQLException {
        List<Poliza> lista = new ArrayList<>();
        String sql = SELECT_BASE + "WHERE cl.id_cliente = ? ORDER BY po.fecha_fin DESC";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1, idCliente);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearPoliza(rs));
                }
            }
        }
        return lista;
    }

    @Override
    public int update(Poliza p) throws SQLException {
        String sql = "UPDATE poliza SET num_poliza = ?, precio = ?, fecha_inicio = ?, fecha_fin = ?, "
                   + "estado = ?, id_vehiculo = ?, id_agencia = ?, id_aseguradora = ?, "
                   + "id_cobertura = ?, id_trabajador = ? WHERE id_poliza = ?";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setString(1, p.getNumPoliza());
            ps.setDouble(2, p.getPrecio());
            ps.setDate(3, Date.valueOf(p.getFechaInicio()));
            ps.setDate(4, Date.valueOf(p.getFechaFin()));
            ps.setString(5, p.getEstado().name());
            ps.setInt(6, p.getVehiculo().getIdVehiculo());
            ps.setInt(7, p.getAgencia().getIdAgencia());
            ps.setInt(8, p.getAseguradora().getIdAseguradora());
            ps.setInt(9, p.getCobertura().getIdCobertura());
            ps.setInt(10, p.getAgente().getIdTrabajador());
            ps.setInt(11, p.getIdPoliza());
            return ps.executeUpdate();
        }
    }

    @Override
    public int delete(Poliza p) throws SQLException {
        String sql = "DELETE FROM poliza WHERE id_poliza = ?";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1, p.getIdPoliza());
            return ps.executeUpdate();
        }
    }

    private Poliza mapearPoliza(ResultSet rs) throws SQLException {
        Cliente cliente = new Cliente(
                rs.getInt("id_cliente"),
                rs.getInt("id_persona_cliente"),
                rs.getString("nom1_cliente"),
                rs.getString("nom2_cliente"),
                rs.getString("ap1_cliente"),
                rs.getString("ap2_cliente"),
                rs.getString("tel_cliente"),
                rs.getString("correo_cliente"),
                rs.getString("rfc_cliente"),
                null
        );

        Marca marca = new Marca(
                rs.getInt("id_marca"),
                rs.getString("nombre_marca")
        );

        Modelo modelo = new Modelo(
                rs.getInt("id_modelo"),
                rs.getString("nombre_modelo"),
                marca
        );

        TipoVehiculo tipoVehiculo = new TipoVehiculo(
                rs.getInt("id_tipo"),
                rs.getString("tipo_vehiculo")
        );

        Vehiculo vehiculo = new Vehiculo(
                rs.getInt("id_vehiculo"),
                rs.getString("placas"),
                rs.getString("numero_serie"),
                rs.getInt("anio"),
                cliente,
                modelo,
                tipoVehiculo
        );

        Agencia agencia = new Agencia(
                rs.getInt("id_agencia"),
                rs.getString("nombre_agencia"),
                rs.getString("rfc_agencia"),
                rs.getString("correo_agencia"),
                rs.getString("tel_agencia"),
                rs.getString("ubicacion")
        );

        Aseguradora aseguradora = new Aseguradora(
                rs.getInt("id_aseguradora"),
                rs.getString("nombre_aseguradora"),
                rs.getString("rfc_aseguradora"),
                rs.getString("correo_aseguradora"),
                rs.getString("tel_aseguradora")
        );

        Cobertura cobertura = new Cobertura(
                rs.getInt("id_cobertura"),
                rs.getString("tipo_cobertura"),
                rs.getDouble("monto"),
                rs.getString("vigencia")
        );

        Agente agente = new Agente(
                rs.getInt("id_trabajador"),
                rs.getInt("id_persona_agente"),
                rs.getString("nom1_agente"),
                rs.getString("nom2_agente"),
                rs.getString("ap1_agente"),
                rs.getString("ap2_agente"),
                rs.getString("tel_agente"),
                rs.getString("correo_agente"),
                rs.getString("num_colaborador"),
                agencia
        );

        Date sqlInicio = rs.getDate("fecha_inicio");
        Date sqlFin = rs.getDate("fecha_fin");

        return new Poliza(
                rs.getInt("id_poliza"),
                rs.getString("num_poliza"),
                rs.getDouble("precio"),
                sqlInicio != null ? sqlInicio.toLocalDate() : null,
                sqlFin != null ? sqlFin.toLocalDate() : null,
                EstadoPoliza.desdeBD(rs.getString("estado_poliza")),
                vehiculo,
                agencia,
                aseguradora,
                cobertura,
                agente
        );
    }
}