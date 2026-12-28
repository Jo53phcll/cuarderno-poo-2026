package ej03;

public class Main {
    public static void main(String[] args) {
        Mascota astro = new Mascota("Astro", "perro", 8, 12.5);
        Mascota cometa = new Mascota("Cometa", "gato", 30, 4.2);
        Mascota chimuelo = new Mascota("Chimuelo", "conejo", 14, 2.0);

        chimuelo.setEdadMeses(400);
        chimuelo.setPesoKg(-2);
        chimuelo.setNombre("   ");

        System.out.println(astro + " | cachorro: " + astro.esCachorro());
        System.out.println(cometa + " | edad en años: " + cometa.edadEnAnios());
        System.out.println(chimuelo + " | cachorro: " + chimuelo.esCachorro());
    }
}
