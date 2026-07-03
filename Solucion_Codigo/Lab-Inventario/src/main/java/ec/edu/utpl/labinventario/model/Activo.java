package ec.edu.utpl.labinventario.model;

import java.time.LocalDate;

public abstract class Activo {
    private int id;
    private String codigo;
    private String nombre;
    private String marca;
    private String modelo;
    private String laboratorio;
    private EstadoActivo estado;
    private LocalDate fechaAdquisicion;
    private double valorCompra;

    protected Activo(int id, String codigo, String nombre, String marca, String modelo,
            String laboratorio, EstadoActivo estado, LocalDate fechaAdquisicion,
            double valorCompra) {
        this.id = id;
        this.codigo = codigo;
        this.nombre = nombre;
        this.marca = marca;
        this.modelo = modelo;
        this.laboratorio = laboratorio;
        this.estado = estado;
        this.fechaAdquisicion = fechaAdquisicion;
        this.valorCompra = valorCompra;
    }

    public abstract String getTipo();

    public abstract double calcularCostoMantenimiento();

    public abstract String getDetalle1();

    public abstract String getDetalle2();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getLaboratorio() {
        return laboratorio;
    }

    public void setLaboratorio(String laboratorio) {
        this.laboratorio = laboratorio;
    }

    public EstadoActivo getEstado() {
        return estado;
    }

    public void setEstado(EstadoActivo estado) {
        this.estado = estado;
    }

    public LocalDate getFechaAdquisicion() {
        return fechaAdquisicion;
    }

    public void setFechaAdquisicion(LocalDate fechaAdquisicion) {
        this.fechaAdquisicion = fechaAdquisicion;
    }

    public double getValorCompra() {
        return valorCompra;
    }

    public void setValorCompra(double valorCompra) {
        this.valorCompra = valorCompra;
    }
}
