import java.util.Scanner;

public class Sesion6P1 {

    public static double NumeroX(double x){
        if (x>0){
            if (x<=50){
               return(x*3);
            }
            else{
               return(x*2);
            }
        }
        else{
            return(-x);
        }
    }

    public static void main(String[ ] args) {
        Scanner teclado= new Scanner(System.in);
        System.out.print("Introduce un número: ");
        double x = teclado.nextDouble();
        System.out.print(NumeroX(x));
    }
}
