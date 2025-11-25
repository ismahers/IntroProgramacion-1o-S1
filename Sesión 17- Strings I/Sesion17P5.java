import java.util.Scanner;

public class Sesion17P5 {

    public static void main(String[] args){
        Scanner t=new Scanner(System.in);
        String c="TRWAGMYFPDXBNJZSQVHLCKE";
        System.out.println("Introduce tu número de DNI: ");
        long DNI=t.nextLong();
        long letra= DNI % 23;
        System.out.print(c.charAt((int)letra));
        t.close();

    }
    
}
