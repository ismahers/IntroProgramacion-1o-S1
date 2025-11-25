import java.util.Scanner;

public class Sesion4P1conversorFahrenheit {

    public static void main(String[ ] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("\nIntroduce la temperatura en grados Fahrenehit: ");
        double Fahrenheit = teclado.nextDouble();
        double Celsius = ((Fahrenheit-32)*5)/9;

        System.out.printf("%f grados Fahrenheit es igual a %f grados Celsius",Fahrenheit, Celsius);
        teclado.close();

    }
    
}
