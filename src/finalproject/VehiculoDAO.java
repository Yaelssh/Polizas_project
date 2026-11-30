package finalproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class VehiculoDAO implements DAO<Vehiculo> {

    @Override
    public int create(Vehiculo v) throws SQLException {
        try (Connection cnx = Conexion.getConexion()) {
            int idTipo = obtenerOCrearTipo(cnx, v.getTipoVehiculo().getTipo());
            v.getTipoVehiculo().setIdTipo(idTipo);

            int idMarca = obtenerOCrearMarca(cnx, v.getModelo().getMarca().getNombreMarca());
            v.getModelo().getMarca().setIdMarca(idMarca);

            int idModelo = obtenerOCrearModelo(cnx, v.getModelo().getNombreModelo(), idMarca);
            v.getModelo().setIdModelo(idModelo);

            String sql = "INSERT INTO vehiculo (id_tipo, id_modelo) VALUES (?, ?)";
            try (PreparedStatement ps = cnx.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, idTipo);
                ps.setInt(2, idModelo);
                int filas = ps.executeUpdate();
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) v.setIdVehiculo(rs.getInt(1));
                }
                return filas;
            }
        }
    }

    @Override
    public List<Vehiculo> read() throws SQLException {
        List<Vehiculo> lista = new ArrayList<>();
        String sql = "SELECT v.id_vehiculo, tv.id_tipo, tv.tipo, "
                   + "       mo.id_modelo, mo.nombre_modelo, ma.id_marca, ma.nombre_marca "
                   + "FROM vehiculo v "
                   + "JOIN tipo_vehiculo tv ON tv.id_tipo = v.id_tipo "
                   + "JOIN modelo mo ON mo.id_modelo = v.id_modelo "
                   + "JOIN marca ma ON ma.id_marca = mo.id_marca "
                   + "ORDER BY ma.nombre_marca, mo.nombre_modelo";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                TipoVehiculo tv = new TipoVehiculo(rs.getInt("id_tipo"), rs.getString("tipo"));
                Marca ma = new Marca(rs.getInt("id_marca"), rs.getString("nombre_marca"));
                Modelo mo = new Modelo(rs.getInt("id_modelo"), rs.getString("nombre_modelo"), ma);
                lista.add(new Vehiculo(rs.getInt("id_vehiculo"), tv, mo));
            }
        }
        return lista;
    }

    @Override
    public int update(Vehiculo v) throws SQLException {
        try (Connection cnx = Conexion.getConexion()) {
            int idTipo = obtenerOCrearTipo(cnx, v.getTipoVehiculo().getTipo());
            int idMarca = obtenerOCrearMarca(cnx, v.getModelo().getMarca().getNombreMarca());
            int idModelo = obtenerOCrearModelo(cnx, v.getModelo().getNombreModelo(), idMarca);

            String sql = "UPDATE vehiculo SET id_tipo = ?, id_modelo = ? WHERE id_vehiculo = ?";
            try (PreparedStatement ps = cnx.prepareStatement(sql)) {
                ps.setInt(1, idTipo);
                ps.setInt(2, idModelo);
                ps.setInt(3, v.getIdVehiculo());
                return ps.executeUpdate();
            }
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

    private int obtenerOCrearTipo(Connection cnx, String nombreTipo) throws SQLException {
        try (PreparedStatement ps = cnx.prepareStatement("SELECT id_tipo FROM tipo_vehiculo WHERE LOWER(tipo) = LOWER(?)")) {
            ps.setString(1, nombreTipo.trim());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        try (PreparedStatement ps = cnx.prepareStatement("INSERT INTO tipo_vehiculo (tipo) VALUES (?)", Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, nombreTipo.trim());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        throw new SQLException("Error al registrar tipo de vehículo.");
    }

    private int obtenerOCrearMarca(Connection cnx, String nombreMarca) throws SQLException {
        try (PreparedStatement ps = cnx.prepareStatement("SELECT id_marca FROM marca WHERE LOWER(nombre_marca) = LOWER(?)")) {
            ps.setString(1, nombreMarca.trim());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        try (PreparedStatement ps = cnx.prepareStatement("INSERT INTO marca (nombre_marca) VALUES (?)", Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, nombreMarca.trim());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        throw new SQLException("Error al registrar marca.");
    }

    private int obtenerOCrearModelo(Connection cnx, String nombreModelo, int idMarca) throws SQLException {
        try (PreparedStatement ps = cnx.prepareStatement(
                "SELECT id_modelo FROM modelo WHERE LOWER(nombre_modelo) = LOWER(?) AND id_marca = ?")) {
            ps.setString(1, nombreModelo.trim());
            ps.setInt(2, idMarca);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        try (PreparedStatement ps = cnx.prepareStatement(
                "INSERT INTO modelo (nombre_modelo, id_marca) VALUES (?, ?)", Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, nombreModelo.trim());
            ps.setInt(2, idMarca);
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        throw new SQLException("Error al registrar modelo.");
    }
}