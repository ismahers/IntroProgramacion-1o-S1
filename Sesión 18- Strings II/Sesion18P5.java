import java.util.Scanner;

public class Sesion18P5 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in, "850"); //Se pone ese 850 paea que lea también las tildes y los caracteres especiales
        String[] cadenas = new String[5];

        // Leer 5 cadenas de la consola
        for (int i = 0; i < 5; i++) {
            System.out.print("Introduce la cadena " + (i + 1) + ": ");
            cadenas[i] = teclado.next();
        }

        // Encontrar la cadena más larga
        String cadenaMasLarga = cadenas[0];
        for (int i = 1; i < cadenas.length; i++) {
            if (cadenas[i].length() > cadenaMasLarga.length()) {
                cadenaMasLarga = cadenas[i];
            }
        }

        // Imprimir la cadena más larga
        System.out.printf("\nLa cadena más larga es: '%s'", cadenaMasLarga);
        teclado.close();
    }
}
