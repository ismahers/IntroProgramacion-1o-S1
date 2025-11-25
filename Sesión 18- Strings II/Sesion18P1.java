import java.util.Scanner;

public class Sesion18P1{

    public static boolean LetraC (char c){
        if(c=='c'||c=='C') return true;
        else return false;
    }
    public static boolean LetraH (char k){
        if(k=='h'||k=='H') return true;
        else return false;
    }
    public static boolean Busqueda_th(String s){
        int i=0;
        while(i<s.length()-1){
            if(LetraC(s.charAt(i))&&LetraH(s.charAt(i+1))) return true;
            i++;
        }
        return false;
    }
    public static void main(String[] args){
        Scanner teclado=new Scanner(System.in);
        System.out.print("\nIntroduce una palabra: ");
        String palabra=teclado.next();
        if (Busqueda_th(palabra)) System.out.print("La palabra SÍ cotiene la subcadena ch");
        else System.out.print("La palabra NO cotiene la subcadena ch");
        teclado.close();
    }

}

//El programa 2 es lo mismo, una búsqueda sin usar break y el 3 usando break
