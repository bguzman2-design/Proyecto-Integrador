/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BaseDatos;

import Logica.LugarDeProduccion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author BRAYAN
 */
public class LugarProduccionDao {
    public void insertarLugarProduccion(LugarDeProduccion lugar){
        String sql = "INSERT INTO lugar_produccion(idlugarproduccion, nombre, idmunicipio, nitproductor) VALUES ((SELECT NVL(MAX(IDLUGARPRODUCCION), 0) + 1 FROM LUGAR_PRODUCCION),?,?,?)";
        try(Connection conn = ConexionProductor.getInstancia().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            
            
            ps.setString(1,lugar.getNombre());
            ps.setInt(2, lugar.getidMunicipio());
            ps.setInt(3, lugar.getNitproductor());
            
            ps.executeUpdate();
        }catch(SQLException e){
            System.err.println("Error al insertar Lugar."+e.getMessage());
        }
    }
    
    public void cambiarNombre(int id, String nuevoNombre) {
    String sql = "UPDATE lugar_produccion SET nombre = ? WHERE IDLUGARPRODUCCION = ?";
    
    try (Connection conn = ConexionProductor.getInstancia().getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        
        ps.setString(1, nuevoNombre);
        ps.setInt(2, id);
        
        int filasActualizadas = ps.executeUpdate();
        
        if (filasActualizadas > 0) {
            System.out.println("Nombre actualizado correctamente.");
        } else {
            System.out.println("No se encontró ningún lugar con el ID proporcionado.");
        }
        
    } catch (SQLException e) {
        System.err.println("Error al actualizar el nombre del lugar: " + e.getMessage());
      }
    }
    
    public boolean existeLugarProduccion(int idLugar) {
    String sql = "SELECT COUNT(*) FROM LUGAR_PRODUCCION WHERE IDLUGARPRODUCCION = ?";
    try (Connection conn = ConexionProductor.getInstancia().getConnection()) {

        // Verificar qué usuario se está usando

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, idLugar);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            int count = rs.getInt(1);
            return count > 0;
        } else {
            return false;
        }

    } catch (SQLException e) {
        System.err.println("Error al verificar existencia del lugar: " + e.getMessage());
    }
    return false;
}
    
    public List<LugarDeProduccion> obtenerLugares(int nitProductor) {
    List<LugarDeProduccion> lugares = new ArrayList<>();
    String sql = """
        SELECT 
            l.IDLUGARPRODUCCION, l.NOMBRE, l.IDMUNICIPIO, d.NOMBRE AS NOMBRE_DEPARTAMENTO, m.NOMBRE AS NOMBRE_MUNICIPIO,
            l.NITPRODUCTOR
        FROM LUGAR_PRODUCCION l
        JOIN MUNICIPIO m ON l.IDMUNICIPIO = m.IDMUNICIPIO
        JOIN DEPARTAMENTO d ON m.IDDEPARTAMENTO = d.IDDEPARTAMENTO
        WHERE l.NITPRODUCTOR = ?
        """;

    try (Connection conn = ConexionProductor.getInstancia().getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, nitProductor); // Pasamos el parametro

        try (ResultSet rs = ps.executeQuery()) { 
            while (rs.next()) {
                LugarDeProduccion lugar = new LugarDeProduccion(
                        rs.getInt("IDLUGARPRODUCCION"),
                        rs.getString("NOMBRE"),
                        rs.getInt("IDMUNICIPIO"),
                        rs.getString("NOMBRE_DEPARTAMENTO"),
                        rs.getString("NOMBRE_MUNICIPIO"),
                        rs.getInt("NITPRODUCTOR")
                );
                lugares.add(lugar);
            }
        }

    } catch (SQLException e) {
        System.err.println("Error al obtener lugares: " + e.getMessage());
    }

    return lugares;
}
    public boolean tienePrediosAsociados(int idLugar) {
    String sql = "SELECT COUNT(*) FROM predio WHERE idlugarproduccion = ?";
    
    try (Connection conn = ConexionProductor.getInstancia().getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        
        ps.setInt(1, idLugar);
        ResultSet rs = ps.executeQuery();
        
        if (rs.next()) {
            int cantidad = rs.getInt(1);
            return cantidad > 0; // true si tiene predios
        }
    } catch (SQLException e) {
        System.err.println("Error al verificar predios asociados: " + e.getMessage());
    }
    return false;
    }

    public boolean eliminarLugar(int idLugar) {
    if (tienePrediosAsociados(idLugar)) {
        System.out.println("No se puede eliminar: el lugar tiene predios asociados.");
        return false;
    }

    String sql = "DELETE FROM lugar_produccion WHERE idlugarproduccion = ?";
    try (Connection conn = ConexionProductor.getInstancia().getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        
        ps.setInt(1, idLugar);
        int filas = ps.executeUpdate();
        return filas > 0;
    } catch (SQLException e) {
        System.err.println("Error al eliminar lugar: " + e.getMessage());
    }
    return false;
    }

    
}
