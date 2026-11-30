package finalproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PolizasActivasDAO {

    public static class ResultadoVista {
        private final String[] columnas;
        private final List<Object[]> filas;

        public ResultadoVista(String[] columnas, List<Object[]> filas) {
            this.columnas = columnas;
            this.filas = filas;
        }

        public String[] getColumnas() { return columnas; }
        public List<Object[]> getFilas() { return filas; }
    }

    public ResultadoVista read() throws SQLException {
        String sql = "SELECT * FROM v_polizas_activas";
        try (Connection cnx = Conexion.getConexion();
             PreparedStatement ps = cnx.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            ResultSetMetaData meta = rs.getMetaData();
            int totalColumnas = meta.getColumnCount();

            String[] columnas = new String[totalColumnas];
            for (int i = 1; i <= totalColumnas; i++) {
                columnas[i - 1] = formatearEncabezado(meta.getColumnLabel(i));
            }

            List<Object[]> filas = new ArrayList<>();
            while (rs.next()) {
                Object[] fila = new Object[totalColumnas];
                for (int i = 1; i <= totalColumnas; i++) {
                    fila[i - 1] = rs.getObject(i);
                }
                filas.add(fila);
            }

            return new ResultadoVista(columnas, filas);
        }
    }

    private String formatearEncabezado(String etiqueta) {
        if (etiqueta == null || etiqueta.isBlank()) return "";
        String[] partes = etiqueta.replace("_", " ").trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String p : partes) {
            if (!p.isEmpty()) {
                sb.append(Character.toUpperCase(p.charAt(0)))
                  .append(p.substring(1).toLowerCase())
                  .append(" ");
            }
        }
        return sb.toString().trim();
    }
}