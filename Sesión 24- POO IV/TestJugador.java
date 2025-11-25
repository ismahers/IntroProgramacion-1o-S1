public class TestJugador {
    public static void main(String[] args){
        JugadorAjedrez j1 = new JugadorAjedrez("Manolo", 17, 1800);
        JugadorAjedrez j2 = new JugadorAjedrez("Pepe", 20, 2000);

        System.out.println("\nAntes de la partida: ");
        System.out.println(j1);
        System.out.println(j2);

        //Simulamos una partida en la que j1 le gana a j2
        //j1.ganaA(j2);

        j1.actualizaELO(j2, 1);
        j2.actualizaELO(j1, 0);

        System.out.println("Después de la partida:");
        System.out.println(j1);
        System.out.println(j2);
    }
}
