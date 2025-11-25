import java.util.Scanner;

public class digitoimpar {

    public static boolean digImpar(int n){
        if(n==0) return false;
        else{
            int dig=0;
            while((n!=0)&&(dig%2==0)){
                dig=n%10;
                n=n/10;
            }
            if(dig%2!=0) return true;
            else return false;
        }
    }
    
    public static void main (String []args){
        Scanner teclado=new Scanner(System.in);
        System.out.println("Introduce un nº: ");
        int numero=teclado.nextInt();
        if(digImpar(numero)==true) System.out.println("El número tiene algún dígito impar");
        else System.out.println("El número NO tiene algún dígito impar");
        teclado.close();
    }
}
