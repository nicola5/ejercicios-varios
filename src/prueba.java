
import java.util.*;

public class prueba {

    public static void main(String[] args) {
        String form;
        Scanner tec = new Scanner(System.in);
        System.out.println("escriba H2");
        int x = 1;
        form = tec.next();
        for (int i = 0; i < form.length(); i++) {
            if (form.charAt(i) == '2') {
                System.out.println(2*x);
            }
            if (form.charAt(i) == '3') {
                System.out.println(3*x);
            }
            if (form.charAt(i) == '4') {
                System.out.println(4*x);
            }
            if (form.charAt(i) == '5') {
                System.out.println(5*x);
            }
            if (form.charAt(i) == '6') {
                System.out.println(6*x);
            }
            if (form.charAt(i) == '7') {
               System.out.println(7*x);
            }
            if (form.charAt(i) == '8') {
                System.out.println(8*x);
            }
            if (form.charAt(i) == '9') {
                System.out.println(9*x);
            }
        }

    }

}
