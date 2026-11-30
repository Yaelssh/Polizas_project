package finalproject;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ReporteDAO implements DAO<Reporte> {

    private static final String SELECT_BASE =
            "SELECT r.id_reporte, r.descripcion, r.fecha_reporte, r.estado_reporte, "
          + "       po.id_poliza, po.num_poliza, po.estado AS estado_poliza, "
          + "       v.id_vehiculo, v.placas, "
          + "       cl.id_cliente, p.primer_nombre, p.segundo_nombre, p.apellido_paterno, p.apellido_materno "
          + "FROM reporte r "
          + "JOIN poliza po ON po.id_poliza = r.id_poliza "
          + "JOIN vehiculo v ON v.id_vehiculo = po.id_vehiculo "
          + "JOIN cliente cl ON cl.id_cliente = v.id_cliente "
          + "JOIN persona p ON p.id_persona = cl.id_persona ";

    @Override
    public int create(Reporte reporte) throws SQLException {
        String sql = "INSERT INTO reporte (descripcion, fecha_reporte, estado_reporte, id_poliza) VALUES (?, ?, ?, ?)";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, reporte.getDescripcion());
            ps.setDate(2, Date.valueOf(reporte.getFechaReporte()));
            ps.setString(3, reporte.getEstadoReporte());
            ps.setInt(4, reporte.getPoliza().getIdPoliza());
            int filas = ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    reporte.setIdReporte(rs.getInt(1));
                }
            }
            return filas;
        }
    }

    @Override
    public List<Reporte> read() throws SQLException {
        List<Reporte> lista = new ArrayList<>();
        String sql = SELECT_BASE + "ORDER BY r.fecha_reporte DESC, r.id_reporte DESC";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapearReporte(rs));
            }
        }
        return lista;
    }

    public List<Reporte> readByPoliza(int idPoliza) throws SQLException {
        List<Reporte> lista = new ArrayList<>();
        String sql = SELECT_BASE + "WHERE r.id_poliza = ? ORDER BY r.fecha_reporte DESC";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1, idPoliza);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearReporte(rs));
                }
            }
        }
        return lista;
    }

    @Override
    public int update(Reporte reporte) throws SQLException {
        String sql = "UPDATE reporte SET descripcion = ?, fecha_reporte = ?, estado_reporte = ?, id_poliza = ? WHERE id_reporte = ?";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setString(1, reporte.getDescripcion());
            ps.setDate(2, Date.valueOf(reporte.getFechaReporte()));
            ps.setString(3, reporte.getEstadoReporte());
            ps.setInt(4, reporte.getPoliza().getIdPoliza());
            ps.setInt(5, reporte.getIdReporte());
            return ps.executeUpdate();
        }
    }

    @Override
    public int delete(Reporte reporte) throws SQLException {
        String sql = "DELETE FROM reporte WHERE id_reporte = ?";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1, reporte.getIdReporte());
            return ps.executeUpdate();
        }
    }

    private Reporte mapearReporte(ResultSet rs) throws SQLException {
        Cliente cliente = new Cliente();
        cliente.setIdCliente(rs.getInt("id_cliente"));
        cliente.setPrimerNombre(rs.getString("primer_nombre"));
        cliente.setSegundoNombre(rs.getString("segundo_nombre"));
        cliente.setApellidoPaterno(rs.getString("apellido_paterno"));
        cliente.setApellidoMaterno(rs.getString("apellido_materno"));

        Vehiculo vehiculo = new Vehiculo();
        vehiculo.setIdVehiculo(rs.getInt("id_vehiculo"));
        vehiculo.setPlacas(rs.getString("placas"));
        vehiculo.setCliente(cliente);

        Poliza poliza = new Poliza();
        poliza.setIdPoliza(rs.getInt("id_poliza"));
        poliza.setNumPoliza(rs.getString("num_poliza"));
        poliza.setEstado(EstadoPoliza.desdeBD(rs.getString("estado_poliza")));
        poliza.setVehiculo(vehiculo);

        Date sqlFecha = rs.getDate("fecha_reporte");

        return new Reporte(
                rs.getInt("id_reporte"),
                rs.getString("descripcion"),
                sqlFecha != null ? sqlFecha.toLocalDate() : null,
                rs.getString("estado_reporte"),
                poliza
        );
    }
}