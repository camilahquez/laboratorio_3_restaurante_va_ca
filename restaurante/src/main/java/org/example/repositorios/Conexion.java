package org.example.repositorios;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

@Component
public class Conexion {

    private static String url;
    private static String usuario;
    private static String contrasena;

    public Conexion(
            @Value("${spring.datasource.url}") String url,
            @Value("${spring.datasource.username}") String usuario,
            @Value("${spring.datasource.password}") String contrasena) {

        Conexion.url = url;
        Conexion.usuario = usuario;
        Conexion.contrasena = contrasena;
    }

    public static Connection getConexion() throws SQLException {
        return DriverManager.getConnection(url, usuario, contrasena);
    }
}