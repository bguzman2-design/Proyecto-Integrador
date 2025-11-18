/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BaseDatos;

/**
 *
 * @author BRAYAN
 */
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
public class Main {
    public static void main(String[] args) {
        try {
            // Usamos la clase Conexion
            Connection con = Conexion.getInstancia().getConnection();

            if (con != null) {
                System.out.println("Conexión obtenida desde Main.");
            }

            // Probar con una consulta
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM DEPARTAMENTO");

            while (rs.next()) {
                System.out.println(rs.getInt("IdDepartamento") + " - " + rs.getString("Nombre"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}