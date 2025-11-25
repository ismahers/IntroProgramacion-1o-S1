public class Sesion12P3_2 {
    public static boolean esPerfecto(int num) {
        int suma = 0;
        for (int i=1; i <= num / 2; i++) {
            if (num%i==0){
                suma +=1;
            }
        }
        return suma == num;

    public static void main(String[] args) {



    }

    }
}
