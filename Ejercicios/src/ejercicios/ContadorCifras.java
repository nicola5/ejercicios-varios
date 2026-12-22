package ejercicios;

import java.util.Scanner;

/** Cuenta las cifras significativas de un número escrito por consola. */
public final class ContadorCifras {

    private ContadorCifras() {
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Número a procesar: ");
        try {
            int cifras = CifrasSignificativas.contar(entrada.nextLine());
            System.out.println("El total de cifras significativas es: " + cifras);
        } catch (NumberFormatException e) {
            System.out.println("Revise el formato del número introducido");
        }
    }
}
