package clinica;

public class Main08 {
    public static void main(String[] args) {
        Consultorio consultorio = new Consultorio();

        System.out.println(consultorio.registrarPaciente("0801234567", "Sofia Mora", 30));
        System.out.println(consultorio.registrarPaciente("1712345678", "Mateo Vega", 9));
        System.out.println(consultorio.registrarPaciente("0801234567", "Otra Persona", 20));
        System.out.println(consultorio.registrarPaciente("123", "Luis", 40));

        System.out.println(consultorio.agendar("0801234567", 9));
        System.out.println(consultorio.agendar("1712345678", 10));
        System.out.println(consultorio.agendar("1712345678", 9));
        System.out.println(consultorio.agendar("9999999999", 11));
        System.out.println(consultorio.agendar("0801234567", 17));
        System.out.println(consultorio.agendar("0801234567", 8));

        System.out.println(consultorio.cancelar(2));
        System.out.println(consultorio.cancelar(2));

        System.out.println(consultorio.agendar("1712345678", 10));
        System.out.println(consultorio.agendaDelDia());
    }
}