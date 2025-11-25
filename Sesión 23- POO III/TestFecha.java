public class TestFecha {
    public static void main(String[] args) {
        // Crear objetos Fecha
        Fecha fecha1 = new Fecha(15, 5, 2020);
        Fecha fecha2 = new Fecha(10, 12, 2021);
        Fecha fecha3 = new Fecha(15, 5, 2020);
        Fecha fecha4 = new Fecha(1, 1, 2022);

        // Probar el método toString
        System.out.println("Fecha 1: " + fecha1);
        System.out.println("Fecha 2: " + fecha2);
        System.out.println("Fecha 3: " + fecha3);
        System.out.println("Fecha 4: " + fecha4);

        // Probar el método esAnterior
        System.out.println("Fecha 1 es anterior a Fecha 2: " + fecha1.esAnterior(fecha2));
        System.out.println("Fecha 2 es anterior a Fecha 1: " + fecha2.esAnterior(fecha1));
        System.out.println("Fecha 1 es anterior a Fecha 3: " + fecha1.esAnterior(fecha3));
        System.out.println("Fecha 3 es anterior a Fecha 4: " + fecha3.esAnterior(fecha4));

        // Probar el método equals
        System.out.println("Fecha 1 es igual a Fecha 2: " + fecha1.equals(fecha2));
        System.out.println("Fecha 1 es igual a Fecha 3: " + fecha1.equals(fecha3));
        System.out.println("Fecha 2 es igual a Fecha 4: " + fecha2.equals(fecha4));
    }
}
