import java.util.Scanner;

public class Sesion14P5 {
    public static double[] leeVectorDouble(Scanner t){
        System.out.print("\nIntroduce el tamaño del vector: ");
        int tamaño=t.nextInt();
        //Reservamos memoria para el vector
        double[] vec = new double[tamaño];
        //Leemos las componentes
        System.out.print("\nIntroduce las componentes: ");
        for(int i=0; i<vec.length; i++){
            vec[i]=t.nextDouble();
        }
        return vec;
    }
    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in);
        double[] v = leeVectorDouble(teclado);
        int contador=0;
        for(int i=0; i<v.length-1; i++){   //Es v.length-1 porque al recorrer las componentes del vector tiene que llegar hasta la penúltima para comprobar si es menor que la última
            if(v[i]<v[i+1]) contador++;
        }
        System.out.printf("\nHay %d componentes menores que la siguiente", contador);

    }
    
}
