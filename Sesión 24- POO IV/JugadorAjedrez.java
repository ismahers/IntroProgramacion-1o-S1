/**
 * 
 * @author Isma
 */

public class JugadorAjedrez {

    private String nombre;
    private int edad;
    private int puntos;
    private int K;

    /**
     * Constructor con los parámetros nombre, edad y puntos.
     * @param nombre el nombre del jugador.
     * @param edad la edad del jugador.
     * @param puntos los puntos ELO del jugador.
     */
    public JugadorAjedrez(String nombre, int edad, int puntos) {
        setNombre(nombre);
        setEdad(edad);
        setPuntos(puntos);
    }

    /**
     * Constructor copia.
     * @param otro el objeto JugadorAjedrez a copiar.
     */
    public JugadorAjedrez(JugadorAjedrez j) {
        this(j.nombre, j.edad, j.puntos);
    }

    /**
     * Calcula el valor de K basado en la edad y los puntos ELO del jugador.
     * @param edad la edad del jugador.
     * @param puntos los puntos ELO del jugador.
     * @return el valor de K.
     */
    private int calcularK(int edad, int puntos) {
        if (edad < 18 || puntos < 2300) {
            return 40;
        } else if (puntos < 2400) {
            return 20;
        } else {
            return 10;
        }
    }

    // Métodos get
    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public int getPuntos() {
        return puntos;
    }

    public int getK() {
        return K;
    }

    // Métodos set
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEdad(int edad) {
        if(edad>0) this.edad = edad;
        this.K = calcularK(edad, puntos); // Recalcular K si cambia la edad
    }

    public void setPuntos(int puntos) {
        if(puntos>=0) this.puntos = puntos;
        this.K = calcularK(edad, puntos); // Recalcular K si cambian los puntos
    }

    /**
     * @param op Contrincante
     * @param resultado 1 si gana A, 0.5 si empatan y 0 si gana b
     * @return la nueva cantidad de puntos ELO de cada jugador después de la partida
     */
    public void actualizaELO(JugadorAjedrez op, double resultado) {
        double ELOn = getPuntos()+this.calcularK(getEdad(),getPuntos())*(resultado-(Math.pow(10, getPuntos()/400.0)/(Math.pow(10, getPuntos()/400.0)+Math.pow(10, op.getPuntos()/400.0))));
        this.puntos = (int)ELOn;
    }

    /**
     * Devuelve una representación en cadena del jugador de ajedrez.
     * @return una cadena que representa al jugador de ajedrez.
     */
    @Override
    public String toString() {
        return String.format("Nombre: %s, Edad: %d, Puntos ELO: %d, K: %d", nombre, edad, puntos, K);
    }
}
