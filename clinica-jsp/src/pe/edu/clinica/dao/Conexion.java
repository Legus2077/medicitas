package pe.edu.clinica.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** Conexión única a la base de datos de XAMPP (MariaDB). */
public final class Conexion {

    private static final String URL =
            "jdbc:mariadb://localhost:3306/clinica?useUnicode=true&characterEncoding=UTF-8";
    private static final String USUARIO = "root";
    private static final String CLAVE = "";

    static {
        try {
            Class.forName("org.mariadb.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new ExceptionInInitializerError("Falta el driver de MariaDB en WEB-INF/lib");
        }
    }

    private Conexion() { }

    public static Connection get() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }
}
