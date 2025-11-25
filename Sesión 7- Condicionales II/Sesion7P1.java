import java.util.Scanner;

public class Sesion7P1 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        int opcion;
        double dato;
        System.out.print("\nSelecciona tu conversor: \n1) Millas a Kms \n2) Metros a Yardas \n3) Libras a Kgs \nOpción: ");
        opcion = teclado.nextInt();
        System.out.print("Proporciona la cantidad a convertir: ");
        dato = teclado.nextDouble();
        double miakm= dato*1.609344;
        double meayar= dato*1.0936;
        double libakg= dato*0.4536;
        if (opcion==1) {
            System.out.printf("%.2f millas es igual a %.2f kms", dato, miakm);
        }
        else if (opcion==2) {
            System.out.printf("%.2f metros son %.2f yardas", dato, meayar);
        }
        else {
            System.out.printf("%.2f libras son %.2f kg", dato, libakg);
        }


    }
    
}
