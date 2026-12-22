
import java.util.Scanner;

public class NewMain {

    public static void main(String[] args) {
        Scanner tec = new Scanner(System.in);
        try {
            int fil, colum, T;
            T = tec.nextInt();
            for (int i = 0; i < T; i++) {
                int sf, sc;
                fil = tec.nextInt();
                colum = tec.nextInt();
                sf = (int) (fil / 3);
                sc = (int) (colum / 3);
                System.out.println(sf * sc);
            }

        } catch (Exception e) {
        }

    }

}
