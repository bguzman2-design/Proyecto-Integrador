/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BaseDatos;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DepartamentoDAO {
    public List<String> listarDepartamentos() {
        List<String> departamentos = new ArrayList<>();

        try (Connection con = Conexion.getInstancia().getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT Nombre FROM DEPARTAMENTO")) {

            while (rs.next()) {
                departamentos.add(rs.getString("Nombre"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return departamentos;
    }

    public int obtenerIdDepartamentoPorNombre(String nombre) {
        try (Connection con = Conexion.getInstancia().getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT IdDepartamento FROM DEPARTAMENTO WHERE Nombre = ?")) {
            
            ps.setString(1, nombre);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("IdDepartamento");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1; // si no lo encuentra
    }
}
