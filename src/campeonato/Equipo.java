package campeonato;

public class Equipo {
    public static final int PUNTOS_VICTORIA = 3;
    public static final int PUNTOS_EMPATE = 1;

    private String nombre;
    private int jugados;
    private int ganados;
    private int empatados;
    private int perdidos;
    private int golesFavor;
    private int golesContra;

    public Equipo(String nombre) {
        this.nombre = "Sin nombre";
        if (nombre != null && !nombre.trim().isEmpty()) {
            this.nombre = nombre.trim();
        }
    }

    public void registrarResultado(int golesPropios, int golesRival) {
        jugados++;
        golesFavor += golesPropios;
        golesContra += golesRival;

        if (golesPropios > golesRival) {
            ganados++;
        } else if (golesPropios == golesRival) {
            empatados++;
        } else {
            perdidos++;
        }
    }

    public int puntos() {
        return ganados * PUNTOS_VICTORIA + empatados * PUNTOS_EMPATE;
    }

    public int diferencia() {
        return golesFavor - golesContra;
    }

    public String getNombre() {
        return nombre;
    }

    public int getJugados() {
        return jugados;
    }

    private String formatoDiferencia() {
        int dif = diferencia();
        if (dif > 0) {
            return "+" + dif;
        }
        return String.valueOf(dif);
    }

    @Override
    public String toString() {
        return nombre + " " + puntos() + " pts ("
                + ganados + "G " + empatados + "E " + perdidos + "P), dif "
                + formatoDiferencia();
    }
}