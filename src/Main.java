
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner tec = new Scanner(System.in);
        try {
        int contador, acumulador, T;
        String a;
        T=tec.nextInt();
            for (int i = 0; i < T + 1; i++) {
            contador=0;
            acumulador=0;
            a = tec.nextLine();
            for (int j = 0; j < a.length(); j++) {
                switch(a.charAt(j)){
                    case 'O':
                        acumulador++;
                        contador = acumulador + contador;
                        break;
                    default:
                      acumulador = 0;
                        break;
                }
//                if (a.charAt(j) == 'O') {
//                    acumulador++;
//                    contador = acumulador + contador;
//                } else {
//                    acumulador = 0;
//                }
            }
            if (i!=0) {
            System.out.println(contador);
                
            }
        }
            
        } catch (Exception e) {
        }

    }

}
