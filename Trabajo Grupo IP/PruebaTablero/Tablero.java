import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JOptionPane;
import javax.swing.JPanel;


public class Tablero extends JPanel  {

	// Declaramos las variables que vamos a utilizar
	int filas=10; // Número de filas (empieza en el número máximo que estas pueden alcanzar)
	int columnas=9; // Número de columnas
	int x1=15; // Coordenada x de la esquina superior izquierda del primer cuadrado
	int y1=50; // Coordenada y de la esquina superior izquierda del primer cuadrado
	int tamaño=50; // Lado de los cuadrados
	int x_1=-1; // Variable que usaremos más adelante (empieza en -1 para no dar problemas)
	int y_1=-1; // ""
	int x_2=-1; // ""
	int y_2=-1; // ""
	int[][] numeros=new int[filas][columnas]; // Matriz con numeros aleatorios (mismas dimensiones que el tablero)

	// Constructores
	Tablero(int filas, int columnas, int[][] numeros) {
		
		// Utilizamos setFilas para transferir la variable del método main
		setFilas(filas);

		// Creamos los números aleatorios de la matriz
		for(int j=0; j<columnas; j++) {
			for(int i=0; i<filas; i++) {
				this.numeros[i][j] = numeros[i][j];
			}
		}

		// Añadimos el 'escuchador' de ratón
		addMouseListener(new MouseHandler());
	}

	// Declaramos el método setFilas que transfiere la variable filas del main al objeto tablero
	public void setFilas(int filas) {
		this.filas=filas;
	}

	// Método para pintar el tablero
	public void paintComponent(Graphics g) {
		super.paintComponent(g);

		// Comenzamos pintando los cuadrados de alrededor de los números
		// Ponemos el color blanco por defecto
		g.setColor(Color.white);

		// Bucle for que pinta tantas filas de cuadrados como la variable filas diga
		// Nota: Los rectángulos reciben 4 parámetros, las coordenadas x e y de su esquina superior izquierda, su base y su altura (en ese orden)
		for(int i=0; i<filas; i++){
			for(int j=0; j<columnas; j++){

				// Pintamos aparte el último cuadrado en el que el ratón haya pinchado (siempre y cuando no esté ya eliminado)
				if ((i==x_2 && j==y_2)&&(numeros[i][j]!=0)) {
					// Seleccionamos el color gris claro
					g.setColor(Color.lightGray);
					// Pintamos el cuadrado
					g.fillRect(x1+j*tamaño, y1+i*tamaño, tamaño, tamaño);
					// Dejamos el color como estaba
					g.setColor(Color.white);
				}

				// Pintamos aparte los cuadrados que contengan el número 0 (es decir, que hayan sido eliminados)
				else if (numeros[i][j]==0) {
					// Seleccionamos el color gris oscuro
					g.setColor(Color.gray);
					// Pintamos el cuadrado
					g.fillRect(x1+j*tamaño, y1+i*tamaño, tamaño, tamaño);
					// Dejamos el color como estaba
					g.setColor(Color.white);
				}

				// Pintamos el resto de cuadrados de blanco
				else g.fillRect(x1+j*tamaño, y1+i*tamaño, tamaño, tamaño);
			}
		}

		// Pintamos ahora las líneas que bordean los cuadrados
		// Nota: las líneas reciben 4 parámetros, las coordenadas x e y de su primer punto y las de su último punto (en ese orden)
		g.setColor(Color.black);

		//Líneas verticales (pinta tantas como columnas+1 indique)
		for(int j=0; j<=columnas; j++){
			g.drawLine(x1+j*tamaño, y1, x1+j*tamaño, y1+filas*tamaño);
		}

		// Líneas horizontales (pinta tantas como líneas+1 indique)
		for(int i=0; i<=filas; i++){
			g.drawLine(x1, y1+i*tamaño, x1+columnas*tamaño, y1+i*tamaño);
		}
	
		// Pintamos ahora los números (este código se puede reutilizar para el texto)
		// Nota: el téxto recibe 4 parámetros, la cadena String que va a pintar y sus coordenadas x e y (en ese orden)

		// Seleccionamos la fuente y el tamaño de letra
		Font fuente = new Font("Arial", Font.PLAIN, 30);
		// Aplicamos la fuente y el tamaño que seleccionamos anteriormente
		g.setFont(fuente);
		// Seleccionamos el color negro
		g.setColor(Color.black);
		
		// Bucle for que pinta un número extraído de la matriz random por cada una de las casillas
		// (una vez sepamos con seguridad el tamaño de las casillas, modificaremos la posición para que queden centrados)
		for(int i=0; i<filas; i++){
			for(int j=0; j<columnas; j++){

				// Metemos un condicional para que no pinte los números que sean 0 (es decir, que ya hayan sido eliminados)
				if (numeros[i][j]!=0) {
					// Creamos un objeto String que contiene el número en la posición [i][j] de la matriz
					String cadenaNumero = numeros[i][j]+"";
					// Lo dibujamos
					g.drawString(cadenaNumero, x1+j*tamaño+tamaño/2, y1+i*tamaño+tamaño/2);
				}
			}
		}
	}	

