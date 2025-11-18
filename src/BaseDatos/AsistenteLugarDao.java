/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BaseDatos;
import Logica.AsistenteTecnico;
import Logica.LugarDeProduccion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AsistenteLugarDao {
    public boolean asignarAsistenteALugar(int idLugar, int tarjetaAsistente) {
        String sqlInsert = "INSERT INTO lugar_asistente (idlugarproduccion, tarjetaprofesionalasistente) VALUES (?, ?)";

        try (Connection conn = Conexion.getInstancia().getConnection()) {

            // Validar que el lugar exista
            if (!existeLugar(conn, idLugar)) {
                System.out.println("❌ El lugar de producción no existe.");
                return false;
            }

            // Validar que el asistente exista
            if (!existeAsistente(conn, tarjetaAsistente)) {
                System.out.println("❌ El asistente técnico no existe.");
                return false;
            }

            // Validar que no exista ya la relación
            if (existeRelacion(conn, idLugar, tarjetaAsistente)) {
                System.out.println("⚠️ Ya existe esta asignación entre lugar y asistente.");
                return false;
            }

            // Insertar el registro
            try (PreparedStatement ps = conn.prepareStatement(sqlInsert)) {
                ps.setInt(1, idLugar);
                ps.setInt(2, tarjetaAsistente);
                int filas = ps.executeUpdate();
                return filas > 0; // true si se insertó correctamente
            }

        } catch (SQLException e) {
            System.err.println("❌ Error al asignar asistente: " + e.getMessage());
            return false;
        }
    }

    // --- Métodos auxiliares ---

    private boolean existeLugar(Connection conn, int idLugar) throws SQLException {
        String sql = "SELECT COUNT(*) FROM lugar_produccion WHERE idlugarproduccion = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idLugar);
            ResultSet rs = ps.executeQuery();
            rs.next();
            return rs.getInt(1) > 0;
        }
    }

    private boolean existeAsistente(Connection conn, int tarjeta) throws SQLException {
        String sql = "SELECT COUNT(*) FROM asistentetecnico WHERE numerotarjetaprofesional = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, tarjeta);
            ResultSet rs = ps.executeQuery();
            rs.next();
            return rs.getInt(1) > 0;
        }
    }

    private boolean existeRelacion(Connection conn, int idLugar, int tarjeta) throws SQLException {
        String sql = "SELECT COUNT(*) FROM lugar_asistente WHERE idlugarproduccion = ? AND tarjetaprofesionalasistente = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idLugar);
            ps.setInt(2, tarjeta);
            ResultSet rs = ps.executeQuery();
            rs.next();
            return rs.getInt(1) > 0;
        }
    }
    
    public List<AsistenteTecnico> obtenerAsistentesPorLugar(int idLugar) {
    List<AsistenteTecnico> asistentes = new ArrayList<>();

    String sql = """
        SELECT a.numerotarjetaprofesional, a.nit, a.nombre, a.apellido,
               a.telefono, a.correo, a.clave, a.direccion, a.estado
        FROM lugar_asistente la
        JOIN asistentetecnico a 
            ON la.tarjetaprofesionalasistente = a.numerotarjetaprofesional
        WHERE la.idlugarproduccion = ?
    """;

    try (Connection conn = Conexion.getInstancia().getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, idLugar);
        try (ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                AsistenteTecnico asistente = new AsistenteTecnico(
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
                asistentes.add(asistente);
            }
        }

    } catch (SQLException e) {
        System.err.println("❌ Error al obtener asistentes por lugar: " + e.getMessage());
    }

    return asistentes;
}
    
    public List<LugarDeProduccion> obtenerLugaresPorAsistente(int numeroTarjetaProfesional) {
    List<LugarDeProduccion> lugares = new ArrayList<>();
    String sql = """
        SELECT 
            l.IDLUGARPRODUCCION, l.NOMBRE, l.IDMUNICIPIO, d.NOMBRE AS NOMBRE_DEPARTAMENTO, m.NOMBRE AS NOMBRE_MUNICIPIO, NITPRODUCTOR
        FROM LUGAR_PRODUCCION l
        JOIN MUNICIPIO m ON l.IDMUNICIPIO = m.IDMUNICIPIO
        JOIN DEPARTAMENTO d ON m.IDDEPARTAMENTO = d.IDDEPARTAMENTO JOIN lugar_asistente lg ON l.idlugarproduccion=lg.idlugarproduccion
        WHERE lg.tarjetaprofesionalasistente = ?
        """;

    try (Connection conn = Conexion.getInstancia().getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, numeroTarjetaProfesional); // Pasamos la tarjeta como parametro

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

}

