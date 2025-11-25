import java.util.Scanner;

public class Sesion5P3puntosELO {

    public static double PREpuntosELO(int ELOa, int ELOb, double resultado) {
        return (resultado - (Math.pow(10, (ELOa/400.0))/(Math.pow(10, (ELOa/400.0))+Math.pow(10, (ELOb/400.0)))));
    }

    public static int puntosELO(int ELOa, int ELOb, int K, double resultado) {
        return (int) (ELOa + K * (PREpuntosELO (ELOa, ELOb, resultado)));
    }

    public static void main(String[ ] args) {
        Scanner teclado= new Scanner(System.in);
        System.out.print("\nIntroduce los puntos ELO de A y los puntos ELO de B: ");
        int puntosELOa, puntosELOb;
        puntosELOa=teclado.nextInt();
        puntosELOb=teclado.nextInt();
        int constanteK;
        System.out.print("Introduce la constante K del jugador A: ");
        constanteK=teclado.nextInt();
        double resultado_partida;
        System.out.print("Introduce 1 si ganó A, 0 si perdió y 0,5 si hicieron tablas ");
        resultado_partida=teclado.nextDouble();
        System.out.printf("Nuevos puntos ELO de A: %d\n", (puntosELO(puntosELOa, puntosELOb, constanteK, resultado_partida)));
        teclado.close();
    }
}