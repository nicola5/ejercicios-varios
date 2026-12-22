
import java.io.BufferedReader;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
public class TotalAPagar {
    
    public static void main(String[] args) throws IOException {
        int E1 , E2 ,taxi;
        BufferedReader tec= new BufferedReader(new InputStreamReader(System.in));
        System.out.print("ingrese el dinero de cada uno");
        E1=(Integer.parseInt(tec.readLine()));
        E2=(Integer.parseInt(tec.readLine()));
        System.out.println("ingrese el valor de la carrera");
        taxi=(Integer.parseInt(tec.readLine())); 
        if ((E1+E2)<taxi) {
            System.out.println("no puede tomar el taxi");
        } else {
            System.out.println("puede tomar el taxi");
                
        }
    }
}
        
        
        
    
    
