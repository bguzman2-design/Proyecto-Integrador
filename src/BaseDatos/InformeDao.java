/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BaseDatos;

import Logica.InfestacionTrimestralDTO;
import Logica.InformeFitosanitarioDTO;
import Logica.InformeProductividad;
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
public class InformeDao {
    public List<InformeProductividad> obtenerInformeProductividad(String municipio) {

    String sql = """
        SELECT 
          lp.nombre AS lugar_produccion,
          COUNT(DISTINCT l.numerolote) AS cantidad_lotes,
          NVL(SUM(l.area),0) AS area_total,
          NVL(SUM(l.cantidadplantas),0) AS total_plantas,
          NVL(SUM(l.capacidaddeproducion),0) AS capacidad_total_produccion
        FROM lugar_produccion lp
        JOIN municipio m ON lp.idmunicipio = m.idmunicipio
        LEFT JOIN lote l ON l.idlugarproduccion = lp.idlugarproduccion
        WHERE UPPER(m.nombre) = UPPER(?)
        GROUP BY lp.nombre
        ORDER BY lp.nombre
    """;

    List<InformeProductividad> lista = new ArrayList<>();

    try (Connection conn = Conexion.getInstancia().getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, municipio);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            InformeProductividad info = new InformeProductividad(
                rs.getString("lugar_produccion"),
                rs.getInt("cantidad_lotes"),
                rs.getInt("area_total"),
                rs.getInt("total_plantas"),
                rs.getInt("capacidad_total_produccion")
            );
            lista.add(info);
        }

    } catch (SQLException e) {
        System.err.println("❌ Error informe productividad: " + e.getMessage());
    }

    return lista;
}
    public List<InfestacionTrimestralDTO> listarInfestacionTrimestral() {

        List<InfestacionTrimestralDTO> lista = new ArrayList<>();

        String sql = """
            SELECT 
                c.nombrecomun AS cultivo,
                COUNT(DISTINCT l.numerolote) AS cantidad_lotes,
                SUM(l.cantidadplantas) AS total_plantas,
                NVL(SUM(i.plantasinfectadas), 0) AS plantas_infestadas_trimestre,
                ROUND(
                    (NVL(SUM(i.plantasinfectadas), 0) / SUM(l.cantidadplantas)) * 100,
                    2
                ) AS porcentaje_infestacion
            FROM cultivo c
            JOIN lote l
                ON c.idcultivo = l.idcultivo
            LEFT JOIN inspeccionfitosanitaria i
                ON i.numerolote = l.numerolote
                AND i.fecha >= ADD_MONTHS(TRUNC(SYSDATE, 'YYYY'), 
                        FLOOR((EXTRACT(MONTH FROM SYSDATE)-1)/3)*3)
                AND i.fecha < ADD_MONTHS(
                        ADD_MONTHS(TRUNC(SYSDATE, 'YYYY'), 
                            FLOOR((EXTRACT(MONTH FROM SYSDATE)-1)/3)*3),
                        3)
            GROUP BY c.nombrecomun
            ORDER BY c.nombrecomun
        """;

        try (Connection conn = Conexion.getInstancia().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new InfestacionTrimestralDTO(
                    rs.getString("cultivo"),
                    rs.getInt("cantidad_lotes"),
                    rs.getInt("total_plantas"),
                    rs.getInt("plantas_infestadas_trimestre"),
                    rs.getFloat("porcentaje_infestacion")
                ));
            }

        } catch (Exception e) {
            System.out.println("Error en listarInfestacionTrimestral(): " + e.getMessage());
        }

        return lista;
    }
    public List<InformeFitosanitarioDTO> obtenerInformeFitosanitario(int numeroLote) {
    List<InformeFitosanitarioDTO> lista = new ArrayList<>();
    String sql = """
        SELECT 
            l.NUMEROLOTE,
            c.NOMBRECOMUN AS ESPECIE_VEGETAL,
            l.AREA,
            l.CANTIDADPLANTAS,
            i.IDINSPECCION,
            i.ESTADOFENOLOGICO,
            p.NOMBRECOMUN AS PLAGA,
            i.PLANTASINFECTADAS,
            i.PORCENTAJEINFESTACION,
            i.FECHA AS FECHA_INSPECCION,
            a.NOMBRE || ' ' || a.APELLIDO AS ASISTENTE
        FROM lote l
        JOIN cultivo c ON l.IDCULTIVO = c.IDCULTIVO
        JOIN inspeccionfitosanitaria i ON i.NUMEROLOTE = l.NUMEROLOTE
        LEFT JOIN cultivoplaga cp ON cp.IDCULTIVO = c.IDCULTIVO
        LEFT JOIN plaga p ON p.NUMEROREGISTRO = cp.NUMEROREGISTROPLAGA
        JOIN asistentetecnico a ON a.NUMEROTARJETAPROFESIONAL = i.TARJETAPROFESIONALASIS
        WHERE l.NUMEROLOTE = ?
          AND i.FECHA = (
                SELECT MAX(FECHA)
                FROM inspeccionfitosanitaria
                WHERE NUMEROLOTE = l.NUMEROLOTE
            )
        ORDER BY p.NOMBRECOMUN
        """;

    try (PreparedStatement ps = Conexion.getInstancia().getConnection().prepareStatement(sql)) {
        ps.setInt(1, numeroLote);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            lista.add(new InformeFitosanitarioDTO(
                rs.getInt("NUMEROLOTE"),
                rs.getString("ESPECIE_VEGETAL"),
                rs.getDouble("AREA"),
                rs.getInt("CANTIDADPLANTAS"),
                rs.getInt("IDINSPECCION"),
                rs.getString("ESTADOFENOLOGICO"),
                rs.getString("PLAGA"),
                rs.getInt("PLANTASINFECTADAS"),
                rs.getDouble("PORCENTAJEINFESTACION"),
                rs.getDate("FECHA_INSPECCION"),
                rs.getString("ASISTENTE")
            ));
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
    return lista;
}

}


