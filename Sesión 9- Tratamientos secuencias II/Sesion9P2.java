import java.util.Scanner;

public class Sesion9P2 {

    public static void main (String[] args) {
        Scanner teclado= new Scanner(System.in);
        int num;
        int mult=1;
        System.out.print("\nSecuencia de números reales: ");
        num=teclado.nextInt();
        while (num!=0){
            mult *= num;
            num=teclado.nextInt();

        }

        System.out.printf("El producto es %d\n", mult);
        teclado.close();





    }
    
}