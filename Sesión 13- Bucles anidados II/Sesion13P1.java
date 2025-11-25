import java.util.Scanner;

public class Sesion13P1 {

    public static void main(String[] args) {
        // Solicitar al usuario el valor de n
        Scanner teclado = new Scanner(System.in);
        System.out.print("\nIntroduce el valor de n para calcular la aproximación de e: ");
        int n = teclado.nextInt();
        teclado.close();
        
        // Inicializar la variable para almacenar el valor aproximado de e
        double e = 0.0;

        // Bucle externo que recorre los valores de 0 a n
        for (int i = 0; i <= n; i++) {
            // Calcular el factorial de i
            int factorial = 1;
            for (int j = 1; j <= i; j++) {
                factorial *= j;
            }
            
            // Sumar 1/i! al valor aproximado de e
            e += 1.0 / factorial;
        }

        // Imprimir el valor aproximado de e
        System.out.println("El valor aproximado de e con n = " + n + " es: " + e);
    }
}
