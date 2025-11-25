import java.util.Scanner;

public class JuegoConsola {

    // Método para crear un tablero de juego
    public static int[][] creaMatrizInt() {
        int[][] matriz = new int[3][9];

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                int n = (int) (Math.random() * 9) + 1;
                matriz[i][j] = n;
            }
        }
        return matriz;
    }

    // Método para imprimir el tablero de juego
    public static void imprimeMatrizInt(int[][] v) {
        for (int i = 0; i < v.length; i++) {
            for (int j = 0; j < v[0].length; j++) {
                if (v[i][j] == 0) {
                    System.out.print("  "); // Imprime un espacio en blanco para los ceros
                } else {
                    System.out.printf("%d ", v[i][j]); // Imprime los demás valores
                }
            }
            System.out.print("\n"); // Nueva línea al final de cada fila
        }
    }
    
    // Método para verificar si los números son válidos para ser eliminados
    public static boolean esValido(int y1, int y2, int x1, int x2, int[][] tablero) {
        // Verifica que los números sean iguales o sumen 10
        if (tablero[x1][y1] != tablero[x2][y2] && tablero[x1][y1] + tablero[x2][y2] != 10) {
            return false; // Si no son iguales ni suman 10, la jugada no es válida
        }

        // Verifica que no haya números entre ellos en la misma fila, columna o diagonal
        // Caso 1: En la misma fila
        if (x1 == x2) {
            // Verifica que no haya números entre los dos en la misma fila
            if (y1 > y2) {
                for (int i = y1 - 1; i > y2; i--) {
                    if (tablero[x1][i] != 0) return false;
                }
            } else {
                for (int i = y1 + 1; i < y2; i++) {
                    if (tablero[x1][i] != 0) return false;
                }
            }
            return true;
        }

        // Caso 2: En la misma columna
        if (y1 == y2) {
            // Verifica que no haya números entre los dos en la misma columna
            if (x1 > x2) {
                for (int i = x1 - 1; i > x2; i--) {
                    if (tablero[i][y1] != 0) return false;
                }
            } else {
                for (int i = x1 + 1; i < x2; i++) {
                    if (tablero[i][y1] != 0) return false;
                }
            }
            return true;
        }

        // Caso 3: Diagonal (izquierda-arriba a derecha-abajo)
        if (Math.abs(x1 - x2) == Math.abs(y1 - y2)) {
            // Verifica que no haya números entre los dos en la diagonal
            int dx = (x1 < x2) ? 1 : -1;
            int dy = (y1 < y2) ? 1 : -1;

            int i = x1 + dx;
            int j = y1 + dy;
            while (i != x2 && j != y2) {
                if (tablero[i][j] != 0) return false;
                i += dx;
                j += dy;
            }
            return true;
        }

        // Caso 4: En filas diferentes pero sin estar en la misma columna o fila
        if (x1 + 1 == x2) { // Aseguramos que estamos en filas consecutivas
            // Verificamos que no haya ceros entre el último número de la fila actual
            // y el primer número de la siguiente fila
            for (int i = y1 + 1; i < tablero[0].length; i++) {
                if (tablero[x1][i] != 0) return false; // Si hay un número diferente de cero, no es válido
            }
            for (int i = 0; i < y2; i++) {
                if (tablero[x2][i] != 0) return false; // Si hay un número diferente de cero, no es válido
            }
            return true; // Si no hay números entre los dos, la jugada es válida
        }
        return false; // Si no se cumplen ninguna de las condiciones anteriores

    }

    // Verifica si quedan movimientos válidos
    public static boolean hayMovimientos(int[][] tablero) {
        for (int x1 = 0; x1 < tablero.length; x1++) {
            for (int y1 = 0; y1 < tablero[0].length; y1++) {
                if (tablero[x1][y1] != 0) { // Verifica solo celdas no vacías
                    for (int x2 = 0; x2 < tablero.length; x2++) {
                        for (int y2 = 0; y2 < tablero[0].length; y2++) {
                            if ((x1 != x2 || y1 != y2) && tablero[x2][y2] != 0) {
                                // Comprueba si se puede eliminar según las condiciones
                                if (esValido(y1, y2, x1, x2, tablero)) {
                                    return true; // Hay al menos un movimiento válido
                                }
                            }
                        }
                    }
                }
            }
        }
        return false; // No hay movimientos válidos
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int[][] tablero = creaMatrizInt();
        boolean jugando = true;
        int vidas = 5;

        while (jugando) {
            imprimeMatrizInt(tablero);
            System.out.printf("\nVidas restantes: %d", vidas);

            System.out.print("\nIntroduce las coordenadas de dos números que desees eliminar: ");
            int x1 = teclado.nextInt() - 1;
            int y1 = teclado.nextInt() - 1;
            int x2 = teclado.nextInt() - 1;
            int y2 = teclado.nextInt() - 1;

            // Solo se eliminan los números si el movimiento es válido
            if (esValido(y1, y2, x1, x2, tablero)) {
                tablero[x1][y1] = 0;
                tablero[x2][y2] = 0;
            } 
            else {
                vidas--;
                if (vidas>=1) {
                System.out.println("Movimiento no válido. Intentalo de nuevo.");
                }
            }

            // Verifica si quedan movimientos posibles
            if (!hayMovimientos(tablero)) {
                jugando = false;
                System.out.println("No hay más movimientos posibles. ¡Juego terminado!");
            }
            // Finaliza el juego si te quedas sin vidas
            if (vidas==0) {
                jugando = false;
                System.out.printf("\nVidas restantes: %d", vidas);
                System.out.print("\nTe has quedado sin vidas. ¡Juego terminado!");
            }
        }

        teclado.close();
    }
}
