/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BaseDatos;



import Logica.Propietario;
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
public class PropietarioDao {
    public void insertarPropietario(Propietario propietario){
    String sql = "{ call BASEPROYECTO.ins_propietario(?,?,?,?,?,?,?,?) }";

    try (Connection conn = ConexionPropietario.getInstancia().getConnection();
         CallableStatement cs = conn.prepareCall(sql)) {

        cs.setInt(1, propietario.getNit());
        cs.setString(2, propietario.getNombre());
        cs.setString(3, propietario.getApellido());
        cs.setString(4, propietario.getDireccion());
        cs.setLong(5, propietario.getTelefono());
        cs.setString(6, propietario.getCorreo());
        cs.setString(7, propietario.getClave());
        cs.setString(8, propietario.getEstado());

        cs.execute();

        System.out.println("✔ Propietario insertado correctamente mediante procedimiento.");
    } catch (SQLException e) {
        System.err.println("❌ Error al insertar Propietario: " + e.getMessage());
    }
}

    
    public boolean existePropietario(int nit) {
    String sql = "SELECT COUNT(*) FROM propietario WHERE NIT = ?";
    try (Connection conn = ConexionPropietario.getInstancia().getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        
        ps.setInt(1, nit);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return rs.getInt(1) > 0; // Devuelve true si ya existe
        }
    } catch (SQLException e) {
        System.err.println("Error al verificar existencia del propietario: " + e.getMessage());
    }
    return false;
}
    
    public boolean actualizarPropietario(Propietario propietario){
        String sql = "UPDATE propietario SET nombre=?, apellido=?, direccion=?, telefono=?, correo=? WHERE nit=?";
        try (Connection conn = ConexionPropietario.getInstancia().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, propietario.getNombre());
            ps.setString(2, propietario.getApellido());
            ps.setString(3, propietario.getDireccion());
            ps.setLong(4, propietario.getTelefono());
            ps.setString(5, propietario.getCorreo());
            ps.setInt(6,propietario.getNit());

            int filas = ps.executeUpdate();
            return filas > 0;

        } catch (SQLException e) {
            System.err.println("Error al actualizar productor: " + e.getMessage());
            return false;
        }
    }
    
    
    public Propietario obtenerPropietarioPorNIT(int nit) {
    Propietario propietario=null;
    try {Connection conn = ConexionPropietario.getInstancia().getConnection();
        String sql = "SELECT * FROM propietario WHERE NIT = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, nit);
        ResultSet rs = stmt.executeQuery();
        
        
        if (rs.next()) {
            propietario = new Propietario( 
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
       return propietario;  
}
    public void actualizarEstado(int nit, String estado){
        String sql = "UPDATE propietario SET estado = ? WHERE nit=?";
        try (Connection conn = ConexionPropietario.getInstancia().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, estado);
            ps.setInt(2, nit);
            ps.executeUpdate();
        }catch (SQLException e) {
        System.err.println("Error al actualizar estado: " + e.getMessage());
    }
    }
    
    public List<Propietario> obtenerPropietarios() {
    List<Propietario> propietarios = new ArrayList<>();
    
    String sql = "SELECT nit, nombre, apellido, telefono, correo, clave, direccion, estado FROM propietario";
    
    try (Connection conn = ConexionPropietario.getInstancia().getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {
        
        while (rs.next()) {
            Propietario propietario = new Propietario(
                rs.getInt("nit"),
                rs.getString("nombre"),
                rs.getString("apellido"),
                rs.getLong("telefono"),
                rs.getString("correo"),
                rs.getString("clave"),
                rs.getString("direccion"),
                rs.getString("estado")
            );
            propietarios.add(propietario);
        }
    } catch (SQLException e) {
        System.err.println("Error al obtener productores: " + e.getMessage());
    }
    return propietarios;
}
}
