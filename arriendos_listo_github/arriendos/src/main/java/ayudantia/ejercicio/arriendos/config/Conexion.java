package ayudantia.ejercicio.arriendos.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Entrega conexiones a la base de datos arriendos_db.
 * Configuración por defecto de XAMPP: usuario root sin clave, puerto 3306.
 */
public class Conexion {

    private static final String URL =
            "jdbc:mysql://localhost:3306/arriendos_db";

    private static final String USUARIO = "root";
    private static final String CLAVE = "";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }
}
