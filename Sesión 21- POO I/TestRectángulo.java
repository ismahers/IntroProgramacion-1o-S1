public class TestRectángulo {
    public static void main (String[] args){
        Rectángulo r1 = new Rectángulo();
        r1.setX(3);
        r1.setY(2);
        r1.setBase(10);
        r1.setAltura(5);

        Rectángulo r2 = new Rectángulo();
        r2.setX(0);
        r2.setY(0);
        r2.setBase(8);
        r2.setAltura(4);

        System.out.printf("Rectángulo r1: (%d, %d) base=%d, altura=%d \n",r1.getX(),r1.getY(),r1.getBase(),r1.getAltura());
        System.out.printf("Rectángulo r2: (%d, %d) base=%d, altura=%d\n",r2.getX(),r2.getY(),r2.getBase(),r2.getAltura());
        System.out.printf("\nÁrea rectángulo 1: %d", r1.calculaÁrea());
        System.out.printf("\nÁrea rectángulo 2: %d", r2.calculaÁrea());
        System.out.printf("\nPerímetro rectángulo 1: %d", r1.calculaPerímetro());
        System.out.printf("\nPerímetro rectángulo 1: %d", r2.calculaPerímetro());
    }
    
}
