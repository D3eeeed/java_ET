package ayudantia.ejercicio.arriendos.ui;

import ayudantia.ejercicio.arriendos.config.Conexion;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * Programa de prueba: verifica que Java logra conectarse a MySQL
 * antes de construir el resto de la aplicación.
 */
public class TestConexion {
    public static void main(String[] args) {
        try (Connection conexion = Conexion.conectar()) {

            System.out.println("Conexión exitosa a MySQL");
            System.out.println("Base de datos: " + conexion.getCatalog());

        } catch (SQLException e) {
            System.err.println("No se pudo conectar a MySQL");
            e.printStackTrace();
        }
    }
}
