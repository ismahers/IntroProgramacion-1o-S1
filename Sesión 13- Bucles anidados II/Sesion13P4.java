import java.util.Scanner;

public class Sesion13P4 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        // Pedir al usuario que ingrese el valor de n (altura de la figura)
        System.out.print("\nIntroduce la altura de la figura (n): ");
        int n = teclado.nextInt();

        // Generar la figura con pendiente descendente
        for (int i = n; i >= 1; i--) {
            // Imprimir i asteriscos en la línea actual
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            // Pasar a la siguiente línea
            System.out.println();
        }
        teclado.close();
    }
}
