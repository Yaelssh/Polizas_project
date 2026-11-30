package finalproject;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PagoDAO implements DAO<Pago> {

    private static final String SELECT_BASE =
            "SELECT pg.id_pago, pg.monto, pg.fecha_pago, pg.metodo_pago, "
          + "       po.id_poliza, po.num_poliza, po.precio, po.estado AS estado_poliza, "
          + "       v.id_vehiculo, v.placas, "
          + "       cl.id_cliente, p.primer_nombre, p.segundo_nombre, p.apellido_paterno, p.apellido_materno "
          + "FROM pago pg "
          + "JOIN poliza po ON po.id_poliza = pg.id_poliza "
          + "JOIN vehiculo v ON v.id_vehiculo = po.id_vehiculo "
          + "JOIN cliente cl ON cl.id_cliente = v.id_cliente "
          + "JOIN persona p ON p.id_persona = cl.id_persona ";

    @Override
    public int create(Pago pago) throws SQLException {
        String sql = "INSERT INTO pago (monto, fecha_pago, metodo_pago, id_poliza) VALUES (?, ?, ?, ?)";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setDouble(1, pago.getMonto());
            ps.setDate(2, Date.valueOf(pago.getFechaPago()));
            ps.setString(3, pago.getMetodoPago());
            ps.setInt(4, pago.getPoliza().getIdPoliza());
            int filas = ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    pago.setIdPago(rs.getInt(1));
                }
            }
            return filas;
        }
    }

    @Override
    public List<Pago> read() throws SQLException {
        List<Pago> lista = new ArrayList<>();
        String sql = SELECT_BASE + "ORDER BY pg.fecha_pago DESC, pg.id_pago DESC";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapearPago(rs));
            }
        }
        return lista;
    }

    public List<Pago> readByPoliza(int idPoliza) throws SQLException {
        List<Pago> lista = new ArrayList<>();
        String sql = SELECT_BASE + "WHERE pg.id_poliza = ? ORDER BY pg.fecha_pago DESC";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1, idPoliza);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearPago(rs));
                }
            }
        }
        return lista;
    }

    @Override
    public int update(Pago pago) throws SQLException {
        String sql = "UPDATE pago SET monto = ?, fecha_pago = ?, metodo_pago = ?, id_poliza = ? WHERE id_pago = ?";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setDouble(1, pago.getMonto());
            ps.setDate(2, Date.valueOf(pago.getFechaPago()));
            ps.setString(3, pago.getMetodoPago());
            ps.setInt(4, pago.getPoliza().getIdPoliza());
            ps.setInt(5, pago.getIdPago());
            return ps.executeUpdate();
        }
    }

    @Override
    public int delete(Pago pago) throws SQLException {
        String sql = "DELETE FROM pago WHERE id_pago = ?";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1, pago.getIdPago());
            return ps.executeUpdate();
        }
    }

    private Pago mapearPago(ResultSet rs) throws SQLException {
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
        poliza.setPrecio(rs.getDouble("precio"));
        poliza.setEstado(EstadoPoliza.desdeBD(rs.getString("estado_poliza")));
        poliza.setVehiculo(vehiculo);

        Date sqlFecha = rs.getDate("fecha_pago");

        return new Pago(
                rs.getInt("id_pago"),
                rs.getDouble("monto"),
                sqlFecha != null ? sqlFecha.toLocalDate() : null,
                rs.getString("metodo_pago"),
                poliza
        );
    }
}
