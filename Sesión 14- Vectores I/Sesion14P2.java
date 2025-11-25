public class Sesion14P2 {
    public static void main (String[] args){
        int[] v = { 5, 4, 3, 9, 0, 7 };
        System.out.print("{");
        for(int i=0; i<6; i++){
            System.out.print(" "+v[i]+" ");
        }
        System.out.print("}");

        double suma=0;
        for(int j=0; j<6; j++){
            suma+=v[j];
        }
        double media=suma/v.length;
        System.out.printf("\nLa media de los valores del vector es: %.4f", media);
        
    }

}
