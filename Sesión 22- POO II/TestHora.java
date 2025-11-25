public class TestHora {

    public static void main(String[] args){
        Hora h1 = new Hora();
        Hora h2 = new Hora(23);
        Hora h3 = new Hora (23, 13 ,02);
        Hora h4 = new Hora(h2);

        Hora[] vector={h1,h2,h3,h4};
        for (int i=0;i<vector.length;i++){
            System.out.printf("\nMomento: %02d:%02d:%02d (%d segs)", vector[i].getHoras(),vector[i].getMinutos(),vector[i].getSegundos(),vector[i].segundosDesdeMediaNoche());
        }

    }
    
}
