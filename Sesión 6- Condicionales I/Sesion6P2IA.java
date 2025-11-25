import java.util.Scanner;

public class Sesion6P2IA {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solicitar coeficientes al usuario
        System.out.print("Introduce el valor de a: ");
        double a = scanner.nextDouble();
        System.out.print("Introduce el valor de b: ");
        double b = scanner.nextDouble();
        System.out.print("Introduce el valor de c: ");
        double c = scanner.nextDouble();

        // Mostrar la ecuación
        System.out.println("La ecuación es: " + a + "x^2 + " + b + "x + " + c + " = 0");

        // Calcular el discriminante
        double discriminante = b * b - 4 * a * c;

        // Comprobar si tiene soluciones reales o complejas
        if (discriminante > 0) {
            System.out.println("La ecuación tiene dos soluciones reales.");
            // Calcular las dos soluciones
            double solucion1 = (-b + Math.sqrt(discriminante)) / (2 * a);
            double solucion2 = (-b - Math.sqrt(discriminante)) / (2 * a);
            System.out.println("Solución 1: " + solucion1);
            System.out.println("Solución 2: " + solucion2);
        } else if (discriminante == 0) {
            System.out.println("La ecuación tiene una solución real.");
            // Calcular la única solución
            double solucionUnica = -b / (2 * a);
            System.out.println("Solución: " + solucionUnica);
        } else {
            System.out.println("La ecuación tiene soluciones complejas.");
            
        }

        scanner.close();
    }
}
