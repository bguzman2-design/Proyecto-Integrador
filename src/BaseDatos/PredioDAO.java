package BaseDatos;

import Logica.Predio;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PredioDAO {

    // Insertar un nuevo predio
    public void insertarPredio(Predio predio) {
        String sql = "INSERT INTO PREDIO (NUMEROPREDIAL, NOMBRE, DIRECCION, COORDENADAS, AREATOTAL, IDLUGARPRODUCCION, NITPROPIETARIO) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexionPropietario.getInstancia().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, predio.getNumeroPredial());
            ps.setString(2, predio.getNombre());
            ps.setString(3, predio.getDireccion());
            ps.setDouble(4, predio.getCoordenadas());     // ✅ Double
            ps.setFloat(5, predio.getArea());             // ✅ Float
            ps.setInt(6, predio.getLugar());
            ps.setInt(7, predio.getPropietario());

            ps.executeUpdate();
            System.out.println("Predio insertado correctamente.");

        } catch (SQLException e) {
            System.err.println("Error al insertar predio: " + e.getMessage());
        }
    }

    // Consultar predio por número
    public Predio obtenerPredioPorNumero(int numeroPredial) {
        Predio predio = null;
        String sql = "SELECT * FROM PREDIO WHERE NUMEROPREDIAL = ?";

        try (Connection conn = ConexionPropietario.getInstancia().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, numeroPredial);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                predio = new Predio(
                    rs.getInt("NUMEROPREDIAL"),
                    rs.getString("NOMBRE"),
                    rs.getString("DIRECCION"),
                    rs.getDouble("C0ORDENADAS"),
                    rs.getFloat("AREATOTAL"),
                    rs.getInt("IDLUGARPRODUCCION"),
                    rs.getInt("NITPROPIETARIO")
                );
            }

        } catch (SQLException e) {
            System.err.println("Error al obtener predio: " + e.getMessage());
        }

        return predio;
    }

    // Listar todos los predios
    public List<Predio> obtenerPredios(int nitPropietario) {
        List<Predio> lista = new ArrayList<>();
        String sql = "SELECT * FROM PREDIO WHERE NITPROPIETARIO = ?";

        try (Connection conn = ConexionPropietario.getInstancia().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);) {
             ps.setInt(1, nitPropietario);
             ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Predio predio = new Predio(
                    rs.getInt("NUMEROPREDIAL"),
                    rs.getString("NOMBRE"),
                    rs.getString("DIRECCION"),
                    rs.getDouble("COORDENADAS"),
                    rs.getFloat("AREATOTAL"),
                    rs.getInt("IDLUGARPRODUCCION"),
                    rs.getInt("NITPROPIETARIO")
                );
                lista.add(predio);
            }

        } catch (SQLException e) {
            System.err.println("Error al listar predios: " + e.getMessage());
        }

        return lista;
    }

    // Verificar si existe
    public boolean existePredio(int numeroPredial) {
        String sql = "SELECT COUNT(*) FROM PREDIO WHERE NUMEROPREDIAL = ?";
        try (Connection conn = Conexion.getInstancia().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, numeroPredial);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.err.println("Error al verificar existencia de predio: " + e.getMessage());
        }
        return false;
    }
    
    

    public boolean eliminarpredio(int numeroPredial) {
    String sql = "DELETE FROM predio WHERE numeropredial = ?";
    try (Connection conn = ConexionPropietario.getInstancia().getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        
        ps.setInt(1, numeroPredial);
        int filas = ps.executeUpdate();
        return filas > 0;
    } catch (SQLException e) {
        System.err.println("Error al eliminar Predio: " + e.getMessage());
    }
    return false;
}
    
    public void cambiarNombre(int numeroPredial, String nuevoNombre) {
    String sql = "UPDATE predio SET nombre = ? WHERE numeroPredial = ?";
    
    try (Connection conn = ConexionPropietario.getInstancia().getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        
        ps.setString(1, nuevoNombre);
        ps.setInt(2, numeroPredial);
        
        int filasActualizadas = ps.executeUpdate();
        
        if (filasActualizadas > 0) {
            System.out.println("Nombre actualizado correctamente.");
        } else {
            System.out.println("No se encontró ningún predio.");
        }
        
    } catch (SQLException e) {
        System.err.println("Error al actualizar el nombre del predio: " + e.getMessage());
    }
}
}