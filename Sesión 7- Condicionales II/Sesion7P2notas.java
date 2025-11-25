import java.util.Scanner;

public class Sesion7P2notas {

    // Cambiamos el tipo de retorno a String para devolver descripciones
    public static String NotaFinal(double t, double p) {
        if (t < 5 || p < 5) {
            return "Insuficiente";
        } else if (t < 7.5 || p < 7.5) {
            return "Suficiente";
        } else if (t >= 9 && p >= 9) {
            return "Sobresaliente";
        } else {
            return "Notable";
        }
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double t; // nota teoría
        double p; // nota prácticas
        
        // Pedimos las notas al usuario
        System.out.print("Introduce la nota de teoría: ");
        t = teclado.nextDouble();

        System.out.print("Introduce la nota de prácticas: ");
        p = teclado.nextDouble();

        // Llamamos a la función y mostramos el resultado
        System.out.printf("La nota final es: %s", NotaFinal(t, p));
        
        teclado.close();
    }
}
