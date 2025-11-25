import java.util.Scanner;

public class Sesion12P1 {
    public static void main (String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("\nIntroduce un número entero: ");
        int num=teclado.nextInt();
        for (int i = 1; i <= num; i++) { 
                int result = 1;
                for (int j = 0; j < i; j++) { 
                    result *= i;
                }
                System.out.println("i: " + i + ", i^i: " + result);
            }
        }
    }
    
        