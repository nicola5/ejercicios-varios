
import java.util.Scanner;

public class J {

    public static void main(String[] args) {
        Scanner t = new Scanner(System.in);
        try {

            while (true) {
                int J = t.nextInt();
                int R = t.nextInt();
                int[] ar = new int[J];
                int pos = 0;
                int val = 0;
                if (J >= 1 && J <= 500 && R >= 1 && R <= 500) {
                    for (int i = 0; i < R; i++) {
                        for (int j = 0; j < J; j++) {
                            ar[j] += t.nextInt();
                        }
                    }
                    for (int i = 0; i < ar.length; i++) {
                        if (val <= ar[i]) {
                            val=ar[i];
                            pos=i+1;
                        }
                    }
                    System.out.println(pos);
                } else {
                    break;
                }
            }
        } catch (Exception e) {
            System.exit(0);
        }
    }

}
