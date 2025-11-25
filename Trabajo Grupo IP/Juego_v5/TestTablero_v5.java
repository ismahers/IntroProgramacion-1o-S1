import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class TestTablero_v4 {

	public static void main(String[] args) {
		String entrada= JOptionPane.showInputDialog("Filas:");
		int filas=Integer.parseInt(entrada);

		String salida=String.format("Has elegido %d filas", filas);
        JOptionPane.showMessageDialog(null, salida);

		Tablero_v4 t = new Tablero_v4(filas);

		JFrame app = new JFrame("Tablero");

		app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		app.setBounds(100, 100, 500, 550);
		app.add(t);
		app.setVisible(true);
	}
}