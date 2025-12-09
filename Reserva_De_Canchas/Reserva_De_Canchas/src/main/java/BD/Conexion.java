/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BD;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author USUARIO
 */
public class Conexion {
    
    private static final String URL = "jdbc:mysql://localhost:3306/ReservaCanchas";
    private static final String USER = "root";
    private static final String PASS = "root"; //contraseña aquí

    public static Connection conectar() {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("Conectado a MySQL correctamente");
            return con;

        } catch (ClassNotFoundException e) {
            System.out.println("ERROR: No se encuentra el Driver de MySQL");
            return null;

        } catch (SQLException e) {
            System.out.println("ERROR al conectar a la base de datos");
            System.out.println(e.getMessage());
            return null;
        }
    }

    static Connection getConnection() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
    


