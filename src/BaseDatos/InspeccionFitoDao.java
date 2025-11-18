/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BaseDatos;

import Logica.InspeccionFito;
import java.sql.Date;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class InspeccionFitoDao {

    public boolean insertarInspeccion(InspeccionFito inspeccion) {
        String sql = """
            INSERT INTO inspeccionfitosanitaria
            (idinspeccion, estadofenologico, plantasinfectadas, porcentajeinfestacion, tarjetaprofesionalasis, numerolote,fecha)
            VALUES ((SELECT NVL(MAX(idinspeccion),0)+1 FROM inspeccionfitosanitaria), ?, ?, ?, ?, ?,?)
        """;


        try (Connection conn = ConexionAsistente.getInstancia().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, inspeccion.getEstadoFenologico());
            ps.setInt(2, inspeccion.getPlantasInfestadas());
            ps.setFloat(3, inspeccion.getPorcentajeInfestacion());
            ps.setInt(4, inspeccion.getTarjetaAsistente());
            ps.setInt(5, inspeccion.getNumeroLote());
            ps.setDate(6, new Date(inspeccion.getFecha().getTime()));

            int filas = ps.executeUpdate();
            return filas > 0;

        } catch (SQLException e) {
            System.err.println("❌ Error al insertar inspección: " + e);
            return false;
        }
    }
    
    public List<InspeccionFito> listarInspeccionesPorLote(int numeroLote) {
        String sql = """
            SELECT idinspeccion, estadofenologico, plantasinfectadas,
                   porcentajeinfestacion, tarjetaprofesionalasis,
                   numerolote, fecha
            FROM inspeccionfitosanitaria
            WHERE numerolote = ?
            ORDER BY fecha DESC
        """;

        List<InspeccionFito> lista = new ArrayList<>();

        try (Connection conn = ConexionAsistente.getInstancia().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, numeroLote);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                java.util.Date fechaUtil = new java.util.Date(rs.getDate("fecha").getTime());

                InspeccionFito inspeccion = new InspeccionFito(
                    rs.getInt("idinspeccion"),
                    rs.getString("estadofenologico"),
                    rs.getInt("plantasinfectadas"),
                    rs.getFloat("porcentajeinfestacion"),
                    rs.getInt("tarjetaprofesionalasis"),
                    rs.getInt("numerolote"),
                    fechaUtil
                );

                lista.add(inspeccion);
            }

        } catch (SQLException e) {
            System.err.println(" Error listando inspecciones por lote: " + e.getMessage());
        }

        return lista;
    } 
}

