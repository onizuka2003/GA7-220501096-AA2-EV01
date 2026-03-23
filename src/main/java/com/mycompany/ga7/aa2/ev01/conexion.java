package com.mycompany.ga7.aa2.ev01;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conexion {

    public static Connection conectar() {
        Connection con = null;

        try {
            String url = "jdbc:mysql://localhost:3306/usuariosdb";
            String usuario = "root";
            String clave = "";

            con = DriverManager.getConnection(url, usuario, clave);
            System.out.println("Conexión exitosa");

        } catch (SQLException e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }

        return con;
    }
}