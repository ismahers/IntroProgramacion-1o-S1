import java.util.Scanner;

public class Sesion20P4 {

    public static int[][] leeMatrizInt(Scanner t) {
        System.out.print("\nNº de filas y columnas (matriz cuadrada): ");
        int filcol = t.nextInt();
        int[][] m = new int[filcol][filcol];
        System.out.print("Componentes: ");
        for (int i = 0; i < m.length; i++)
            for (int j = 0; j < m[i].length; j++)
                m[i][j] = t.nextInt();
        return m;
    }

    public static void transponerMatriz(int[][] matriz) {
        int filcol = matriz.length;
        for (int i = 0; i < filcol; i++) {
            for (int j = i + 1; j < filcol; j++) {
                int temp = matriz[i][j];
                matriz[i][j] = matriz[j][i];
                matriz[j][i] = temp;
            }
        }
    }

    public static void imprimeMatrizInt(int[][] m) {
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++)
                System.out.printf(" %d ", m[i][j]);
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner t = new Scanner(System.in);
        int[][] matriz = leeMatrizInt(t);

        System.out.println("Matriz original:");
        imprimeMatrizInt(matriz);

        transponerMatriz(matriz);

        System.out.println("Matriz transpuesta:");
        imprimeMatrizInt(matriz);
    }
}
