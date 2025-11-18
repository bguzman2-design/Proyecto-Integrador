/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BaseDatos;

import Logica.Lote;
import Logica.LugarDeProduccion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LoteDao {

    public boolean insertarLote(Lote lote) {
        String sql = """
            INSERT INTO lote (numerolote, area, fechasiembra, capacidaddeproducion, idcultivo, cantidadplantas, idlugarproduccion) 
                    VALUES ((SELECT NVL(MAX(numerolote), 0) + 1 FROM lote),?, ?, ?, ?, ?, ?)
        """;

        try (Connection conn = ConexionProductor.getInstancia().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Convertimos la fecha de siembra a java.sql.Date
            java.sql.Date fechaSQL = new java.sql.Date(lote.getFechaSiembra().getTime());
           
            // Asignamos parámetros
            ps.setInt(1, lote.getArea());
            ps.setDate(2, fechaSQL);
            ps.setInt(3, lote.getCapacidadProduccion());
            ps.setInt(4, lote.getIdCultivo());
            ps.setInt(5, lote.getCantPlantas());
            ps.setInt(6, lote.getIdLugar());

            int filas = ps.executeUpdate();
            return filas > 0; // true si se insertó correctamente

        } catch (SQLException e) {
            System.err.println("Error al insertar lote: " + e.getMessage());
            return false;
        }
    }
    
    public boolean eliminarLote(int numeroLote) {
    String sql = "UPDATE lote SET fechaeliminacion = SYSDATE WHERE numerolote = ? AND fechaeliminacion IS NULL";

    try (Connection conn = ConexionProductor.getInstancia().getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, numeroLote);

        int filas = ps.executeUpdate();
        return filas > 0; // true si se actualizó correctamente

    } catch (SQLException e) {
        System.err.println("Error al eliminar lógicamente el lote: " + e.getMessage());
        return false;
    }
}
    
    public List<Lote> obtenerLotes(int idLugar) {
    List<Lote> lotes = new ArrayList<>();
    String sql = """
        SELECT 
            numerolote,area,fechasiembra,fechaeliminacion,CAPACIDADDEPRODUCION,idCultivo,cantidadplantas,idLugarProduccion
            FROM lote 
            WHERE idlugarproduccion=? AND fechaeliminacion IS NULL
        """;

    try (Connection conn = ConexionProductor.getInstancia().getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, idLugar); // Pasamos el parametro
//int numero, int area, Date fechaSiembra, Date fechaEliminacion,int capacidadProduccion, int idCultivo, int cantPlantas, int idLugarProduccion
        try (ResultSet rs = ps.executeQuery()) { 
            while (rs.next()) {
                 Lote lote = new Lote(
                    rs.getInt("NUMEROLOTE"),
                    rs.getInt("AREA"),
                    rs.getDate("FECHASIEMBRA"),
                    rs.getDate("FECHAELIMINACION"),
                    rs.getInt("CAPACIDADDEPRODUCION"),
                    rs.getInt("IDCULTIVO"),
                    rs.getInt("CANTIDADPLANTAS"),
                    rs.getInt("IDLUGARPRODUCCION")
                );
                lotes.add(lote); 
            }
        }

    } catch (SQLException e) {
        System.err.println("Error al obtener lotes: " + e.getMessage());
    }

    return lotes;
}
    
    //Falta programar
    public boolean editarCapacidadLote(int numeroLote, int capacidad) {
    String sql = "UPDATE lote SET CAPACIDADDEPRODUCION = ? WHERE numerolote = ? AND fechaeliminacion IS NULL";

    try (Connection conn = ConexionProductor.getInstancia().getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        
        ps.setInt(1, capacidad);
        ps.setInt(2, numeroLote);

        int filas = ps.executeUpdate();
        return filas > 0; // true si se actualizó correctamente

    } catch (SQLException e) {
        System.err.println("Error al editar la capacidad de produccion lógicamente el lote: " + e.getMessage());
        return false;
    }
}
    
    //Falta programar
    public boolean editarCantidadLote(int numeroLote, int cantidadPlantas) {
    String sql = "UPDATE lote SET CANTIDADPLANTAS = ? WHERE numerolote = ? AND fechaeliminacion IS NULL";

    try (Connection conn = ConexionProductor.getInstancia().getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        
        ps.setInt(1, cantidadPlantas);
        ps.setInt(2, numeroLote);

        int filas = ps.executeUpdate();
        return filas > 0; // true si se actualizó correctamente

    } catch (SQLException e) {
        System.err.println("Error al editar la cantidad de plantas del lote: " + e.getMessage());
        return false;
    }
}
    public Lote obtenerLotePorNumero(int numeroLote) {
    String sql = """
        SELECT numerolote, area, fechasiembra, fechaeliminacion, CAPACIDADDEPRODUCION,
               idcultivo, cantidadplantas, idlugarproduccion
        FROM lote
        WHERE numerolote = ?
    """;

    try (Connection conn = Conexion.getInstancia().getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, numeroLote);

        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return new Lote(
                        rs.getInt("numerolote"),
                        rs.getInt("area"),
                        rs.getDate("fechasiembra"),
                        rs.getDate("fechaeliminacion"),
                        rs.getInt("CAPACIDADDEPRODUCION"),
                        rs.getInt("idcultivo"),
                        rs.getInt("cantidadplantas"),
                        rs.getInt("idlugarproduccion")
                );
            }
        }

    } catch (SQLException e) {
        System.err.println("❌ Error al obtener lote: " + e.getMessage());
    }
    return null;
}
}
