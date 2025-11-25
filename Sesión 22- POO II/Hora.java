public class Hora {

    private int horas;
    private int minutos;
    private int segundos;

    public int getHoras(){
        return horas;
    }
    public int getMinutos(){
        return minutos;
    }
    public int getSegundos(){
        return segundos;
    }

    public void setHoras(int h_nuevo) {
        if (h_nuevo >= 0 && h_nuevo <= 23) horas = h_nuevo;
    }
    public void setMinutos(int m_nuevo) {
        if (m_nuevo >= 0 && m_nuevo <= 59) minutos = m_nuevo;
    }
    public void setSegundos(int s_nuevo) {
        if (s_nuevo >= 0 && s_nuevo <= 59) segundos = s_nuevo;
    }

    public Hora() {
        this(0, 0, 0);
    }
    public Hora(int horas, int minutos, int segundos) {
        this.setHoras(horas);
        this.setMinutos(minutos);
        this.setSegundos(segundos);
    }
    public Hora(int horas){
        this(horas, 0, 0);
    }
    public Hora(Hora h) {
        this(h.getHoras(),h.getMinutos(),h.getSegundos());
    }

    public int segundosDesdeMediaNoche(){
        return segundos + minutos*60 + horas*3600;
    }
    
}

