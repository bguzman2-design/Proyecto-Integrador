/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BaseDatos;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MunicipioDAO {
    public List<String> listarMunicipiosPorDepartamento(int idDepartamento) {
        List<String> municipios = new ArrayList<>();

        try (Connection con = Conexion.getInstancia().getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT Nombre FROM MUNICIPIO WHERE IdDepartamento = ?")) {

            ps.setInt(1, idDepartamento);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                municipios.add(rs.getString("Nombre"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return municipios;
    }
    public int obtenerIdMunicipioPorNombre(String nombre, int idDepartamento) {
        String sql = "SELECT IdMunicipio FROM MUNICIPIO WHERE Nombre = ? AND IdDepartamento = ?";
        try (Connection con = Conexion.getInstancia().getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nombre);
            ps.setInt(2, idDepartamento);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("IdMunicipio");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1; // no encontrado
    }
}

