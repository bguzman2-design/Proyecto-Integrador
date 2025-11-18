/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BaseDatos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionPropietario {
    private Connection conexion;
    private static ConexionPropietario instancia;

    // 🔹 Datos del propietario
    private final String URL = "jdbc:oracle:thin:@localhost:1521:XE";
    private final String USER = "PROPIETARIO";
    private final String PASSWORD = "propietario123";

    // Constructor privado (patrón Singleton)
    private ConexionPropietario() {
        conectar();
    }

    // Método central para conectar
    private void conectar() {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            conexion = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conexión exitosa al propietario: " + USER);
        } catch (ClassNotFoundException e) {
            System.err.println("❌ Error: Driver de Oracle no encontrado.");
        } catch (SQLException e) {
            System.err.println("❌ Error al conectar con el propietario: " + e.getMessage());
        }
    }

    // Devuelve la instancia única
    public static ConexionPropietario getInstancia() {
        if (instancia == null) {
            instancia = new ConexionPropietario();
        }
        return instancia;
    }

    // 🔹 Devuelve una conexión activa (reconecta si se cerró)
    public Connection getConnection() {
        try {
            if (conexion == null || conexion.isClosed()) {
                System.out.println("⚠ La conexión estaba cerrada. Reconectando...");
                conectar();
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al verificar el estado de la conexión: " + e.getMessage());
        }
        return conexion;
    }

    // Método opcional para cerrar conexión manualmente
    public void cerrarConexion() {
        try {
            if (conexion != null && !conexion.isClosed()) {
                conexion.close();
                System.out.println("✅ Conexión del propietario cerrada correctamente.");
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al cerrar la conexión: " + e.getMessage());
        }
    }
}
