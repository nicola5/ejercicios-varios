public class ejercioParcial {
    public static void main(String[] args) {
        int[][] a= new int[6][4];
        int[][] b= new int[6][2];
        int[][] c= new int[3][2];
        int mayor, menor, sumatoria=0,par=0,impar=0,posmayorx = 0,posmayory = 0,posmenorx=0,posmenory=0;
            menor=9999;
            mayor=0;
        System.out.println("primera tabla");    
        for (int i = 0; i < a.length; i++) {
            int pos=0,posi=0;
            for (int j = 0; j < a[i].length; j++) {
                a[i][j]=(int)(Math.random()*30)+350;
                System.out.print(a[i][j]+"  ");
                if ((j%2)==1) {
                  b[i][pos]=(a[i][j]+a[i][j-1]);          
                  pos++;
                }
            }
            System.out.println(" ");
        }
        System.out.println("segunda tabla");
        for (int i = 0; i < b.length; i++) {
            for (int j = 0; j < b[i].length; j++) {
                System.out.print(b[i][j]+" ");
            }
            System.out.println(" ");
        }
        System.out.println("tercera tabla");
        for (int i = 0; i < c.length; i++) {
            for (int j = 0; j < c[i].length; j++) {
                c[i][j]=(b[i*2][j])+b[(i*2)+1][j];
                System.out.print(c[i][j]+" ");  
            }
            System.out.println(" ");
        }
    
        for (int i = 0; i <= 2; i++) {
            for (int j = 0; j <= 1; j++) {
                if ((c[i][j]%2)==0) {
                    par++;
                }else{
                    impar++;
                }
                if (c[i][j]>mayor) {
                    mayor=c[i][j];
                    posmayory=j;
                    posmayorx=i;
                }
                if (c[i][j]<menor) {
                    menor=c[i][j];
                    posmenory=j;
                    posmenorx=i;
                }
                sumatoria=sumatoria+c[i][j];
            }
        }
        System.out.println("los pares son "+par+" y los impares son "+impar);
        System.out.println("el mayor esta en la poscicion "+(posmayorx+1)+","+(posmayory+1)+" y es el numero "+mayor);
        System.out.println("el menor esta en la poscicion "+(posmenorx+1)+","+(posmenory+1)+" y es el numero "+menor);
        System.out.println("la sumatoria es igual a "+sumatoria);
    }
}
           