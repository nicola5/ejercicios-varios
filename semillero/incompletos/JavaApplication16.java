package javaapplication16;
import java.math.BigInteger;
import java.util.Scanner;
public class JavaApplication16 {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            BigInteger once=new BigInteger("11");
            long a = 0, b;
            String n= sc.next();;
            while(!n.equals("0")){
                
            }
            do {                
                n=n.replace(".","");
                a = Long.parseLong(n);
                if (a > 0) {
                    b = a % 11;
                    if (b == 0) {
                        System.out.println(n + " is a multiple of 11.");
                    } else {
                        System.out.println(n + " is not a multiple of 11.");
                    }
                }
            } while (!n.equals("0"));
            
        } catch (Exception e) {
        }
    }

} 
