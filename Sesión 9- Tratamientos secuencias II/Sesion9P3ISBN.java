import java.util.Scanner;

public class Sesion9P3ISBN {
    public static void main (String[] args) {
        Scanner teclado = new Scanner(System.in);
        long ISBN;
        long resto;
        int suma = 0;

        System.out.print("\nIntroduce el ISBN: ");
        ISBN = teclado.nextLong();

        for (int i = 10; i > 0; i--) {
            resto = ISBN % 10;
            ISBN = ISBN / 10;
            suma += resto * i;
        }

        if (suma % 11 == 0) {
            System.out.println("\nEl ISBN es válido.");
        } else {
            System.out.println("\nEl ISBN no es válido.");
        }

        teclado.close();
    }
}
