import java.util.Scanner;

public class Sesion10P3 {
    public static void main (String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("\nIntroduce una secuencia de números enteros: ");
        int num=teclado.nextInt();
        String a="La secuencia SÍ contiene algún número impar o múltiplo de 5.";
        String b="La secuencia NO contiene algún número impar o múltiplo de 5.";
        while ((num>0)){
            if ((num%2!=0)||(num%5!=0)) return a;
            num=teclado.nextInt();
        }
        return b;
        

    }
    
}
