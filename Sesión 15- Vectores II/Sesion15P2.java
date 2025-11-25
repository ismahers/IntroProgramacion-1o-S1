import java.util.Scanner;

public class Sesion15P2 {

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
        Scanner teclado = new Scanner(System.in);
        int[] v1 = leeVectorInt(teclado);
        int[] v2 = leeVectorInt(teclado);
        int suma=0;
        for(int i=0; i<v1.length; i++){
            suma+=v1[i]*v2[i];
        }
        System.out.printf("\nEl producto escalar de los dos vectores es igual a %d", suma);
        if(suma==0) System.out.print("\nLos vectores son ortogonales");
        else System.out.print("\nLos vectores NO son ortogonales");
    }
    
}
