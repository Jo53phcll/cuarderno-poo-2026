package campeonato;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Campeonato campeonato = new Campeonato();
        int opcion;

        do {
            System.out.println("=== Campeonato interfacultades ===");
            System.out.println("1 Registrar equipo");
            System.out.println("2 Registrar partido");
            System.out.println("3 Ver tabla");
            System.out.println("4 Ver lider");
            System.out.println("0 Salir");

            String linea = sc.nextLine().trim();
            if (linea.isEmpty()) {
                opcion = -1;
            } else {
                try {
                    opcion = Integer.parseInt(linea);
                } catch (NumberFormatException e) {
                    opcion = -1;
                }
            }

            switch (opcion) {
                case 1:
                    String nombre = sc.nextLine();
                    if (campeonato.registrarEquipo(nombre)) {
                        System.out.println("Equipo registrado.");
                    } else {
                        System.out.println("No se pudo registrar: nombre vacio o repetido.");
                    }
                    break;
                case 2:
                    System.out.print("Local: ");
                    String local = sc.nextLine();
                    System.out.print("Goles del local: ");
                    int golesLocal = Integer.parseInt(sc.nextLine().trim());
                    System.out.print("Visita: ");
                    String visita = sc.nextLine();
                    System.out.print("Goles de la visita: ");
                    int golesVisita = Integer.parseInt(sc.nextLine().trim());

                    if (campeonato.registrarPartido(local, golesLocal, visita, golesVisita)) {
                        System.out.println("Partido registrado.");
                    } else {
                        System.out.println("No se pudo registrar el partido: revisa los equipos y los goles.");
                    }
                    break;
                case 3:
                    System.out.println(campeonato.tabla());
                    break;
                case 4:
                    Equipo lider = campeonato.lider();
                    if (lider == null) {
                        System.out.println("Todavia no hay equipos.");
                    } else {
                        System.out.println("Lider: " + lider);
                    }
                    break;
                case 0:
                    System.out.println("Hasta luego.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
                    break;
            }
        } while (opcion != 0);

        sc.close();
    }
}