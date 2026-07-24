package ec.edu.utpl.labinventario.service;

import ec.edu.utpl.labinventario.model.Activo;
import ec.edu.utpl.labinventario.model.EstadoActivo;
import ec.edu.utpl.labinventario.model.Hardware;
import ec.edu.utpl.labinventario.repository.ActivoComandoRepository;
import ec.edu.utpl.labinventario.repository.ActivoConsultaRepository;
import ec.edu.utpl.labinventario.repository.ReporteRepository;
import ec.edu.utpl.labinventario.repository.ResumenTipo;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ActivoServiceTest {
    @Test
    void registraActivoValido() throws SQLException {
        RepositorioMemoria repository = new RepositorioMemoria();
        ActivoService service = new ActivoService(repository, repository, repository, new MantenimientoService());
        Activo activo = crearActivo("HW-200", 500);
        service.registrar(activo);
        assertEquals(1, service.listar().size());
    }

    @Test
    void rechazaValorNegativo() {
        RepositorioMemoria repository = new RepositorioMemoria();
        ActivoService service = new ActivoService(repository, repository, repository, new MantenimientoService());
        Activo activo = crearActivo("HW-201", -1);
        assertThrows(ValidacionException.class, () -> service.registrar(activo));
    }

    private Activo crearActivo(String codigo, double valor) {
        return new Hardware(0, codigo, "Computador", "Dell", "7090", "Lab 1",
                EstadoActivo.OPERATIVO, LocalDate.of(2025, 1, 10), valor, "Intel i7", 16);
    }

    private static class RepositorioMemoria implements ActivoConsultaRepository, ActivoComandoRepository, ReporteRepository {
        private final List<Activo> datos = new ArrayList<>();

        @Override
        public List<Activo> listar() {
            return new ArrayList<>(datos);
        }

        @Override
        public Optional<Activo> buscarPorId(int id) {
            return datos.stream().filter(a -> a.getId() == id).findFirst();
        }

        @Override
        public List<Activo> buscar(String texto) {
            return listar();
        }

        @Override
        public Activo guardar(Activo activo) {
            activo.setId(datos.size() + 1);
            datos.add(activo);
            return activo;
        }

        @Override
        public void actualizar(Activo activo) {
        }

        @Override
        public void eliminar(int id) {
            datos.removeIf(a -> a.getId() == id);
        }

        @Override
        public List<ResumenTipo> resumenPorTipo() {
            return List.of();
        }
    }
}
