
import java.util.Scanner;

public class E {

    public static void main(String[] args) {

        Scanner tec = new Scanner(System.in);
        int N = tec.nextInt();
        int mov = tec.nextInt();
        int[][] cuadro = new int[N][N];
        int tope = N, suma = 0;
        if (suma <= mov) {

            for (int i = 0; i < tope; i++) {
                for (int j = 0; j < tope; j++) {
                    if ((j + 1) == tope) {
                        for (int c = 0; c < 10; c--) {
                            for (int f = 0; f < 10; f--) {
//                                if () {
                                    
                                suma++;
                                    System.out.println("XD");
//                                }
                            }
                        }

                    }
                }
            }
            System.out.println(suma);
        }
    }

}
