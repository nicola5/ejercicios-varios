package ejercicios;

import java.util.Scanner;

/** Indica si el dinero de dos personas alcanza para pagar una carrera de taxi. */
public final class PagoTaxi {

    private PagoTaxi() {
    }

    static boolean alcanza(int dinero1, int dinero2, int valorCarrera) {
        // Se suma en long para que dos valores grandes no desborden el int.
        return (long) dinero1 + dinero2 >= valorCarrera;
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Ingrese el dinero de cada persona:");
        int dinero1 = entrada.nextInt();
        int dinero2 = entrada.nextInt();
        System.out.println("Ingrese el valor de la carrera:");
        int valorCarrera = entrada.nextInt();

        System.out.println(alcanza(dinero1, dinero2, valorCarrera)
                ? "Pueden tomar el taxi"
                : "No pueden tomar el taxi");
    }
}
