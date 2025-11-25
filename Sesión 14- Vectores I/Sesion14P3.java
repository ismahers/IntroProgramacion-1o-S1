public class Sesion14P3 {

    public static double media (int[] v) {
        int suma=0;
        for(int j=0; j<6; j++){
            suma+=v[j];
        }
        return (double)suma/v.length;
    }

    public static void main (String[] args){
        int[] numeros = { 5, 4, 3, 9, 0, 7 };
        System.out.print("{");
        for(int i=0; i<6; i++){
            System.out.print(" "+numeros[i]+" ");
        }
        System.out.print("}");

        System.out.printf("\nLa media de los valores del vector es: %.4f", media(numeros));
        
    }

}
