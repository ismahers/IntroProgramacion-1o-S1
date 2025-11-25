import java.util.Scanner;

public class Sesion17P1{
    public static boolean esVocal(char v){
        if(v=='a'||v=='e'||v=='i'||v=='o'||v=='u'||v=='A'||v=='E'||v=='I'||v=='O'||v=='U')
        return true;
        else return false;
    }

    public static void main(String[] args){
        Scanner teclado=new Scanner(System.in);
        System.out.print("\nCadena: ");
        String c = teclado.next();
        int vocal=0;
        for (int i=0; i<c.length(); i++){
            if(esVocal(c.charAt(i))) vocal++;
        }
        System.out.printf("Vocales: %d", vocal);
        teclado.close();

    }
}
