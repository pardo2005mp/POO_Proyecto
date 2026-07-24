package ec.edu.utpl.labinventario.repository.sqlite;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class InicializadorBaseDatos {
    private final ConexionSQLite conexion;

    public InicializadorBaseDatos(ConexionSQLite conexion) {
        this.conexion = conexion;
    }

    public void inicializar() throws SQLException {
        crearTabla();
        insertarDatosIniciales();
    }

    private void crearTabla() throws SQLException {
        String sql = "create table if not exists activos ("
                + "id integer primary key autoincrement,"
                + "tipo text not null,"
                + "codigo text not null unique,"
                + "nombre text not null,"
                + "marca text not null,"
                + "modelo text not null,"
                + "laboratorio text not null,"
                + "estado text not null,"
                + "fecha_adquisicion text not null,"
                + "valor_compra real not null,"
                + "detalle1 text not null,"
                + "detalle2 text not null)";
        try (Connection cn = conexion.conectar(); Statement st = cn.createStatement()) {
            st.execute(sql);
        }
    }

    private void insertarDatosIniciales() throws SQLException {
        String consulta = "select count(*) from activos";
        try (Connection cn = conexion.conectar(); Statement st = cn.createStatement(); ResultSet rs = st.executeQuery(consulta)) {
            if (rs.next() && rs.getInt(1) > 0) {
                return;
            }
        }

        String sql = "insert into activos(tipo,codigo,nombre,marca,modelo,laboratorio,estado,fecha_adquisicion,valor_compra,detalle1,detalle2) values(?,?,?,?,?,?,?,?,?,?,?)";
        Object[][] datos = {
            {"Hardware", "HW-001", "Computador de escritorio", "Dell", "OptiPlex 7090", "Laboratorio 1", "OPERATIVO", "2025-03-15", 1250.00, "Intel Core i7", "32"},
            {"Hardware", "HW-002", "Servidor de practicas", "Lenovo", "ThinkSystem ST50", "Laboratorio de Redes", "EN_MANTENIMIENTO", "2024-11-20", 2100.00, "Intel Xeon E-2334", "64"},
            {"Periferico", "PF-001", "Monitor", "LG", "24MP400", "Laboratorio 1", "OPERATIVO", "2025-02-10", 185.00, "Monitor", "HDMI"},
            {"Periferico", "PF-002", "Teclado mecanico", "Logitech", "G413", "Laboratorio 2", "OPERATIVO", "2025-01-18", 89.90, "Teclado", "USB"},
            {"LicenciaSoftware", "LS-001", "Licencia IntelliJ IDEA", "JetBrains", "Ultimate", "Laboratorio 2", "OPERATIVO", "2025-04-01", 599.00, "JetBrains", "25"},
            {"LicenciaSoftware", "LS-002", "Licencia MATLAB", "MathWorks", "Campus", "Laboratorio de Redes", "OPERATIVO", "2025-05-12", 1800.00, "MathWorks", "40"}
        };

        try (Connection cn = conexion.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {
            for (Object[] fila : datos) {
                for (int i = 0; i < fila.length; i++) {
                    ps.setObject(i + 1, fila[i]);
                }
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }
}
