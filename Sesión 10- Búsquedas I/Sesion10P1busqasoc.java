import java.util.Scanner;

public class Sesion10P1busqasoc {
    public static void main (String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("\nIntroduce una secuencia de números enteros: ");
        int num=teclado.nextInt();
        while ((num>0)&&((num%2!=0)||(num%5!=0))){
            num=teclado.nextInt();
        }
        if ((num>0)){
            System.out.print("La secuencia SÍ contiene algún número impar o múltiplo de 5.");
        }
        else{
            System.out.print("La secuencia NO contiene algún número impar o múltiplo de 5.");
        }


    }
    
}
