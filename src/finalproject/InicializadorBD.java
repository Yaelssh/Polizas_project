package finalproject;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;

public class InicializadorBD {

    public static void inicializar() {
        try (Connection cnx = Conexion.getConexion();
             Statement st = cnx.createStatement()) {

            boolean reconstruir = false;
            try (ResultSet rs = st.executeQuery("SHOW TABLES LIKE 'municipio'")) {
                if (rs.next()) reconstruir = true;
            }
            if (!reconstruir) {
                try (ResultSet rs = st.executeQuery("SHOW TABLES LIKE 'trabajador'")) {
                    if (!rs.next()) reconstruir = true;
                }
            }

            if (reconstruir) {
                st.executeUpdate("DROP DATABASE IF EXISTS finalproject");
                st.executeUpdate("CREATE DATABASE finalproject");
                st.executeUpdate("USE finalproject");
            }

            String[] ddl = {
                "CREATE TABLE IF NOT EXISTS persona ("
              + "  id_persona INT AUTO_INCREMENT PRIMARY KEY,"
              + "  primer_nombre VARCHAR(150) NOT NULL,"
              + "  segundo_nombre VARCHAR(60),"
              + "  apellido_paterno VARCHAR(60),"
              + "  apellido_materno VARCHAR(60),"
              + "  telefono VARCHAR(25),"
              + "  correo VARCHAR(100)"
              + ")",

                "CREATE TABLE IF NOT EXISTS cliente ("
              + "  id_cliente INT AUTO_INCREMENT PRIMARY KEY,"
              + "  edad INT NOT NULL,"
              + "  rfc VARCHAR(20) NOT NULL,"
              + "  id_persona INT NOT NULL,"
              + "  FOREIGN KEY (id_persona) REFERENCES persona(id_persona)"
              + ")",

                "CREATE TABLE IF NOT EXISTS agencia ("
              + "  id_agencia INT AUTO_INCREMENT PRIMARY KEY,"
              + "  nombre VARCHAR(100) NOT NULL,"
              + "  rfc VARCHAR(20),"
              + "  correo VARCHAR(100),"
              + "  telefono VARCHAR(25),"
              + "  ubicacion VARCHAR(150)"
              + ")",

                "CREATE TABLE IF NOT EXISTS trabajador ("
              + "  id_trabajador INT AUTO_INCREMENT PRIMARY KEY,"
              + "  num_colaborador VARCHAR(30) NOT NULL,"
              + "  tipo VARCHAR(20) NOT NULL,"
              + "  id_persona INT NOT NULL,"
              + "  id_agencia INT NOT NULL,"
              + "  FOREIGN KEY (id_persona) REFERENCES persona(id_persona),"
              + "  FOREIGN KEY (id_agencia) REFERENCES agencia(id_agencia)"
              + ")",

                "CREATE TABLE IF NOT EXISTS aseguradora ("
              + "  id_aseguradora INT AUTO_INCREMENT PRIMARY KEY,"
              + "  nombre VARCHAR(100) NOT NULL,"
              + "  rfc VARCHAR(20),"
              + "  correo VARCHAR(100),"
              + "  telefono VARCHAR(25)"
              + ")",

                "CREATE TABLE IF NOT EXISTS tipo_vehiculo ("
              + "  id_tipo INT AUTO_INCREMENT PRIMARY KEY,"
              + "  tipo VARCHAR(60) NOT NULL"
              + ")",

                "CREATE TABLE IF NOT EXISTS marca ("
              + "  id_marca INT AUTO_INCREMENT PRIMARY KEY,"
              + "  nombre_marca VARCHAR(60) NOT NULL"
              + ")",

                "CREATE TABLE IF NOT EXISTS modelo ("
              + "  id_modelo INT AUTO_INCREMENT PRIMARY KEY,"
              + "  nombre_modelo VARCHAR(60) NOT NULL,"
              + "  id_marca INT NOT NULL,"
              + "  FOREIGN KEY (id_marca) REFERENCES marca(id_marca)"
              + ")",

                "CREATE TABLE IF NOT EXISTS vehiculo ("
              + "  id_vehiculo INT AUTO_INCREMENT PRIMARY KEY,"
              + "  placas VARCHAR(20),"
              + "  numero_serie VARCHAR(50),"
              + "  anio INT,"
              + "  id_cliente INT,"
              + "  id_tipo INT NOT NULL,"
              + "  id_modelo INT NOT NULL,"
              + "  FOREIGN KEY (id_cliente) REFERENCES cliente(id_cliente),"
              + "  FOREIGN KEY (id_tipo) REFERENCES tipo_vehiculo(id_tipo),"
              + "  FOREIGN KEY (id_modelo) REFERENCES modelo(id_modelo)"
              + ")",

                "CREATE TABLE IF NOT EXISTS cobertura ("
              + "  id_cobertura INT AUTO_INCREMENT PRIMARY KEY,"
              + "  tipo VARCHAR(80) NOT NULL,"
              + "  monto DOUBLE NOT NULL,"
              + "  vigencia VARCHAR(50) NOT NULL"
              + ")",

                "CREATE TABLE IF NOT EXISTS poliza ("
              + "  id_poliza INT AUTO_INCREMENT PRIMARY KEY,"
              + "  num_poliza VARCHAR(40) NOT NULL,"
              + "  placas VARCHAR(20) NOT NULL,"
              + "  precio DOUBLE NOT NULL,"
              + "  fecha_inicio DATE NOT NULL,"
              + "  fecha_fin DATE NOT NULL,"
              + "  estado VARCHAR(20) NOT NULL,"
              + "  id_cliente INT NOT NULL,"
              + "  id_vehiculo INT NOT NULL,"
              + "  id_cobertura INT NOT NULL,"
              + "  id_aseguradora INT,"
              + "  id_trabajador INT,"
              + "  FOREIGN KEY (id_cliente) REFERENCES cliente(id_cliente),"
              + "  FOREIGN KEY (id_vehiculo) REFERENCES vehiculo(id_vehiculo),"
              + "  FOREIGN KEY (id_cobertura) REFERENCES cobertura(id_cobertura),"
              + "  FOREIGN KEY (id_aseguradora) REFERENCES aseguradora(id_aseguradora),"
              + "  FOREIGN KEY (id_trabajador) REFERENCES trabajador(id_trabajador)"
              + ")"
            };

            for (String sql : ddl) {
                st.executeUpdate(sql);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al inicializar MySQL: " + ex.getMessage());
        }
    }
}