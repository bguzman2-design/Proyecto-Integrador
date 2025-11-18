/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BaseDatos;

import Logica.Cultivo;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CultivoDao {

    public List<Cultivo> obtenerCultivos() {
        List<Cultivo> lista = new ArrayList<>();
        String sql = "SELECT idcultivo, nombrecomun, nombrecientifico, tipocicloproduccion FROM cultivo";

        try (Connection conn = Conexion.getInstancia().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Cultivo cultivo = new Cultivo(
                    rs.getInt("idcultivo"),
                    rs.getString("nombrecomun"),
                    rs.getString("nombrecientifico"),
                    rs.getString("tipocicloproduccion")
                );
                lista.add(cultivo);
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener cultivos: " + e.getMessage());
        }

        return lista;
    }
}

