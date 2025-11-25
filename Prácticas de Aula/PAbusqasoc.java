import java.util.Scanner;

public class PAbusqasoc{

    public static void main(String []args){
        Scanner teclado=new Scanner(System.in);
        System.out.println("Introduce una secuencia de números enteros: ");
        int n1=teclado.nextInt();
        int n2=teclado.nextInt();
        int n3=teclado.nextInt();
        while(n1>=0&&n2>=0&&n3>=0){
            if(n2<n1&&n2<n3) break;
            n1=n2;
            n2=n3;
            n3=teclado.nextInt();
        }
        if(n1>=0&&n2>=0&&n3>=0) System.out.println("Se ha encontrado el elemneto");
        else System.out.println("No se ha encontrado el elemento");
        teclado.close();
    }

}