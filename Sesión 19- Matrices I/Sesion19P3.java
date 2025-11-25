import java.util.Scanner;

public class Sesion19P3{
    
    public static int[ ][ ] leeMatrizInt(Scanner t) {
        System.out.print("\nNº de filas y columnas: ");
        int filas=t.nextInt();
        int columnas=t.nextInt();
        //Reservamos memoria para la matriz
        int[ ][ ] m = new int[filas][columnas];
        //Leemos las componentes, recorriendo la matriz
        System.out.print("Componentes: ");
        for (int i=0; i<m.length; i++)
            for (int j=0; j<m[i].length; j++)
                m[i][j]=t.nextInt();
        return m;
    }

    public static void imprimeMatrizInt(int[ ][ ] m) {
        //Imprimimos las componentes
        for (int i=0; i<m.length; i++) {
            for (int j=0; j<m[i].length; j++)
                System.out.printf(" %d ",m[i][j]);
            System.out.println();
        }
    }

    public static void imprimeMatrizAlRevés(int[ ][ ] m) {
        //Imprimimos las componentes
        for (int i=m.length-1; i>=0; i--) {
            for (int j=m[i].length-1; j>=0; j--)
                System.out.printf(" %d ",m[i][j]);
            System.out.println();
        }
    }

    public static void main(String[] args){
        Scanner teclado=new Scanner(System.in);
        int[][]matriz=leeMatrizInt(teclado);
        imprimeMatrizAlRevés(matriz);
        teclado.close();

    }
        
}
