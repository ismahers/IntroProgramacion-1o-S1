public class Rectángulo {
    private int x;
    private int y;
    private int base;
    private int altura;

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getBase() {
        return base;
    }

    public int getAltura() {
        return altura;
    }

    public void setX(int x_nuevo) {
        if (x_nuevo >= 0) x = x_nuevo;
    }

    public void setY(int y_nuevo) {
        if (y_nuevo >= 0) y = y_nuevo;
    }

    public void setBase(int base_nuevo) {
        if (base_nuevo >= 0) base = base_nuevo;
    }

    public void setAltura(int altura_nuevo) {
        if (altura_nuevo >= 0) altura = altura_nuevo;
    }

    public int calculaÁrea(){
        return base*altura;
    }

    public int calculaPerímetro(){
        return 2*base+2*altura;
    }
}
