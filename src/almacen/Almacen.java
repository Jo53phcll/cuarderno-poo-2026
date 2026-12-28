package almacen;

import java.util.ArrayList;

public class Almacen {
    public static final int CAPACIDAD = 3;

    private ArrayList<Caja> cajas;

    public Almacen() {
        this.cajas = new ArrayList<>();
    }

    public boolean agregar(Caja caja) {
        if (caja == null) {
            return false;
        }
        if (cajas.size() >= CAPACIDAD) {
            return false;
        }
        for (Caja c : cajas) {
            if (c.getCodigo().equals(caja.getCodigo())) {
                return false;
            }
        }
        cajas.add(caja);
        return true;
    }

    public Caja buscar(String codigo) {
        if (codigo == null) {
            return null;
        }
        for (Caja c : cajas) {
            if (c.getCodigo().equals(codigo)) {
                return c;
            }
        }
        return null;
    }

    public int cantidad() {
        return cajas.size();
    }

    public double pesoTotal() {
        double total = 0.0;
        for (Caja c : cajas) {
            total += c.getPesoKg();
        }
        return total;
    }
}