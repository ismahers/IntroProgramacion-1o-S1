import java.util.Scanner;

public class Sesion16P4{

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

        // Invertimos los elementos del vector en su lugar
        for(int i = 0; i < v1.length / 2; i++){  //Es v.length/2 porque si recorrieramos el vector entero el vector invertido sería el mismo que el inicial
            int auxiliar = v1[i];
            v1[i] = v1[v1.length - 1 - i];
            v1[v1.length - 1 - i] = auxiliar;
        }

        // Imprimimos los elementos del vector invertido
        for(int i = 0; i < v1.length; i++){
            System.out.print(" " + v1[i] + " ");
        }
    }
}
