package ec.edu.utpl.labinventario;

import ec.edu.utpl.labinventario.model.Activo;
import ec.edu.utpl.labinventario.model.EstadoActivo;
import ec.edu.utpl.labinventario.model.Hardware;
import ec.edu.utpl.labinventario.model.LicenciaSoftware;
import ec.edu.utpl.labinventario.model.Periferico;
import ec.edu.utpl.labinventario.repository.sqlite.ConexionSQLite;
import ec.edu.utpl.labinventario.repository.sqlite.InicializadorBaseDatos;
import ec.edu.utpl.labinventario.repository.sqlite.SQLiteActivoRepository;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;

public class PruebasUnitarias {
    private static int aprobadas;
    private static int fallidas;

    public static void main(String[] args) throws Exception {
        probar("Mantenimiento de Hardware", () -> {
            Activo activo = new Hardware(0, "HW-T1", "PC", "Dell", "7090", "Lab",
                    EstadoActivo.OPERATIVO, LocalDate.of(2025, 1, 1), 1000, "Intel i7", 16);
            verificarCercano(88.0, activo.calcularCostoMantenimiento());
        });
        probar("Mantenimiento de Periferico", () -> {
            Activo activo = new Periferico(0, "PF-T1", "Monitor", "LG", "24MP", "Lab",
                    EstadoActivo.OPERATIVO, LocalDate.of(2025, 1, 1), 200, "Monitor", "HDMI");
            verificarCercano(10.0, activo.calcularCostoMantenimiento());
        });
        probar("Mantenimiento de Licencia", () -> {
            Activo activo = new LicenciaSoftware(0, "LS-T1", "IDE", "JetBrains", "Ultimate", "Lab",
                    EstadoActivo.OPERATIVO, LocalDate.of(2025, 1, 1), 500, "JetBrains", 20);
            verificarCercano(100.0, activo.calcularCostoMantenimiento());
        });
        probar("CRUD SQLite", () -> {
            Path archivo = Files.createTempFile("lab-inventario", ".db");
            ConexionSQLite conexion = new ConexionSQLite(archivo.toString());
            new InicializadorBaseDatos(conexion).inicializar();
            SQLiteActivoRepository repository = new SQLiteActivoRepository(conexion);
            int inicial = repository.listar().size();
            Activo activo = new Periferico(0, "PF-T2", "Mouse", "Logitech", "M90", "Lab Test",
                    EstadoActivo.OPERATIVO, LocalDate.of(2026, 1, 1), 15, "Mouse", "USB");
            repository.guardar(activo);
            verificar(repository.buscarPorId(activo.getId()).isPresent());
            repository.eliminar(activo.getId());
            verificar(repository.listar().size() == inicial);
            Files.deleteIfExists(archivo);
        });
        probar("Polimorfismo", () -> {
            Activo[] activos = {
                new Hardware(0, "A", "A", "A", "A", "Lab", EstadoActivo.OPERATIVO, LocalDate.now(), 1000, "CPU", 16),
                new Periferico(0, "B", "B", "B", "B", "Lab", EstadoActivo.OPERATIVO, LocalDate.now(), 200, "Monitor", "HDMI"),
                new LicenciaSoftware(0, "C", "C", "C", "C", "Lab", EstadoActivo.OPERATIVO, LocalDate.now(), 500, "Proveedor", 20)
            };
            double total = 0;
            for (Activo activo : activos) {
                total += activo.calcularCostoMantenimiento();
            }
            verificarCercano(198.0, total);
        });

        System.out.println();
        System.out.println("==============================================");
        System.out.println("PRUEBAS APROBADAS: " + aprobadas);
        System.out.println("PRUEBAS FALLIDAS: " + fallidas);
        System.out.println("RESULTADO: " + (fallidas == 0 ? "TODAS LAS PRUEBAS PASARON" : "EXISTEN PRUEBAS FALLIDAS"));
        System.out.println("==============================================");
        if (fallidas > 0) {
            System.exit(1);
        }
    }

    private static void probar(String nombre, Prueba prueba) {
        try {
            prueba.ejecutar();
            aprobadas++;
            System.out.println("[OK] " + nombre);
        } catch (Exception e) {
            fallidas++;
            System.out.println("[ERROR] " + nombre + ": " + e.getMessage());
        }
    }

    private static void verificar(boolean condicion) {
        if (!condicion) {
            throw new IllegalStateException("La condicion esperada no se cumplio");
        }
    }

    private static void verificarCercano(double esperado, double obtenido) {
        if (Math.abs(esperado - obtenido) > 0.001) {
            throw new IllegalStateException("Esperado " + esperado + " pero se obtuvo " + obtenido);
        }
    }

    private interface Prueba {
        void ejecutar() throws Exception;
    }
}
