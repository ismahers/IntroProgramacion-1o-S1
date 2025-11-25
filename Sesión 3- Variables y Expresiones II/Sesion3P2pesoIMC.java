import java.util.Scanner;

public class Sesion3P2pesoIMC {
    
    public static void main(String[ ] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("\nIntroduzca su peso en kilogramos: ");
        double peso = teclado.nextDouble();
        System.out.print("\nIntroduzca su altura en metros ");
        double altura = teclado.nextDouble();
        double IMC = (peso/Math.pow(altura, 2));
    
        System.out.printf("Si usted pesa %f kg y mide %f m, su IMC es %f" ,peso, altura, IMC);
        teclado.close();

    }
    
}
