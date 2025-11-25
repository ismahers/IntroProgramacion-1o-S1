import java.util.Scanner;

public class Sesion18P4 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Introduce una palabra: ");
        String palabra = teclado.next(); //Si pongo teclado.nextLine() también lee espacios, lee todo lo que pongas hasta que le des al intro

        System.out.print("En mayúsculas: ");
        for (int i = 0; i < palabra.length(); i++) {
            char letra = palabra.charAt(i);
            if (letra >= 'a' && letra <= 'z') {
                letra = (char) (letra - 32);
            }
            System.out.print(letra);
        }
        System.out.println();
        teclado.close();
    }
}
