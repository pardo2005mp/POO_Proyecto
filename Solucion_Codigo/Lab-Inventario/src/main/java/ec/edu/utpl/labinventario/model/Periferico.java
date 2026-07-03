package ec.edu.utpl.labinventario.model;

import java.time.LocalDate;

public class Periferico extends Activo {
    private String categoria;
    private String conexion;

    public Periferico(int id, String codigo, String nombre, String marca, String modelo,
            String laboratorio, EstadoActivo estado, LocalDate fechaAdquisicion,
            double valorCompra, String categoria, String conexion) {
        super(id, codigo, nombre, marca, modelo, laboratorio, estado, fechaAdquisicion, valorCompra);
        this.categoria = categoria;
        this.conexion = conexion;
    }

    @Override
    public String getTipo() {
        return "Periferico";
    }

    @Override
    public double calcularCostoMantenimiento() {
        return getValorCompra() * 0.05;
    }

    @Override
    public String getDetalle1() {
        return categoria;
    }

    @Override
    public String getDetalle2() {
        return conexion;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getConexion() {
        return conexion;
    }
}
