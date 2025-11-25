/**Programa que te da números al azar de la primitiva
 * @author Ismael Hernández Suárez
 * @version 1.0
 */

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

 public class Primitiva{
    
    private int[]nums;

    public Primitiva(int cantidad_nums){
        if(cantidad_nums>5 && cantidad_nums<11){
            nums=new int[cantidad_nums];
            generarNumerosAleatorios();
        }
    }

    private void generarNumerosAleatorios() {
        Random random = new Random();
        Set<Integer> numerosGenerados = new HashSet<>();
        int i = 0;
        while (numerosGenerados.size() < nums.length) {
            int numero = random.nextInt(49) + 1;
            if (!numerosGenerados.contains(numero)) {
                numerosGenerados.add(numero);
                nums[i++] = numero;
            }
        }
    }

    public int getNum(int d) {
        return this.nums[d];
    }
        

    @Override
    public String toString() {
        String s="( ";
        for (int i=0; i<nums.length; i++)
            s=s+String.format("%d ", this.getNum(i));
        return s+")";
    }



}