import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class TestTablero_v6 {

	public static void main(String[] args) {
		String entrada= JOptionPane.showInputDialog("Filas:");
		int filas=Integer.parseInt(entrada);

		String salida=String.format("Has elegido %d filas", filas);
        JOptionPane.showMessageDialog(null, salida);

		Tablero_v6 t = new Tablero_v6(filas);

		JFrame app = new JFrame("Tablero");

		app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		app.setBounds(100, 100, 500, 600);
		app.add(t);
		app.setVisible(true);
	}
}