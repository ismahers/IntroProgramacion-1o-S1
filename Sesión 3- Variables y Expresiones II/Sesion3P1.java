import java.util.Scanner;

public class Sesion3P1 {

    public static void main(String[ ] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("\nIntroduce el radio de la esfera en cm: ");
        double radio = teclado.nextDouble();
        double volumen = (4.0/3)*Math.PI*Math.pow(radio, 3);
        //Hay que poner 4.0 y no 4 porque sino el resultado de la operacion sera un numero entero
        //En vez de poner radio*radio*radio es mejor poner Math.pow(radio, 3)
        System.out.printf("Una esfera con un radio de %f cm tiene un volumen de %f cm^2" ,radio, volumen);
        teclado.close();

    }
    
}
