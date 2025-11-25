import java.util.Scanner;

public class digitosnum {

    public static void main(String []args){
        Scanner teclado=new Scanner(System.in);
        int n;
        System.out.println("Introduce un nº: ");
        n=teclado.nextInt();
        while(n!=0){
            int d=n%10;
            System.out.println(d);
            n=n/10;

        }
        teclado.close();

    }
    
}
