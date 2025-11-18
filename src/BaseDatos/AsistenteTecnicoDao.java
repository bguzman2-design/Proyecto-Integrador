 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BaseDatos;

import Logica.AsistenteTecnico;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.sql.CallableStatement;
/**
 *
 * @author BRAYAN
 */
public class AsistenteTecnicoDao {
    public void insertarTecnico(AsistenteTecnico asistente){
    String sql = "{ call BASEPROYECTO.ins_asistente(?,?,?,?,?,?,?,?,?) }";

    try (Connection conn = ConexionAsistente.getInstancia().getConnection();
         CallableStatement cs = conn.prepareCall(sql)) {

        cs.setInt(1, asistente.getNumeroTarjetaProfesional());
        cs.setInt(2, asistente.getNit());
        cs.setString(3, asistente.getNombre());
        cs.setString(4, asistente.getApellido());
        cs.setString(5, asistente.getDireccion());
        cs.setLong(6, asistente.getTelefono());
        cs.setString(7, asistente.getCorreo());
        cs.setString(8, asistente.getClave());
        cs.setString(9, asistente.getEstado());

        cs.execute();

        System.out.println("✔ Asistente Técnico insertado correctamente mediante procedimiento.");

    } catch (SQLException e) {
        System.err.println("❌ Error al insertar Asistente Técnico: " + e.getMessage());
    }
}

    
    public AsistenteTecnico obtenerAsistentePortarjeta(int numeroTarjeta) {
    AsistenteTecnico asistente=null;
    try {Connection conn = Conexion.getInstancia().getConnection();
        String sql = "SELECT * FROM AsistenteTecnico WHERE numeroTarjetaProfesional = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, numeroTarjeta);
        ResultSet rs = stmt.executeQuery();
        
        if (rs.next()) {
            asistente = new AsistenteTecnico( 
                rs.getInt("numeroTarjetaProfesional"),
                rs.getInt("nit"),
                rs.getString("nombre"),
                rs.getString("apellido"),
                rs.getLong("telefono"),
                rs.getString("correo"),
                rs.getString("clave"),
                rs.getString("direccion"),
                rs.getString("estado"));
        }
    } catch (SQLException e) {
        System.out.println("Error al obtener asistente: " + e.getMessage());
    }
       return asistente;  
}   
    
    public boolean existeAsistente(int numeroTarjeta) {
    String sql = "SELECT COUNT(*) FROM ASISTENTETECNICO WHERE NUMEROTARJETAPROFESIONAL = ?";
    try (Connection conn = ConexionAsistente.getInstancia().getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        
        ps.setInt(1, numeroTarjeta);
        ResultSet rs = ps.executeQuery();
        
        if (rs.next()) {
            return rs.getInt(1) > 0; // Devuelve true si ya existe
        }
        return false;
        
    } catch (SQLException e) {
        System.err.println("❌ Error al verificar existencia del asistente: " + e.getMessage());
        return false;
    }
}
    public void actualizarEstado(int tarjeta, String estado){
        String sql = "UPDATE asistentetecnico SET estado = ? WHERE NUMEROTARJETAPROFESIONAL=?";
        try (Connection conn = ConexionAsistente.getInstancia().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, estado);
            ps.setInt(2, tarjeta);
            ps.executeUpdate();
        }catch (SQLException e) {
        System.err.println("Error al actualizar estado: " + e.getMessage());
    }
    }

    public boolean actualizarAsistente(AsistenteTecnico asistente){
        String sql = "UPDATE asistentetecnico SET nombre=?, apellido=?, direccion=?, telefono=?, correo=?, clave=? WHERE NUMEROTARJETAPROFESIONAL =?";
        try (Connection conn = ConexionAsistente.getInstancia().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, asistente.getNombre());
            ps.setString(2, asistente.getApellido());
            ps.setString(3, asistente.getDireccion());
            ps.setLong(4, asistente.getTelefono());
            ps.setString(5, asistente.getCorreo());
            ps.setString(6, asistente.getClave());
            ps.setInt(7,asistente.getNumeroTarjetaProfesional());

            int filas = ps.executeUpdate();
            return filas > 0;

        } catch (SQLException e) {
            System.err.println("Error al actualizar asistente: " + e.getMessage());
            return false;
        }
    }
    
    public List<AsistenteTecnico> obtenerAsistentes() {
    List<AsistenteTecnico> asistentes = new ArrayList<>();
    
    String sql = "SELECT numerotarjetaprofesional,nit, nombre, apellido, telefono, correo, direccion, clave, estado FROM asistentetecnico";
    
    try (Connection conn = ConexionAsistente.getInstancia().getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {
        
        while (rs.next()) {
           
            AsistenteTecnico Asistente = new AsistenteTecnico(
                rs.getInt("numerotarjetaprofesional"),
                rs.getInt("nit"),
                rs.getString("nombre"),
                rs.getString("apellido"),
                rs.getLong("telefono"),
                rs.getString("correo"),
                rs.getString("clave"),
                rs.getString("direccion"),
                rs.getString("estado")
            );
            asistentes.add(Asistente);
        }
    } catch (SQLException e) {
        System.err.println("Error al obtener asistentes: " + e.getMessage());
    }
    return asistentes;
}
    
    public List<AsistenteTecnico> obtenerAsistentesAprobados() {
    List<AsistenteTecnico> asistentes = new ArrayList<>();
    
    String sql = "SELECT numerotarjetaprofesional, nit, nombre, apellido, telefono, correo, direccion, clave, estado FROM asistentetecnico WHERE estado = 'Aprobado'";
    
    try (Connection conn = ConexionAsistente.getInstancia().getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {
        
        while (rs.next()) {
           
            AsistenteTecnico Asistente = new AsistenteTecnico(
                rs.getInt("numerotarjetaprofesional"),
                rs.getInt("nit"),
                rs.getString("nombre"),
                rs.getString("apellido"),
                rs.getLong("telefono"),
                rs.getString("correo"),
                rs.getString("clave"),
                rs.getString("direccion"),
                rs.getString("estado")
            );
            asistentes.add(Asistente);
        }
    } catch (SQLException e) {
        System.err.println("Error al obtener asistentes aprobados: " + e.getMessage());
    }
    return asistentes;
}
}
