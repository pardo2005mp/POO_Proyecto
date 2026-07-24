package ec.edu.utpl.labinventario.service;

import ec.edu.utpl.labinventario.model.Activo;
import ec.edu.utpl.labinventario.repository.ResumenLaboratorio;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class MantenimientoService {
    public double calcularCosto(Activo activo) {
        return activo.calcularCostoMantenimiento();
    }

    public double calcularCostoTotal(List<Activo> activos) {
        double total = 0;
        for (Activo activo : activos) {
            total += activo.calcularCostoMantenimiento();
        }
        return total;
    }

    public List<ResumenLaboratorio> resumirPorLaboratorio(List<Activo> activos) {
        Map<String, Integer> cantidades = new LinkedHashMap<>();
        Map<String, Double> costos = new LinkedHashMap<>();

        for (Activo activo : activos) {
            String laboratorio = activo.getLaboratorio();
            cantidades.put(laboratorio, cantidades.getOrDefault(laboratorio, 0) + 1);
            costos.put(laboratorio, costos.getOrDefault(laboratorio, 0.0) + activo.calcularCostoMantenimiento());
        }

        List<ResumenLaboratorio> resumen = new ArrayList<>();
        for (String laboratorio : cantidades.keySet()) {
            resumen.add(new ResumenLaboratorio(laboratorio, cantidades.get(laboratorio), costos.get(laboratorio)));
        }
        return resumen;
    }
}
