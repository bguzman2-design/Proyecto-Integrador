/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BaseDatos;
import Logica.Productor;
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
public class ProductorDao {
    
    public void insertarProductor(Productor productor) {

        String sql = "{ call ins_productor(?,?,?,?,?,?,?,?) }";

        try (Connection conn = ConexionProductor.getInstancia().getConnection();
             CallableStatement cs = conn.prepareCall(sql)) {

            cs.setInt(1, productor.getNit());
            cs.setString(2, productor.getNombre());
            cs.setString(3, productor.getApellido());
            cs.setLong(4, productor.getTelefono());
            cs.setString(5, productor.getCorreo());
            cs.setString(6, productor.getClave());
            cs.setString(7, productor.getDireccion());
            cs.setString(8, "Pendiente");  // o productor.getEstado()

            cs.execute();

        } catch (SQLException e) {
            System.err.println("ERROR al insertar productor: " + e.getMessage());
        }
    }   



    
    public boolean existeProductor(int nit) {
    String sql = "SELECT COUNT(*) FROM PRODUCTOR WHERE NIT = ?";
    try (Connection conn = ConexionProductor.getInstancia().getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        
        ps.setInt(1, nit);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return rs.getInt(1) > 0; // Devuelve true si ya existe
        }
    } catch (SQLException e) {
        System.err.println("Error al verificar existencia del productor: " + e.getMessage());
    }
    return false;
}   
    public boolean actualizarProductor(Productor productor){
        String sql = "UPDATE PRODUCTOR SET nombre=?, apellido=?, direccion=?, telefono=?, correo=? WHERE nit=?";
        try (Connection conn = ConexionProductor.getInstancia().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, productor.getNombre());
            ps.setString(2, productor.getApellido());
            ps.setString(3, productor.getDireccion());
            ps.setLong(4, productor.getTelefono());
            ps.setString(5, productor.getCorreo());
            ps.setInt(6,productor.getNit());

            int filas = ps.executeUpdate();
            if (filas>0){
                System.out.println("Productor actualizado correctamente");
            }
            return filas > 0;

        } catch (SQLException e) {
            System.err.println("Error al actualizar productor: " + e.getMessage());
            return false;
        }
    }
    
    
    public Productor obtenerProductorPorNIT(int nit) {
    Productor productor=null;
    try {Connection conn = ConexionProductor.getInstancia().getConnection();
        String sql = "SELECT * FROM PRODUCTOR WHERE NIT = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, nit);
        ResultSet rs = stmt.executeQuery();
        
        if (rs.next()) {
            productor = new Productor( 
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
        e.printStackTrace();
    }
       return productor;  
}
    public List<Productor> obtenerProductores() {
    List<Productor> productores = new ArrayList<>();
    
    String sql = "SELECT nit, nombre, apellido, telefono, correo, clave, direccion, estado FROM productor";
    
    try (Connection conn = ConexionProductor.getInstancia().getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {
        
        while (rs.next()) {
            Productor productor = new Productor(
                rs.getInt("nit"),
                rs.getString("nombre"),
                rs.getString("apellido"),
                rs.getLong("telefono"),
                rs.getString("correo"),
                rs.getString("clave"),
                rs.getString("direccion"),
                rs.getString("estado")
            );
            productores.add(productor);
        }
    } catch (SQLException e) {
        System.err.println("Error al obtener productores: " + e.getMessage());
    }
    return productores;
}
    public void actualizarEstado(int nit, String estado){
        String sql = "UPDATE productor SET estado = ? WHERE nit=?";
        try (Connection conn = Conexion.getInstancia().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, estado);
            ps.setInt(2, nit);
            ps.executeUpdate();
        }catch (SQLException e) {
        System.err.println("Error al actualizar estado: " + e.getMessage());
    }
    }
}
