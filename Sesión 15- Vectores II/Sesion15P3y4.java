import java.util.Scanner;

public class Sesion15P3y4 {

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

    public static int productoEscalar(int[] v1, int[] v2){
        int suma=0;
        for(int i=0; i<v1.length; i++){
            suma+=v1[i]*v2[i];
        }
        return suma;
    }

    public static double móduloVector(int[] v){
        int suma=0;
        for(int i=0; i<v.length; i++){
            suma+=v[i]*v[i];
        }
        return Math.sqrt(suma);
    }

    public static double ánguloVectores(int[] vect1, int[] vect2){
        return Math.toDegrees(Math.acos(productoEscalar(vect1, vect2)/(móduloVector(vect1)*móduloVector(vect2))));
    }


    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in);
        int[] vec1 = leeVectorInt(teclado);
        int[] vec2 = leeVectorInt(teclado);
        System.out.printf("\nEl producto escalar de los dos vectores es igual a %d", productoEscalar(vec1, vec2));
        if(productoEscalar(vec1, vec2)==0) System.out.print("\nLos vectores son ortogonales");
        else System.out.print("\nLos vectores NO son ortogonales");
        System.out.printf("\nEl módulo del primer vector es igual a %.4f", móduloVector(vec1));
        System.out.printf("\nEl módulo del segundo vector es igual a %.4f", móduloVector(vec2));
        System.out.printf("\nEl ángulo que forman los dos vectores es igual a %.2f°", ánguloVectores(vec1, vec2));

    }
    
}