	// Aquí introducimos las condiciones para que dos números sean eliminados

	// Método para verificar si los números son válidos para ser eliminados
    public static boolean esValido(int y1, int y2, int x1, int x2, int[][] tablero) {
        // Verifica que los números sean iguales o sumen 10
        if (tablero[x1][y1] != tablero[x2][y2] && tablero[x1][y1] + tablero[x2][y2] != 10) {
            return false; // Si no son iguales ni suman 10, la jugada no es válida
        }

        // Verifica que no haya números entre ellos en la misma fila, columna o diagonal
        // Caso 1: En la misma fila
        if (x1 == x2) {
            // Verifica que no haya números entre los dos en la misma fila
            if (y1 > y2) {
                for (int i = y1 - 1; i > y2; i--) {
                    if (tablero[x1][i] != 0) return false;
                }
            } else {
                for (int i = y1 + 1; i < y2; i++) {
                    if (tablero[x1][i] != 0) return false;
                }
            }
            return true;
        }

        // Caso 2: En la misma columna
        if (y1 == y2) {
            // Verifica que no haya números entre los dos en la misma columna
            if (x1 > x2) {
                for (int i = x1 - 1; i > x2; i--) {
                    if (tablero[i][y1] != 0) return false;
                }
            } else {
                for (int i = x1 + 1; i < x2; i++) {
                    if (tablero[i][y1] != 0) return false;
                }
            }
            return true;
        }

        // Caso 3: Diagonal (izquierda-arriba a derecha-abajo)
        if (Math.abs(x1 - x2) == Math.abs(y1 - y2)) {
            // Verifica que no haya números entre los dos en la diagonal
            int dx = (x1 < x2) ? 1 : -1;
            int dy = (y1 < y2) ? 1 : -1;

            int i = x1 + dx;
            int j = y1 + dy;
            while (i != x2 && j != y2) {
                if (tablero[i][j] != 0) return false;
                i += dx;
                j += dy;
            }
            return true;
        }

        // Caso 4: En filas diferentes pero sin estar en la misma columna o fila
        if (x1 + 1 == x2) { // Aseguramos que estamos en filas consecutivas
            // Verificamos que no haya ceros entre el último número de la fila actual
            // y el primer número de la siguiente fila
            for (int i = y1 + 1; i < tablero[0].length; i++) {
                if (tablero[x1][i] != 0) return false; // Si hay un número diferente de cero, no es válido
            }
            for (int i = 0; i < y2; i++) {
                if (tablero[x2][i] != 0) return false; // Si hay un número diferente de cero, no es válido
            }
            return true; // Si no hay números entre los dos, la jugada es válida
        }
        return false; // Si no se cumplen ninguna de las condiciones anteriores

    }

	// Clase privada para capturar los eventos del ratón
	private class MouseHandler extends MouseAdapter {

		// Cada vez que el ratón haga click, pasará lo que ponga dentro de este método
		// Aquí utilizaremos las variables x_1, x_2, y_1 e y_2 declaradas al principio
		// Nota: x_2 e y_2 serán las coordenadas del último click del ratón
		// Nota: x_1 e y_1 almacenarán las coordenadas del penúltimo click del ratón
		public void mouseClicked (MouseEvent e) {

			// Introducimos en las variables x_2 e y_2 las coordenadas del click del ratón
			x_2 = ((e.getY()-y1)/tamaño);
			y_2 = ((e.getX()-x1)/tamaño);

			System.out.printf("Coordenadas: %d %d", x_2, y_2);
			System.out.println();
			System.out.printf("Número %d", numeros[x_2][y_2]);
			System.out.println();

			// Comprobamos si el número asignado a las coordenadas x_2 e y_2 y el asignado a las coordenadas x_1 e y_1 cumplen
			// las condiciones para ser eliminados (el primer condicional está puesto para evitar errores con el valor inicial -1)
			if (x_1>0 && y_1>0){
				if (esValido(y_1, y_2, x_1, x_2, numeros)) {
					// Si los números cumplen las condiciones, ambos pasan a ser 0
					numeros[x_1][y_1]=0;
					numeros[x_2][y_2]=0;
				}
			}

			// Almacenamos las coordenadas de este último click en las variables x_1 e y_1 para utilizarlas en el siguiente
			x_1 = x_2;
			y_1 = y_2;

			// Por último, cada vez que el ratón haga click, se repintará el tablero entero
			// Es decir, volverá a ejecutar el método paintComponent (líneas 47 - 122)
			repaint();
		}

	}
}


