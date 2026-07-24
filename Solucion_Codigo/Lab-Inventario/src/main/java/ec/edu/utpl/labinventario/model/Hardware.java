package ec.edu.utpl.labinventario.model;

import java.time.LocalDate;

public class Hardware extends Activo {
    private String procesador;
    private int memoriaGb;

    public Hardware(int id, String codigo, String nombre, String marca, String modelo,
            String laboratorio, EstadoActivo estado, LocalDate fechaAdquisicion,
            double valorCompra, String procesador, int memoriaGb) {
        super(id, codigo, nombre, marca, modelo, laboratorio, estado, fechaAdquisicion, valorCompra);
        this.procesador = procesador;
        this.memoriaGb = memoriaGb;
    }

    @Override
    public String getTipo() {
        return "Hardware";
    }

    @Override
    public double calcularCostoMantenimiento() {
        return getValorCompra() * 0.08 + memoriaGb * 0.50;
    }

    @Override
    public String getDetalle1() {
        return procesador;
    }

    @Override
    public String getDetalle2() {
        return String.valueOf(memoriaGb);
    }

    public String getProcesador() {
        return procesador;
    }

    public int getMemoriaGb() {
        return memoriaGb;
    }
}
