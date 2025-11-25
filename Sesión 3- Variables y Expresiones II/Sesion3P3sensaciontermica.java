import java.util.Scanner;

public class Sesion3P3sensaciontermica {

    public static void main(String[ ] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("\nIntroduzca la temperatura: ");
        double temperatura = teclado.nextDouble();
        System.out.print("\nIntroduzca la velocidad del viento: ");
        double velocidadviento = teclado.nextDouble();
        double sensaciontermica1 = -0.04544*(10.45+10*(Math.pow(velocidadviento, 0.5))-velocidadviento)*(33-temperatura)+33;
        double sensaciontermica2 = 13.12+0.6215*temperatura+(0.3965*temperatura-11.37)*Math.pow(velocidadviento, 0.16);

        System.out.printf("Si la temperatura es %f grados y la velocidad del viento %f m/s, la sensacion termica utilizando la formula de Siple sera de %f grados y utlizando la formula moderna sera de %f grados " ,temperatura, velocidadviento, sensaciontermica1, sensaciontermica2);
        teclado.close();

    }
    
}
