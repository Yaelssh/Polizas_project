package finalproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ModeloDAO implements DAO<Modelo> {

    private static final String SELECT_BASE =
            "SELECT mo.id_modelo, mo.nombre_modelo, ma.id_marca, ma.nombre_marca "
          + "FROM modelo mo "
          + "JOIN marca ma ON ma.id_marca = mo.id_marca ";

    @Override
    public int create(Modelo modelo) throws SQLException {
        String sql = "INSERT INTO modelo (nombre_modelo, id_marca) VALUES (?, ?)";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setString(1, modelo.getNombreModelo());
            ps.setInt(2, modelo.getMarca().getIdMarca());
            return ps.executeUpdate();
        }
    }

    @Override
    public List<Modelo> read() throws SQLException {
        List<Modelo> lista = new ArrayList<>();
        String sql = SELECT_BASE + "ORDER BY ma.nombre_marca, mo.nombre_modelo";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Marca ma = new Marca(rs.getInt("id_marca"), rs.getString("nombre_marca"));
                lista.add(new Modelo(rs.getInt("id_modelo"), rs.getString("nombre_modelo"), ma));
            }
        }
        return lista;
    }

    public List<Modelo> readByMarca(int idMarca) throws SQLException {
        List<Modelo> lista = new ArrayList<>();
        String sql = SELECT_BASE + "WHERE mo.id_marca = ? ORDER BY mo.nombre_modelo";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1, idMarca);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Marca ma = new Marca(rs.getInt("id_marca"), rs.getString("nombre_marca"));
                    lista.add(new Modelo(rs.getInt("id_modelo"), rs.getString("nombre_modelo"), ma));
                }
            }
        }
        return lista;
    }

    @Override
    public int update(Modelo modelo) throws SQLException {
        String sql = "UPDATE modelo SET nombre_modelo = ?, id_marca = ? WHERE id_modelo = ?";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setString(1, modelo.getNombreModelo());
            ps.setInt(2, modelo.getMarca().getIdMarca());
            ps.setInt(3, modelo.getIdModelo());
            return ps.executeUpdate();
        }
    }

    @Override
    public int delete(Modelo modelo) throws SQLException {
        String sql = "DELETE FROM modelo WHERE id_modelo = ?";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1, modelo.getIdModelo());
            return ps.executeUpdate();
        }
    }
}