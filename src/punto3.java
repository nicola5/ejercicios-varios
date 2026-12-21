import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
public class punto3 {
    public static void main(String[] args) throws IOException {
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);
        float n1, n2, suma, multi;
        int can1 = 0, can2 = 0, d1 = 0, d2 = 0, me;
        System.out.println("introduzca el primer numero");
        String C1 = br.readLine();
        n1 = Float.parseFloat(C1);
        for (int i = 0; i < C1.length(); i++) {
            if (C1.charAt(i) == '.') {
                d1--;
            }
            d1++;
        }
        System.out.println("introduzca el segundo numero");
        String C2 = br.readLine();
        n2 = Float.parseFloat(C2);
        for (int i = 0; i < C2.length(); i++) {
            if (C2.charAt(i) == '.') {
                d2--;
            }
            d2++;
        }
        if (d1 < d2) {
            me = d1;
        } else {
            me = d2;
        }
        suma = n1 + n2;
        String S1 = String.valueOf(suma);
        multi = n1 * n2;
        String S2 = String.valueOf(multi);

        System.out.println("el primer numero " + n1 + " Tiene " + d1 + " cifras significativas");
        System.out.println("el segundo numero " + n2 + " Tiene " + d2 + " cifras significativas");
        System.out.println("aplicacion de cifras significativas");
        for (int i = 0; i <= me; i++) {
            if (S1.charAt(i) == '.') {
                System.out.print(S1.charAt(i));
                i++;
            }
            System.out.print(S1.charAt(i));
        }
        System.out.println("");
        for (int i = 0; i < me; i++) {
            if (S2.charAt(i) == '.') {
                i++;
                System.out.print(S2.charAt(i));
            }
            System.out.print(S2.charAt(i));
        }
        System.out.println("");
        System.out.println("la suma es " + suma + " y la multiplicacion es " + multi);
    }
}
            /*if ((i+1)==me &&S2.charAt(i+1)>'4') {
                for (int j = 5; j < 10; j++) {
                    if (S2.charAt(i)== j) {
                        int u;
                        u=S2.charAt(i-1)+1;
                        System.out.print("para redondear el ultimo numero se cambia a a"+u);  
                    }
                }
            }*/
