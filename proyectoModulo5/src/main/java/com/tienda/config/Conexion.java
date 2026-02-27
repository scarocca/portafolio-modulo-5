package com.tienda.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
	 // Estas son las "Variables de Configuración"
    // Al ser 'final', no pueden cambiar durante la ejecución
    private static final String DRIVER = "org.postgresql.Driver";
 // Cambia solo la línea de la URL en tu archivo Conexion.java
    private static final String URL = "jdbc:postgresql://localhost:5432/tienda_nueva_db";
    private static final String USER = "postgres";
    private static final String PASS = "1234";

    private static Connection conexion = null;

    private Conexion() { }

    public static Connection getConexion() throws SQLException {
        try {
            if (conexion == null || conexion.isClosed()) {
                // Usamos las constantes aquí
                Class.forName(DRIVER);
                conexion = DriverManager.getConnection(URL, USER, PASS);
            }
        } catch (ClassNotFoundException e) {
            throw new SQLException("Error al cargar el driver: " + e.getMessage());
        }
        return conexion;
    }
}