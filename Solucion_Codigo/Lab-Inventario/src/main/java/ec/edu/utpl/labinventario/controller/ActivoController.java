package ec.edu.utpl.labinventario.controller;

import ec.edu.utpl.labinventario.model.Activo;
import ec.edu.utpl.labinventario.repository.ResumenLaboratorio;
import ec.edu.utpl.labinventario.repository.ResumenTipo;
import ec.edu.utpl.labinventario.service.ActivoService;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class ActivoController {
    private final ActivoService service;

    public ActivoController(ActivoService service) {
        this.service = service;
    }

    public List<Activo> listar() throws SQLException {
        return service.listar();
    }

    public List<Activo> buscar(String texto) throws SQLException {
        return service.buscar(texto);
    }

    public Optional<Activo> buscarPorId(int id) throws SQLException {
        return service.buscarPorId(id);
    }

    public void guardar(Activo activo) throws SQLException {
        if (activo.getId() == 0) {
            service.registrar(activo);
        } else {
            service.actualizar(activo);
        }
    }

    public void eliminar(int id) throws SQLException {
        service.eliminar(id);
    }

    public double costoMantenimiento(Activo activo) {
        return service.calcularMantenimiento(activo);
    }

    public List<ResumenTipo> reportePorTipo() throws SQLException {
        return service.reportePorTipo();
    }

    public List<ResumenLaboratorio> reportePorLaboratorio() throws SQLException {
        return service.reportePorLaboratorio();
    }
}
