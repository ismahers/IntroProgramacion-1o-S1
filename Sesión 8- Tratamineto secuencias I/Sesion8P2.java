import java.util.Scanner;

public class Sesion8P2 {
    
    public static void main(String[] args){
        Scanner teclado = new Scanner (System.in);
        System.out.print("\nIntroduzca dos números enteros: "); //Se calcula el sumatorio de los números del intervalo, si n=3 y m=5, 3+4+5=12
        int n = teclado.nextInt();
        int m = teclado.nextInt();
        int suma=0;
        for(int i=n; i<=m; i++) {
            suma=suma+i;
        }
        System.out.print(suma);
        teclado.close();


    }
}
