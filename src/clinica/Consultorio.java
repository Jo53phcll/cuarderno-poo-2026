package clinica;

import java.util.ArrayList;
import java.util.HashMap;

public class Consultorio {
    public static final int HORA_PRIMERA = 8;
    public static final int HORA_ULTIMA = 16;

    private ArrayList<Cita> citas;
    private HashMap<String, Paciente> pacientesPorCedula;
    private int siguienteNumero;

    public Consultorio() {
        this.citas = new ArrayList<>();
        this.pacientesPorCedula = new HashMap<>();
        this.siguienteNumero = 1;
    }

    public boolean registrarPaciente(String cedula, String nombre, int edad) {
        if (!Paciente.esCedulaValida(cedula) || pacientesPorCedula.containsKey(cedula)) {
            return false;
        }
        Paciente paciente = new Paciente(cedula, nombre, edad);
        pacientesPorCedula.put(cedula, paciente);
        return true;
    }

    public Cita agendar(String cedula, int hora) {
        Paciente paciente = pacientesPorCedula.get(cedula);
        if (paciente == null) {
            return null;
        }
        if (hora < HORA_PRIMERA || hora > HORA_ULTIMA) {
            return null;
        }
        for (Cita c : citas) {
            if (c.getHora() == hora) {
                return null;
            }
        }
        double costo = Cita.calcularCosto(paciente);
        Cita cita = new Cita(siguienteNumero, cedula, hora, costo);
        siguienteNumero++;
        citas.add(cita);
        return cita;
    }

    public boolean cancelar(int numero) {
        for (int i = 0; i < citas.size(); i++) {
            if (citas.get(i).getNumero() == numero) {
                citas.remove(i);
                return true;
            }
        }
        return false;
    }

    public String agendaDelDia() {
        StringBuilder sb = new StringBuilder();
        for (int hora = HORA_PRIMERA; hora <= HORA_ULTIMA; hora++) {
            Cita encontrada = null;
            for (Cita c : citas) {
                if (c.getHora() == hora) {
                    encontrada = c;
                    break;
                }
            }
            if (encontrada == null) {
                sb.append(hora).append("h: libre");
            } else {
                Paciente p = pacientesPorCedula.get(encontrada.getCedulaPaciente());
                String nombrePaciente = (p != null) ? p.getNombre() : encontrada.getCedulaPaciente();
                sb.append(hora).append("h: Cita ")
                  .append(encontrada.getNumero()).append(" ")
                  .append(nombrePaciente).append(" $")
                  .append(encontrada.getCosto());
            }
            if (hora < HORA_ULTIMA) {
                sb.append("\n");
            }
        }
        return sb.toString();
    }
}