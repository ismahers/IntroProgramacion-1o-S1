import java.util.Scanner;

public class Sesion16P3{

    public static int[] leeVectorInt(Scanner t){
        System.out.print("\nIntroduce el tamaño del vector: ");
        int tamaño = t.nextInt();
        // Reservamos memoria para el vector
        int[] vec = new int[tamaño];
        // Leemos las componentes
        System.out.print("\nIntroduce las componentes: ");
        for(int i = 0; i < vec.length; i++){
            vec[i] = t.nextInt();
        }
        return vec;
    }

    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in);
        int[] v1 = leeVectorInt(teclado);
        int[] v2 = new int[v1.length]; // Inicializamos v2 con el mismo tamaño que v1

        // Copiamos los elementos de v1 a v2 en orden inverso
        for(int i = 0, j = v2.length-1; i < v1.length; i++, j--){
            v2[j] = v1[i];
        }

        // Imprimimos los elementos de v2
        for(int i = 0; i < v2.length; i++){
            System.out.print(" " + v2[i] + " ");
        }
    }
}
