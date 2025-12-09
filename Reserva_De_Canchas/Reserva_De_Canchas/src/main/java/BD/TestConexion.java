/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BD;

import java.sql.Connection;
/**
 *
 * @author USUARIO
 */
public class TestConexion {
    public static void main(String[] args) {
        Connection con = Conexion.conectar();
    }
}