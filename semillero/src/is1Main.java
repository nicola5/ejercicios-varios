
import java.util.Scanner;

public class is1Main {

    public static void main(String[] args) {
        Scanner tec = new Scanner(System.in);
        try {
            int C,T;
            C = tec.nextInt();
            
            for (int i = 0; i < C; i++) {
                int sb = 0, sa = 0,ant = 0,sig = 0;
                T = tec.nextInt();
                ant=tec.nextInt();
                if (T!=1) {
                    for (int j = 0; j < T; j++) {
                        if ((j + 1) != T) {
                            sig = tec.nextInt();
                        }
                        if (ant < sig) {
                            sa++;
                            ant = sig;
                        } else if (ant > sig) {
                            sb++;
                            ant = sig;

                        }

                    }
                    
                }
                System.out.println("Case " + (i + 1) + ": " + sa + " " + sb);

            }

        } catch (Exception e) {
        }

    }

}
