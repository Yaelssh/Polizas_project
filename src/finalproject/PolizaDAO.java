package finalproject;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class PolizaDAO implements DAO<Poliza> {

    @Override
    public int create(Poliza p) throws SQLException {
        try (Connection cnx = Conexion.getConexion()) {
            Integer idAseg = null;
            if (p.getAseguradora() != null && !p.getAseguradora().getNombre().isBlank()) {
                idAseg = obtenerOCrearAseguradora(cnx, p.getAseguradora().getNombre());
            }

            String sql = "INSERT INTO poliza (num_poliza, placas, precio, fecha_inicio, fecha_fin, estado, "
                       + "id_cliente, id_vehiculo, id_cobertura, id_aseguradora, id_trabajador) "
                       + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            try (PreparedStatement ps = cnx.prepareStatement(sql)) {
                ps.setString(1, p.getNumPoliza());
                ps.setString(2, p.getPlacas());
                ps.setDouble(3, p.getPrecio());
                ps.setDate(4, Date.valueOf(p.getFechaInicio()));
                ps.setDate(5, Date.valueOf(p.getFechaFin()));
                ps.setString(6, p.getEstado() != null ? p.getEstado().name() : EstadoPoliza.ACTIVA.name());
                ps.setInt(7, p.getCliente().getIdCliente());
                ps.setInt(8, p.getVehiculo().getIdVehiculo());
                ps.setInt(9, p.getCobertura().getIdCobertura());
                if (idAseg != null) ps.setInt(10, idAseg);
                else ps.setNull(10, Types.INTEGER);
                if (p.getAgente() != null && p.getAgente().getIdTrabajador() > 0) {
                    ps.setInt(11, p.getAgente().getIdTrabajador());
                } else {
                    ps.setNull(11, Types.INTEGER);
                }
                return ps.executeUpdate();
            }
        }
    }

    @Override
    public List<Poliza> read() throws SQLException {
        List<Poliza> lista = new ArrayList<>();
        String sql = "SELECT po.id_poliza, po.num_poliza, po.placas, po.precio, po.fecha_inicio, po.fecha_fin, po.estado, "
                   + "       cl.id_cliente, cl.edad, cl.rfc, per.id_persona, per.primer_nombre, per.telefono, per.correo, "
                   + "       v.id_vehiculo, tv.id_tipo, tv.tipo AS tipo_vehiculo, "
                   + "       mo.id_modelo, mo.nombre_modelo, ma.id_marca, ma.nombre_marca, "
                   + "       cob.id_cobertura, cob.tipo AS tipo_cobertura, cob.monto, cob.vigencia, "
                   + "       ase.id_aseguradora, ase.nombre AS nombre_aseguradora, "
                   + "       tr.id_trabajador, tr.num_colaborador, ptr.id_persona AS id_per_ag, ptr.primer_nombre AS nom_ag "
                   + "FROM poliza po "
                   + "JOIN cliente cl ON cl.id_cliente = po.id_cliente "
                   + "JOIN persona per ON per.id_persona = cl.id_persona "
                   + "JOIN vehiculo v ON v.id_vehiculo = po.id_vehiculo "
                   + "JOIN tipo_vehiculo tv ON tv.id_tipo = v.id_tipo "
                   + "JOIN modelo mo ON mo.id_modelo = v.id_modelo "
                   + "JOIN marca ma ON ma.id_marca = mo.id_marca "
                   + "JOIN cobertura cob ON cob.id_cobertura = po.id_cobertura "
                   + "LEFT JOIN aseguradora ase ON ase.id_aseguradora = po.id_aseguradora "
                   + "LEFT JOIN trabajador tr ON tr.id_trabajador = po.id_trabajador "
                   + "LEFT JOIN persona ptr ON ptr.id_persona = tr.id_persona "
                   + "ORDER BY po.id_poliza DESC";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Cliente cli = new Cliente(
                        rs.getInt("id_cliente"),
                        rs.getInt("id_persona"),
                        rs.getString("primer_nombre"),
                        rs.getInt("edad"),
                        rs.getString("rfc"),
                        rs.getString("telefono"),
                        rs.getString("correo")
                );
                TipoVehiculo tv = new TipoVehiculo(rs.getInt("id_tipo"), rs.getString("tipo_vehiculo"));
                Marca ma = new Marca(rs.getInt("id_marca"), rs.getString("nombre_marca"));
                Modelo mo = new Modelo(rs.getInt("id_modelo"), rs.getString("nombre_modelo"), ma);
                Vehiculo veh = new Vehiculo(rs.getInt("id_vehiculo"), tv, mo);

                Cobertura cob = new Cobertura(
                        rs.getInt("id_cobertura"),
                        rs.getString("tipo_cobertura"),
                        rs.getDouble("monto"),
                        rs.getString("vigencia")
                );

                Aseguradora ase = null;
                int idAseg = rs.getInt("id_aseguradora");
                if (!rs.wasNull() && idAseg > 0) {
                    ase = new Aseguradora(idAseg, rs.getString("nombre_aseguradora"), "", "", "");
                }

                Agente ag = null;
                int idTrab = rs.getInt("id_trabajador");
                if (!rs.wasNull() && idTrab > 0) {
                    ag = new Agente(idTrab, rs.getInt("id_per_ag"), rs.getString("nom_ag"), "", "", rs.getString("num_colaborador"), null);
                }

                Date ini = rs.getDate("fecha_inicio");
                Date fin = rs.getDate("fecha_fin");

                lista.add(new Poliza(
                        rs.getInt("id_poliza"),
                        rs.getString("num_poliza"),
                        rs.getString("placas"),
                        rs.getDouble("precio"),
                        ini != null ? ini.toLocalDate() : null,
                        fin != null ? fin.toLocalDate() : null,
                        EstadoPoliza.desdeBD(rs.getString("estado")),
                        cli, veh, cob, ase, ag
                ));
            }
        }
        return lista;
    }

    @Override
    public int update(Poliza p) throws SQLException {
        try (Connection cnx = Conexion.getConexion()) {
            Integer idAseg = null;
            if (p.getAseguradora() != null && !p.getAseguradora().getNombre().isBlank()) {
                idAseg = obtenerOCrearAseguradora(cnx, p.getAseguradora().getNombre());
            }

            String sql = "UPDATE poliza SET num_poliza = ?, placas = ?, precio = ?, fecha_inicio = ?, fecha_fin = ?, "
                       + "estado = ?, id_cliente = ?, id_vehiculo = ?, id_cobertura = ?, id_aseguradora = ?, id_trabajador = ? "
                       + "WHERE id_poliza = ?";
            try (PreparedStatement ps = cnx.prepareStatement(sql)) {
                ps.setString(1, p.getNumPoliza());
                ps.setString(2, p.getPlacas());
                ps.setDouble(3, p.getPrecio());
                ps.setDate(4, Date.valueOf(p.getFechaInicio()));
                ps.setDate(5, Date.valueOf(p.getFechaFin()));
                ps.setString(6, p.getEstado() != null ? p.getEstado().name() : EstadoPoliza.ACTIVA.name());
                ps.setInt(7, p.getCliente().getIdCliente());
                ps.setInt(8, p.getVehiculo().getIdVehiculo());
                ps.setInt(9, p.getCobertura().getIdCobertura());
                if (idAseg != null) ps.setInt(10, idAseg);
                else ps.setNull(10, Types.INTEGER);
                if (p.getAgente() != null && p.getAgente().getIdTrabajador() > 0) {
                    ps.setInt(11, p.getAgente().getIdTrabajador());
                } else {
                    ps.setNull(11, Types.INTEGER);
                }
                ps.setInt(12, p.getIdPoliza());
                return ps.executeUpdate();
            }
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

    private int obtenerOCrearAseguradora(Connection cnx, String nombre) throws SQLException {
        try (PreparedStatement ps = cnx.prepareStatement("SELECT id_aseguradora FROM aseguradora WHERE LOWER(nombre) = LOWER(?)")) {
            ps.setString(1, nombre.trim());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        try (PreparedStatement ps = cnx.prepareStatement("INSERT INTO aseguradora (nombre) VALUES (?)", Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, nombre.trim());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        throw new SQLException("Error al registrar aseguradora.");
    }
}