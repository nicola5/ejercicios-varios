
import java.util.Scanner;

public class ContadorCifras {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Número a procesar: ");
        try {
            String flotante = sc.nextLine();
            Float num = Float.parseFloat(flotante);//únicamente lo uso para arrojar la excepción 

            boolean bandera = false;//para saber si se van a contar decimales 
            int decimales = 0;//contador de decimales; 
            for (int i = 0; i < flotante.length(); i++) {
                if (!bandera) {//si bandera es falsa 
                    if (flotante.charAt(i) == '0' || flotante.charAt(i) == '.') {
                        //si la letra en la posicion i es cero o punto . entonces bandera seguira siendo falsa 
                        bandera = false;
                    } else {
                        //si se encuentra una letra diferente de cero o punto 
                        //bandera sera verdadera lo cual significa que se encuntro el primer numero
                        bandera = true;
                    }
                }
                if (bandera) {
                    if (!(flotante.charAt(i) == '.')) {//esto es para que no me cuente los punto como numeros
                        decimales++;
                    }
                }

            }
            System.out.println("El total de decimales es: " + decimales);
        } catch (NumberFormatException e) {
            System.out.println("Revise el formato del número introducido");
        }

    }

}
