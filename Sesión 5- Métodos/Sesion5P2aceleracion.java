import java.util.Scanner;

public class Sesion5P2aceleracion {

   public static double aceleración(double vi, double vf, int t) {
      return (vf - vi) / t;
   }
   public static void main(String[ ] args) {
    //Objeto Scanner asociado con el teclado
    Scanner teclado= new Scanner(System.in);
    //Leemos los datos
    System.out.print("Introduce Velocidad inicial y final (m/s): ");
    double vel_inicial, vel_final;
    vel_inicial=teclado.nextDouble();
    vel_final=teclado.nextDouble();
    int tiempo;
    System.out.print("Introduce el tiempo (seg): ");
    tiempo=teclado.nextInt();
    //Mostramos la aceleración
    System.out.printf("Aceleración: %.2f\n", aceleración(vel_inicial, vel_final, tiempo));
    teclado.close();
    }

}
