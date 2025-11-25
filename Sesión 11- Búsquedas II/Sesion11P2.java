import java.util.Scanner;

public class Sesion11P2 {
    public static void main (String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("\nIntroduce una secuencia de números enteros: ");
        int ant=teclado.nextInt();
        int act=teclado.nextInt();
        while (act!=0){
            if (ant>act) {
                break;
            }
            ant=act;
            act=teclado.nextInt();
        }
        if ((act!=0)){
            System.out.print("La secuencia NO está ordenada.");
        }
        else{
            System.out.print("La secuencia SÍ está ordenada.");
        }


    }
    
}
