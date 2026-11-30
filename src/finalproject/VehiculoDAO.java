package finalproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class VehiculoDAO implements DAO<Vehiculo> {

    private static final String SELECT_BASE =
            "SELECT v.id_vehiculo, v.placas, v.numero_serie, v.anio, "
          + "       cl.id_cliente, cl.rfc, "
          + "       p.id_persona, p.primer_nombre, p.segundo_nombre, "
          + "       p.apellido_paterno, p.apellido_materno, p.telefono, p.correo, "
          + "       tv.id_tipo, tv.tipo, "
          + "       mo.id_modelo, mo.nombre_modelo, "
          + "       ma.id_marca, ma.nombre_marca "
          + "FROM vehiculo v "
          + "JOIN cliente cl ON cl.id_cliente = v.id_cliente "
          + "JOIN persona p ON p.id_persona = cl.id_persona "
          + "JOIN tipo_vehiculo tv ON tv.id_tipo = v.id_tipo "
          + "JOIN modelo mo ON mo.id_modelo = v.id_modelo "
          + "JOIN marca ma ON ma.id_marca = mo.id_marca ";

    @Override
    public int create(Vehiculo v) throws SQLException {
        String sql = "INSERT INTO vehiculo (placas, numero_serie, anio, id_cliente, id_tipo, id_modelo) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, v.getPlacas());
            ps.setString(2, v.getNumeroSerie());
            ps.setInt(3, v.getAnio());
            ps.setInt(4, v.getCliente().getIdCliente());
            ps.setInt(5, v.getTipoVehiculo().getIdTipo());
            ps.setInt(6, v.getModelo().getIdModelo());
            int filas = ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    v.setIdVehiculo(rs.getInt(1));
                }
            }
            return filas;
        }
    }

    @Override
    public List<Vehiculo> read() throws SQLException {
        List<Vehiculo> lista = new ArrayList<>();
        String sql = SELECT_BASE + "ORDER BY p.apellido_paterno, p.primer_nombre, v.placas";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapearVehiculo(rs));
            }
        }
        return lista;
    }

    public List<Vehiculo> readByCliente(int idCliente) throws SQLException {
        List<Vehiculo> lista = new ArrayList<>();
        String sql = SELECT_BASE + "WHERE v.id_cliente = ? ORDER BY v.placas";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1, idCliente);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearVehiculo(rs));
                }
            }
        }
        return lista;
    }

    @Override
    public int update(Vehiculo v) throws SQLException {
        String sql = "UPDATE vehiculo SET placas = ?, numero_serie = ?, anio = ?, id_cliente = ?, id_tipo = ?, id_modelo = ? WHERE id_vehiculo = ?";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setString(1, v.getPlacas());
            ps.setString(2, v.getNumeroSerie());
            ps.setInt(3, v.getAnio());
            ps.setInt(4, v.getCliente().getIdCliente());
            ps.setInt(5, v.getTipoVehiculo().getIdTipo());
            ps.setInt(6, v.getModelo().getIdModelo());
            ps.setInt(7, v.getIdVehiculo());
            return ps.executeUpdate();
        }
    }

    @Override
    public int delete(Vehiculo v) throws SQLException {
        String sql = "DELETE FROM vehiculo WHERE id_vehiculo = ?";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1, v.getIdVehiculo());
            return ps.executeUpdate();
        }
    }

    private Vehiculo mapearVehiculo(ResultSet rs) throws SQLException {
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
                rs.getString("tipo")
        );

        return new Vehiculo(
                rs.getInt("id_vehiculo"),
                rs.getString("placas"),
                rs.getString("numero_serie"),
                rs.getInt("anio"),
                cliente,
                modelo,
                tipoVehiculo
        );
    }
}