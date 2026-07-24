package ec.edu.utpl.labinventario.model;

import java.time.LocalDate;

public class LicenciaSoftware extends Activo {
    private String proveedor;
    private int numeroUsuarios;

    public LicenciaSoftware(int id, String codigo, String nombre, String marca, String modelo,
            String laboratorio, EstadoActivo estado, LocalDate fechaAdquisicion,
            double valorCompra, String proveedor, int numeroUsuarios) {
        super(id, codigo, nombre, marca, modelo, laboratorio, estado, fechaAdquisicion, valorCompra);
        this.proveedor = proveedor;
        this.numeroUsuarios = numeroUsuarios;
    }

    @Override
    public String getTipo() {
        return "LicenciaSoftware";
    }

    @Override
    public double calcularCostoMantenimiento() {
        return getValorCompra() * 0.12 + numeroUsuarios * 2.00;
    }

    @Override
    public String getDetalle1() {
        return proveedor;
    }

    @Override
    public String getDetalle2() {
        return String.valueOf(numeroUsuarios);
    }

    public String getProveedor() {
        return proveedor;
    }

    public int getNumeroUsuarios() {
        return numeroUsuarios;
    }
}
