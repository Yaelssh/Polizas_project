package finalproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CoberturaDAO implements DAO<Cobertura> {

    private static final String SELECT_BASE =
            "SELECT id_cobertura, tipo, monto, vigencia FROM cobertura ";

    @Override
    public int create(Cobertura cobertura) throws SQLException {
        String sql = "INSERT INTO cobertura (tipo, monto, vigencia) VALUES (?, ?, ?)";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setString(1, cobertura.getTipo());
            ps.setDouble(2, cobertura.getMonto());
            ps.setString(3, cobertura.getVigencia());
            return ps.executeUpdate();
        }
    }

    @Override
    public List<Cobertura> read() throws SQLException {
        List<Cobertura> lista = new ArrayList<>();
        String sql = SELECT_BASE + "ORDER BY tipo";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Cobertura(
                        rs.getInt("id_cobertura"),
                        rs.getString("tipo"),
                        rs.getDouble("monto"),
                        rs.getString("vigencia")
                ));
            }
        }
        return lista;
    }

    @Override
    public int update(Cobertura cobertura) throws SQLException {
        String sql = "UPDATE cobertura SET tipo = ?, monto = ?, vigencia = ? WHERE id_cobertura = ?";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setString(1, cobertura.getTipo());
            ps.setDouble(2, cobertura.getMonto());
            ps.setString(3, cobertura.getVigencia());
            ps.setInt(4, cobertura.getIdCobertura());
            return ps.executeUpdate();
        }
    }

    @Override
    public int delete(Cobertura cobertura) throws SQLException {
        String sql = "DELETE FROM cobertura WHERE id_cobertura = ?";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1, cobertura.getIdCobertura());
            return ps.executeUpdate();
        }
    }
}