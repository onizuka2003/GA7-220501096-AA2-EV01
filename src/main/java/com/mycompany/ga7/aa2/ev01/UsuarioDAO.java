package com.mycompany.ga7.aa2.ev01;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class UsuarioDAO {

    public void insertarUsuario(String nombre) {
        String sql = "INSERT INTO usuarios(nombre) VALUES (?)";

        try {
            Connection con = conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, nombre);
            ps.executeUpdate();

            System.out.println("Usuario insertado");

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error al insertar: " + e.getMessage());
        }
    }

    public void consultarUsuarios() {
        String sql = "SELECT * FROM usuarios";

        try {
            Connection con = conexion.conectar();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                System.out.println(rs.getInt("id") + " - " + rs.getString("nombre"));
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error al consultar: " + e.getMessage());
        }
    }

    public void actualizarUsuario(int id, String nuevoNombre) {
        String sql = "UPDATE usuarios SET nombre = ? WHERE id = ?";

        try {
            Connection con = conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, nuevoNombre);
            ps.setInt(2, id);
            ps.executeUpdate();

            System.out.println("Usuario actualizado");

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error al actualizar: " + e.getMessage());
        }
    }

    public void eliminarUsuario(int id) {
        String sql = "DELETE FROM usuarios WHERE id = ?";

        try {
            Connection con = conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Usuario eliminado");

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error al eliminar: " + e.getMessage());
        }
    }
}