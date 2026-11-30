package finalproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TipoVehiculoDAO implements DAO<TipoVehiculo> {

    private static final String SELECT_BASE =
            "SELECT id_tipo, tipo FROM tipo_vehiculo ";

    @Override
    public int create(TipoVehiculo tv) throws SQLException {
        String sql = "INSERT INTO tipo_vehiculo (tipo) VALUES (?)";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setString(1, tv.getTipo());
            return ps.executeUpdate();
        }
    }

    @Override
    public List<TipoVehiculo> read() throws SQLException {
        List<TipoVehiculo> lista = new ArrayList<>();
        String sql = SELECT_BASE + "ORDER BY tipo";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new TipoVehiculo(
                        rs.getInt("id_tipo"),
                        rs.getString("tipo")
                ));
            }
        }
        return lista;
    }

    @Override
    public int update(TipoVehiculo tv) throws SQLException {
        String sql = "UPDATE tipo_vehiculo SET tipo = ? WHERE id_tipo = ?";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setString(1, tv.getTipo());
            ps.setInt(2, tv.getIdTipo());
            return ps.executeUpdate();
        }
    }

    @Override
    public int delete(TipoVehiculo tv) throws SQLException {
        String sql = "DELETE FROM tipo_vehiculo WHERE id_tipo = ?";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1, tv.getIdTipo());
            return ps.executeUpdate();
        }
    }
}