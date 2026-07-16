package ec.edu.utpl.labinventario.repository;

import ec.edu.utpl.labinventario.model.Activo;
import ec.edu.utpl.labinventario.model.EstadoActivo;
import ec.edu.utpl.labinventario.model.Periferico;
import ec.edu.utpl.labinventario.repository.sqlite.ConexionSQLite;
import ec.edu.utpl.labinventario.repository.sqlite.InicializadorBaseDatos;
import ec.edu.utpl.labinventario.repository.sqlite.SQLiteActivoRepository;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SQLiteActivoRepositoryTest {
    @Test
    void guardaBuscaYEliminaActivo() throws Exception {
        Path archivo = Files.createTempFile("lab-inventario-test", ".db");
        ConexionSQLite conexion = new ConexionSQLite(archivo.toString());
        new InicializadorBaseDatos(conexion).inicializar();
        SQLiteActivoRepository repository = new SQLiteActivoRepository(conexion);
        int inicial = repository.listar().size();
        Activo activo = new Periferico(0, "PF-999", "Mouse", "Logitech", "M90", "Lab Test",
                EstadoActivo.OPERATIVO, LocalDate.of(2026, 1, 1), 15, "Mouse", "USB");
        repository.guardar(activo);
        assertTrue(repository.buscarPorId(activo.getId()).isPresent());
        repository.eliminar(activo.getId());
        assertEquals(inicial, repository.listar().size());
        Files.deleteIfExists(archivo);
    }
}
