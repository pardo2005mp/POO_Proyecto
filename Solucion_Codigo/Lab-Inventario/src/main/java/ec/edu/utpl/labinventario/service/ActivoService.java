package ec.edu.utpl.labinventario.service;

import ec.edu.utpl.labinventario.model.Activo;
import ec.edu.utpl.labinventario.repository.ActivoComandoRepository;
import ec.edu.utpl.labinventario.repository.ActivoConsultaRepository;
import ec.edu.utpl.labinventario.repository.ReporteRepository;
import ec.edu.utpl.labinventario.repository.ResumenLaboratorio;
import ec.edu.utpl.labinventario.repository.ResumenTipo;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class ActivoService {
    private final ActivoConsultaRepository consultaRepository;
    private final ActivoComandoRepository comandoRepository;
    private final ReporteRepository reporteRepository;
    private final MantenimientoService mantenimientoService;

    public ActivoService(ActivoConsultaRepository consultaRepository,
            ActivoComandoRepository comandoRepository,
            ReporteRepository reporteRepository,
            MantenimientoService mantenimientoService) {
        this.consultaRepository = consultaRepository;
        this.comandoRepository = comandoRepository;
        this.reporteRepository = reporteRepository;
        this.mantenimientoService = mantenimientoService;
    }

    public List<Activo> listar() throws SQLException {
        return consultaRepository.listar();
    }

    public List<Activo> buscar(String texto) throws SQLException {
        if (texto == null || texto.isBlank()) {
            return listar();
        }
        return consultaRepository.buscar(texto.trim());
    }

    public Optional<Activo> buscarPorId(int id) throws SQLException {
        return consultaRepository.buscarPorId(id);
    }

    public Activo registrar(Activo activo) throws SQLException {
        validar(activo);
        return comandoRepository.guardar(activo);
    }

    public void actualizar(Activo activo) throws SQLException {
        validar(activo);
        if (activo.getId() <= 0) {
            throw new ValidacionException("El activo no tiene un id valido");
        }
        comandoRepository.actualizar(activo);
    }

    public void eliminar(int id) throws SQLException {
        if (id <= 0) {
            throw new ValidacionException("Seleccione un activo valido");
        }
        comandoRepository.eliminar(id);
    }

    public double calcularMantenimiento(Activo activo) {
        return mantenimientoService.calcularCosto(activo);
    }

    public List<ResumenTipo> reportePorTipo() throws SQLException {
        return reporteRepository.resumenPorTipo();
    }

    public List<ResumenLaboratorio> reportePorLaboratorio() throws SQLException {
        return mantenimientoService.resumirPorLaboratorio(consultaRepository.listar());
    }

    private void validar(Activo activo) {
        if (activo == null) {
            throw new ValidacionException("El activo es obligatorio");
        }
        if (activo.getCodigo() == null || activo.getCodigo().isBlank()) {
            throw new ValidacionException("El codigo es obligatorio");
        }
        if (activo.getNombre() == null || activo.getNombre().isBlank()) {
            throw new ValidacionException("El nombre es obligatorio");
        }
        if (activo.getMarca() == null || activo.getMarca().isBlank()) {
            throw new ValidacionException("La marca es obligatoria");
        }
        if (activo.getLaboratorio() == null || activo.getLaboratorio().isBlank()) {
            throw new ValidacionException("El laboratorio es obligatorio");
        }
        if (activo.getFechaAdquisicion() == null) {
            throw new ValidacionException("La fecha es obligatoria");
        }
        if (activo.getValorCompra() < 0) {
            throw new ValidacionException("El valor de compra no puede ser negativo");
        }
    }
}
