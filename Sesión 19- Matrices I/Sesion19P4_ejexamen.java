import java.util.Scanner;

public class Sesion19P4_ejexamen {

    public static int[][] leeMatrizInt(Scanner t) {
        System.out.print("\nNº de filas y columnas: ");
        int filas = t.nextInt();
        int columnas = t.nextInt();
        // Reservamos memoria para la matriz
        int[][] m = new int[filas][columnas];
        // Leemos las componentes, recorriendo la matriz
        System.out.print("Componentes: ");
        for (int i = 0; i < m.length; i++)
            for (int j = 0; j < m[i].length; j++)
                m[i][j] = t.nextInt();
        return m;
    }

    public static void imprimeMatrizInt(int[][] m) {
        // Imprimimos las componentes
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++)
                System.out.printf(" %d ", m[i][j]);
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[][] matriz = leeMatrizInt(teclado);
        System.out.print("\nLa matriz dada es: \n");
        imprimeMatrizInt(matriz);
        System.out.print("\n¿Qué elemento quieres analizar? Posición (fila y columna): ");
        int pos_fila = teclado.nextInt();
        int pos_columna = teclado.nextInt();
        
        int elemento = matriz[pos_fila][pos_columna];
        int contador = 0;

        // Contar elementos iguales en la fila
        for (int j = 0; j < matriz[pos_fila].length; j++) {
            if (matriz[pos_fila][j] == elemento) {
                contador++;
            }
        }

        // Contar elementos iguales en la columna
        for (int i = 0; i < matriz.length; i++) {
            if (matriz[i][pos_columna] == elemento) {
                contador++;
            }
        }

        // Restar 2 porque el elemento en la posición (pos_fila, pos_columna) se cuenta dos veces
        contador-=2;

        System.out.printf("\nEl número de elementos iguales a %d en su fila y columna es: %d", elemento, contador);
        
        teclado.close();
    }
}

//Falta el ej5 que es hacer esto con un método
