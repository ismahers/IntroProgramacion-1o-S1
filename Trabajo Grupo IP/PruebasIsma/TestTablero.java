import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class TestTablero {

	public static void main(String[] args) {
		String entrada= JOptionPane.showInputDialog("Filas:");
		int filas=Integer.parseInt(entrada);

		String salida=String.format("Has elegido %d filas", filas);
        JOptionPane.showMessageDialog(null, salida);

		int columnas=9;

		int[][] numeros=new int[filas][columnas];
		for(int j=0; j<columnas; j++) {
			for(int i=0; i<filas; i++) {
				numeros[i][j] = (int)(Math.random()*9)+1;
			}
		}

		Tablero t = new Tablero(filas, columnas, numeros);

		JFrame app = new JFrame("Tablero");

		app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		app.setBounds(100, 100, 500, 550);
		app.add(t);
		app.setVisible(true);
	}
}
