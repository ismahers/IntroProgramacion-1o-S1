import java.util.Scanner;

public class Sesion8P4 {
    
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("\nIntroduzca un número entero: "); // Se calcula la tabla de multiplicar hasta el 10 del número introducido
        int n = teclado.nextInt();
        
        for (int i = 1; i <= 10; i++) {
            int mult = n * i;  // Calcular la multiplicación
            System.out.printf("\n%d x %d = %d", n, i, mult);  // Mostrar el resultado
        }
        
        teclado.close();
    }
}
