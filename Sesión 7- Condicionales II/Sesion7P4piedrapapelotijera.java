import java.util.Scanner;

public class Sesion7P4piedrapapelotijera {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        char elecjug; // elección del jugador
        System.out.print("Elige: piedra(r), papel(p) o tijera(t): ");
        elecjug = teclado.next().charAt(0);
        double val = Math.random();
        
        // En el caso de que el ordenador escoja piedra
        if (val < 0.33) {
            if (elecjug == 'p') {
                System.out.print("\nEl ordenador escogió piedra: GANASTE");
            } else if (elecjug == 'r') {
                System.out.print("\nEl ordenador escogió piedra: EMPATE");
            } else {
                System.out.print("\nEl ordenador escogió piedra: PERDISTE");
            }
        } 
        // En el caso de que el ordenador escoja papel
        else if (val < 0.66) {
            if (elecjug == 't') {
                System.out.print("\nEl ordenador escogió papel: GANASTE");
            } else if (elecjug == 'p') {
                System.out.print("\nEl ordenador escogió papel: EMPATE");
            } else {
                System.out.print("\nEl ordenador escogió papel: PERDISTE");
            }
        }
        // En el caso de que el ordenador escoja tijera
        else {
            if (elecjug == 'r') {
                System.out.print("\nEl ordenador escogió tijera: GANASTE");
            } else if (elecjug == 't') {
                System.out.print("\nEl ordenador escogió tijera: EMPATE");
            } else {
                System.out.print("\nEl ordenador escogió tijera: PERDISTE");
            }
        }

        teclado.close(); // Cerrar el escáner para evitar fugas de recursos
    }
}
