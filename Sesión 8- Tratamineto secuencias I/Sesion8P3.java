import java.util.Scanner;

public class Sesion8P3 {
    
    public static void main(String[] args){
        Scanner teclado = new Scanner (System.in);
        System.out.print("\nIntroduzca dos números enteros: "); //Se calcula el sumatorio de los números del intervalo abierto, si n=3 y m=6, 4+5=9
        int n = teclado.nextInt();
        int m = teclado.nextInt();
        int suma=0;
        for(int i=n+1; i<m; i++) {
            suma=suma+i;
        }
        System.out.print(suma);
        teclado.close();


    }
}
