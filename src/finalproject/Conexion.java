package finalproject;

import java.sql.*;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Conexion {

    public Connection cnx;
    public ResultSet rs;
    public PreparedStatement ps;

    public Conexion() {
        try {
            cnx = DriverManager.getConnection("jdbc:mysql://localhost/proyecto", "root", "");
            System.out.println("Conexión exitosa");
        } catch (SQLException e) {
            System.out.println("Error de conexión");
        }

    }
}
