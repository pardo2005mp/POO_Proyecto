package ec.edu.utpl.labinventario.repository;

public class ResumenLaboratorio {
    private final String laboratorio;
    private final int cantidad;
    private final double costoMantenimiento;

    public ResumenLaboratorio(String laboratorio, int cantidad, double costoMantenimiento) {
        this.laboratorio = laboratorio;
        this.cantidad = cantidad;
        this.costoMantenimiento = costoMantenimiento;
    }

    public String getLaboratorio() {
        return laboratorio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getCostoMantenimiento() {
        return costoMantenimiento;
    }
}
