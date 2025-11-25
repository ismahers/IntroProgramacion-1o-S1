public class Sesion4P4asociatividad {

    public static void main(String[ ] args) {
        int x = 2;
        int y = 5;
        double resultado1 = (x+y)/3-4*2*5/(x-3);
        double resultado2 = x*((y+2*x)/3)*5+4/(x-1);

        System.out.printf("\nEl resultado de la primera formula sera %f y el de la segunda %f", resultado1, resultado2);
    }
}
