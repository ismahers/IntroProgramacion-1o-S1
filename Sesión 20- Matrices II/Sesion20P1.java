import java.util.Scanner;

public class Sesion20P1{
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

    public static void main(String[] args){
        Scanner teclado=new Scanner(System.in);
        int[][]matriz=leeMatrizInt(teclado);      //Es más fácil e intuitivo si utilizo int filas=m.length e int columnas=m[0].length
        for (int j = 0; j < matriz[0].length; j++) {
            int suma = 0;
            for (int i = 0; i < matriz.length; i++) {    
                suma += matriz[i][j];
            }
            System.out.println("Suma de la columna " + (j + 1) + ": " + suma);
        }

        teclado.close();
    }

}
