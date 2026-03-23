/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.ga7.aa2.ev01;

public class GA7220501096AA2EV01 {

    public static void main(String[] args) {
        UsuarioDAO dao = new UsuarioDAO();

        dao.insertarUsuario("Alejandro");
        dao.consultarUsuarios();

        dao.actualizarUsuario(2, "Alejandro Vanegas");
        dao.consultarUsuarios();

        dao.eliminarUsuario(2);
        dao.consultarUsuarios();
    }
}