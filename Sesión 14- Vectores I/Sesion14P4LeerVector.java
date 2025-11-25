import java.util.Scanner;

public class Sesion14P4LeerVector {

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

    }
    
}
