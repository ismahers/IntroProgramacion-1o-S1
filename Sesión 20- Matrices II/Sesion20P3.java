import java.util.Scanner;

public class Sesion20P3 {

    public static int[ ][ ] leeMatrizInt(Scanner t) {
        System.out.print("\nNº de filas y columnas (matriz cuadrada): ");
        int filcol=t.nextInt();
        //Reservamos memoria para la matriz
        int[ ][ ] m = new int[filcol][filcol];
        //Leemos las componentes, recorriendo la matriz
        System.out.print("Componentes: ");
        for (int i=0; i<m.length; i++)
            for (int j=0; j<m[i].length; j++)
                m[i][j]=t.nextInt();
        return m;
    }

    public static int[][] transponerMatriz(int[][] matriz) {
        int filcol = matriz.length;
        int[][] transpuesta = new int[filcol][filcol];
        for (int i = 0; i < filcol; i++) {
            for (int j = 0; j < filcol; j++) {
                transpuesta[j][i] = matriz[i][j];
            }
        }
        return transpuesta;
    }

    public static void imprimeMatrizInt(int[ ][ ] m) {
        //Imprimimos las componentes
        for (int i=0; i<m.length; i++) {
            for (int j=0; j<m[i].length; j++)
                System.out.printf(" %d ",m[i][j]);
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner t = new Scanner(System.in);
        int[][] matriz = leeMatrizInt(t);
        int[][] matrizTranspuesta = transponerMatriz(matriz);

        System.out.println("Matriz original:");
        imprimeMatrizInt(matriz);

        System.out.println("Matriz transpuesta:");
        imprimeMatrizInt(matrizTranspuesta);
    }
    
}
