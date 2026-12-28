package almacen;

public class Main {
    public static void main(String[] args) {
        Almacen almacen = new Almacen();

        System.out.println(almacen.agregar(new Caja("C1", 12.5)));
        System.out.println(almacen.agregar(new Caja("C2", -3)));
        System.out.println(almacen.agregar(new Caja("C1", 5)));
        System.out.println(almacen.agregar(new Caja("C3", 3.0)));
        System.out.println(almacen.agregar(new Caja("C4", 1.0)));

        System.out.println(almacen.cantidad());
        System.out.println(almacen.pesoTotal());
        System.out.println(almacen.buscar("C2"));
        System.out.println(almacen.buscar("C9"));
    }
}