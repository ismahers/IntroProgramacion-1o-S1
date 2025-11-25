import java.util.Scanner;

public class Sesion16P2{

    public static int[] leeVectorInt(Scanner t){
        System.out.print("\nIntroduce el tamaño del vector: ");
        int tamaño=t.nextInt();
        //Reservamos memoria para el vector
        int[] vec = new int[tamaño];
        //Leemos las componentes
        System.out.print("\nIntroduce las componentes: ");
        for(int i=0; i<vec.length; i++){
            vec[i]=t.nextInt();
        }
        return vec;
    }

    public static void main(String[] args){
        Scanner teclado=new Scanner(System.in);
        int[] v = leeVectorInt(teclado);
        int menor=v[0];
        for(int i=1; i<v.length; i++){
            if (v[i] < menor){
                menor=v[i];
            } 
        }
        System.out.printf("\nEl valor mínimo del vector es: %d", menor);

    }
}
