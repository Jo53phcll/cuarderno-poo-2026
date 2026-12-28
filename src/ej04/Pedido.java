package ej04;

public class Pedido {
    public static final double IVA = 0.15;
    public static final int UMBRAL_DESCUENTO = 10;
    public static final double DESCUENTO = 0.10;

    private String cliente;
    private String producto;
    private int cantidad;
    private double precioUnitario;

    public Pedido(String cliente, String producto, int cantidad, double precioUnitario) {
        this.cliente = cliente;
        this.producto = producto;
        this.cantidad = cantidad > 0 ? cantidad : 1;
        this.precioUnitario = precioUnitario;
    }

    private double redondear(double valor) {
        return Math.round(valor * 100) / 100.0;
    }

    public double subtotal() {
        double bruto = cantidad * precioUnitario;
        if (cantidad >= UMBRAL_DESCUENTO) {
            bruto = bruto * (1 - DESCUENTO);
        }
        return redondear(bruto);
    }

    public double iva() {
        return redondear(subtotal() * IVA);
    }

    public double total() {
        return redondear(subtotal() + iva());
    }

    @Override
    public String toString() {
        return cliente + ": " + cantidad + " x " + producto;
    }
}
