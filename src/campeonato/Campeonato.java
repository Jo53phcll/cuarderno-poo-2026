package campeonato;

import java.util.ArrayList;
import java.util.HashMap;

public class Campeonato {
    private ArrayList<Equipo> equipos;
    private HashMap<String, Equipo> porNombre;

    public Campeonato() {
        this.equipos = new ArrayList<>();
        this.porNombre = new HashMap<>();
    }

    public boolean registrarEquipo(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            return false;
        }
        String limpio = nombre.trim();
        if (porNombre.containsKey(limpio)) {
            return false;
        }
        Equipo equipo = new Equipo(limpio);
        equipos.add(equipo);
        porNombre.put(limpio, equipo);
        return true;
    }

    public boolean registrarPartido(String local, int golesLocal, String visita, int golesVisita) {
        if (local == null || visita == null) {
            return false;
        }
        String nombreLocal = local.trim();
        String nombreVisita = visita.trim();
        if (nombreLocal.equals(nombreVisita)) {
            return false;
        }
        if (golesLocal < 0 || golesVisita < 0) {
            return false;
        }
        Equipo eqLocal = porNombre.get(nombreLocal);
        Equipo eqVisita = porNombre.get(nombreVisita);
        if (eqLocal == null || eqVisita == null) {
            return false;
        }

        eqLocal.registrarResultado(golesLocal, golesVisita);
        eqVisita.registrarResultado(golesVisita, golesLocal);
        return true;
    }

    public Equipo lider() {
        if (equipos.isEmpty()) {
            return null;
        }
        Equipo mejor = equipos.get(0);
        for (int i = 1; i < equipos.size(); i++) {
            Equipo actual = equipos.get(i);
            if (actual.puntos() > mejor.puntos()) {
                mejor = actual;
            } else if (actual.puntos() == mejor.puntos()
                    && actual.diferencia() > mejor.diferencia()) {
                mejor = actual;
            }
        }
        return mejor;
    }

    public String tabla() {
        if (equipos.isEmpty()) {
            return "Todavia no hay equipos.";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < equipos.size(); i++) {
            sb.append(equipos.get(i).toString());
            if (i < equipos.size() - 1) {
                sb.append("\n");
            }
        }
        return sb.toString();
    }
}