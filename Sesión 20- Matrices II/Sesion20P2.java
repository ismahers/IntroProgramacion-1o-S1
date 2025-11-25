import java.util.Scanner;

public class Sesion20P2 {
    public static char[][] leeMatrizChar(Scanner t) {
        System.out.print("\nNº de filas y columnas (matriz cuadrada): ");
        int filcol = t.nextInt();
        t.nextLine(); // Consumir el salto de línea

        // Reservamos memoria para la matriz
        char[][] m = new char[filcol][filcol];

        // Leemos las componentes, recorriendo la matriz
        System.out.println("Componentes (caracteres): ");
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                m[i][j] = t.next().charAt(0);
            }
        }
        return m;
    }

    public static void main(String[] args) {
        Scanner t = new Scanner(System.in);
        char[][] matriz = leeMatrizChar(t);

        // Leer el carácter a sustituir
        System.out.print("Introduce el carácter a sustituir: ");
        char caracter = t.next().charAt(0);

        // Modificar la matriz sustituyendo el carácter por guiones en las diagonales principales
        for (int i = 0; i < matriz.length; i++) {
            if (matriz[i][i] == caracter) {
                matriz[i][i] = '-';
            }
            if (matriz[i][matriz.length - 1 - i] == caracter) {
                matriz[i][matriz.length - 1 - i] = '-';
            }
        }

        // Imprimir la matriz modificada
        System.out.println("Matriz modificada:");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }

        t.close();
    }

}
