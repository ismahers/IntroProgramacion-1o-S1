import java.util.Scanner;

public class Sesion8P1buclefor {
    
    public static void main(String[] args){
        Scanner teclado = new Scanner (System.in);
        System.out.print("\nIntroduzca un número entero: "); //Se calcula el sumatorio de los números hasta el número introducido, si m=5, se calcula 1+2+3+4
        int m = teclado.nextInt();
        int suma=0;
        for(int i=1; i<=m; i++) {
            suma=suma+i;
        }
        System.out.print(suma);
        teclado.close();


    }
}
