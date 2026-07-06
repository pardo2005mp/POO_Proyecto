package ec.edu.utpl.labinventario.repository.sqlite;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionSQLite {
    private final String url;

    public ConexionSQLite(String rutaBase) {
        this.url = "jdbc:sqlite:" + rutaBase;
    }

    public Connection conectar() throws SQLException {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            throw new SQLException("No se encontro el controlador SQLite", e);
        }
        return DriverManager.getConnection(url);
    }
}
