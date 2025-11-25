/**
 * La clase Fecha representa una fecha con día, mes y año.
 * @author Isma
 */
public class Fecha {

    /** El día de la fecha. Debe estar entre 1 y 31. */
    private int día;

    /** El mes de la fecha. Debe estar entre 1 y 12. */
    private int mes;

    /** El año de la fecha. Debe ser mayor o igual a 1. */
    private int año;

    /**
     * Obtiene el día de la fecha.
     * @return el día de la fecha.
     */
    public int getDía() {
        return día;
    }

    /**
     * Obtiene el mes de la fecha.
     * @return el mes de la fecha.
     */
    public int getMes() {
        return mes;
    }

    /**
     * Obtiene el año de la fecha.
     * @return el año de la fecha.
     */
    public int getAño() {
        return año;
    }

    /**
     * Establece el día de la fecha.
     * @param d el día a establecer, debe estar entre 1 y 31.
     */
    public void setDía(int d) {
        if (d >= 1 && d <= 31) día = d;
    }

    /**
     * Establece el mes de la fecha.
     * @param m el mes a establecer, debe estar entre 1 y 12.
     */
    public void setMes(int m) {
        if (m >= 1 && m <= 12) mes = m;
    }

    /**
     * Establece el año de la fecha.
     * @param a el año a establecer, debe ser mayor o igual a 1.
     */
    public void setAño(int a) {
        if (a >= 1) año = a;
    }

    /**
     * Constructor que inicializa una fecha con día, mes y año.
     * @param día el día de la fecha.
     * @param mes el mes de la fecha.
     * @param año el año de la fecha.
     */
    public Fecha(int día, int mes, int año) {
        setDía(día);
        setMes(mes);
        setAño(año);
    }

    /**
     * Constructor que inicializa una fecha con el primer día del primer mes del año dado.
     * @param año el año de la fecha.
     */
    public Fecha(int año) {
        this(1, 1, año);
    }

    /**
     * Constructor que inicializa una fecha copiando otra fecha.
     * @param f la fecha a copiar.
     */
    public Fecha(Fecha f) {
        this(f.getDía(), f.getMes(), f.getAño());
    }

    /**
     * Compara si la fecha actual es anterior a otra fecha.
     * @param otraFecha la otra fecha a comparar.
     * @return true si la fecha actual es anterior a otraFecha, false en caso contrario.
     */
    public boolean esAnterior(Fecha otraFecha) {
        if (this.año < otraFecha.getAño()) {
            return true;
        } else if (this.año == otraFecha.getAño()) {
            if (this.mes < otraFecha.getMes()) {
                return true;
            } else if (this.mes == otraFecha.getMes()) {
                if (this.día < otraFecha.getDía()) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Devuelve una representación en cadena de la fecha en formato dd/mm/aaaa.
     * @return una cadena que representa la fecha.
     */
    @Override
    public String toString() {
        return String.format("%02d/%02d/%04d", día, mes, año);
    }

    /**
     * Compara si el objeto dado es igual a la fecha actual.
     * @param obj el objeto a comparar.
     * @return true si el objeto es igual a la fecha actual, false en caso contrario.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Fecha fecha = (Fecha) obj;
        return día == fecha.día && mes == fecha.mes && año == fecha.año;
    }
}