import java.util.Scanner;

public class Sesion17P2 {
    public static void main(String[] args){
        Scanner teclado=new Scanner(System.in);
        System.out.print("\nCadena 1: ");
        String c1 = teclado.next();
        System.out.print("\nCadena 2: ");
        String c2 = teclado.next();
        int i=0;
        while(i<c1.length()){
            if(c1.charAt(i)!=c2.charAt(i)) break;
            i++;
        }
        
    }
}
