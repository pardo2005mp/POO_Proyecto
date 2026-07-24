package ec.edu.utpl.labinventario.repository;

public class ResumenTipo {
    private final String tipo;
    private final int cantidad;
    private final double valorTotal;

    public ResumenTipo(String tipo, int cantidad, double valorTotal) {
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.valorTotal = valorTotal;
    }

    public String getTipo() {
        return tipo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getValorTotal() {
        return valorTotal;
    }
}
