import java.util.Scanner;

public class Sesion4P5mediaydesviacion {
    
    public static void main(String[ ] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("\nIntroduzca un numero real: ");
        double n1 = teclado.nextDouble();
        System.out.print("\nIntroduzca otro numero real: ");
        double n2 = teclado.nextDouble();
        System.out.print("\nIntroduzca otro numero real: ");
        double n3 = teclado.nextDouble();
        System.out.print("\nIntroduzca otro numero real: ");
        double n4 = teclado.nextDouble();
        double media = (n1+n2+n3+n4)/4.0;
        double predesviacion = (Math.pow(n1-media, 2)+Math.pow(n2-media, 2)+Math.pow(n3-media, 2)+Math.pow(n4-media, 2))/4;
        double desviaciontipica = Math.pow(predesviacion, 0.5);
    
        System.out.printf("\nLa media sera %f y la desviacion tipica %f " ,media, desviaciontipica);
        teclado.close();

    }
    
}
