import java.util.Scanner;

public class Sesion11P3 {
    public static String SecuenciaTarea3() {
        Scanner teclado = new Scanner(System.in);
        System.out.print("\nIntroduce una secuencia de números enteros: ");
        int ant=teclado.nextInt();
        int act=teclado.nextInt();
    
        while (act!=0){
            if (ant>act) {
                return "La secuencia NO está ordenada";
            }
            ant=act;
            act=teclado.nextInt();
        }
        return "La secuencia SÍ está ordenada";
    }

    public static void main (String[] args) {
        System.out.println(SecuenciaTarea3());

    }

}
