import java.util.Scanner;

public class Sesion13P5 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int votos;
        int partido = 1;

        System.out.println("\nIntroduce los votos de cada partido (finaliza con un número negativo):");

        while (true) {
            votos = teclado.nextInt();
            if (votos < 0) {
                break; // Salimos del bucle si se introduce un número negativo
            }
            System.out.print("Partido " + partido + ": ");
            
            // Calculamos cuántos asteriscos imprimir
            int numAsteriscos = votos / 5000;
            for (int i = 0; i < numAsteriscos; i++) {
                System.out.print("*");
            }
            System.out.println(); // Para saltar a la línea siguiente
            partido++;
        }

        teclado.close();
    }
}
