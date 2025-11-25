import java.util.Scanner;

public class Conversor {

    public static void main(String[ ] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Introduce los kilometros: ");
        double km = teclado.nextDouble();
        double millas = km*1.609344;
        System.out.printf("%f kms son %f millas" ,km, millas);
        teclado.close();

    }
    
}
