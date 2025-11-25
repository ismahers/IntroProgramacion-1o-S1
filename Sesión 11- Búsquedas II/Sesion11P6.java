import java.util.Scanner;

public class Sesion11P6 {
    public static void main (String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("\nIntroduce un número entero: ");
        int num=teclado.nextInt();
        int digitsnum;
        while (num!=0){
            digitsnum=num%10;
            num=num/10;
        }
        System.out.print("\nIntroduce un dígito: ");
        int digit=teclado.nextInt();

        while ((digit<=9)&&(digit!=digitsnum)){


        }
        if ((digit<=9)){
            System.out.printf("El dígito %d está contenido en el número %d.",digit,num);
        }
        else{
            System.out.printf("El dígito %d no está contenido en el número %d.",digit,num);
        }


    }
    
}
