/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BaseDatos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author BRAYAN
 */
public class ConexionProductor {
    private Connection conexionProductor;
    private static ConexionProductor instancia;

    private final String URL = "jdbc:oracle:thin:@localhost:1521:XE";
    private final String USER = "PRODUCTOR";
    private final String PASSWORD = "productor123";

    // Constructor privado (patrón Singleton)
    private ConexionProductor() {
        conectar();
    }

    // Método central para conectar
    private void conectar() {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            conexionProductor = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conexión exitosa como productor a Oracle.");
        } catch (ClassNotFoundException e) {
            System.err.println(" Error: Driver de Oracle no encontrado.");
        } catch (SQLException e) {
            System.err.println(" Error al conectar a la base de datos: " + e.getMessage());
        }
    }

    // Devuelve la instancia única
    public static ConexionProductor getInstancia() {
        if (instancia == null) {
            instancia = new ConexionProductor();
        }
        return instancia;
    }

    // 🔹 Devuelve una conexión activa (reconecta si se cerró)
    public Connection getConnection() {
        try {
            if (conexionProductor == null || conexionProductor.isClosed()) {
                System.out.println(" La conexión estaba cerrada. Reconectando...");
                conectar();
            }
        } catch (SQLException e) {
            System.err.println("Error al verificar el estado de la conexión: " + e.getMessage());
        }
        return conexionProductor;
    }

    // Método opcional para cerrar conexión manualmente
    public void cerrarConexion() {
        try {
            if (conexionProductor != null && !conexionProductor.isClosed()) {
                conexionProductor.close();
                System.out.println("Conexión cerrada correctamente.");
            }
        } catch (SQLException e) {
            System.err.println("Error al cerrar la conexión: " + e.getMessage());
        }
    }
}
