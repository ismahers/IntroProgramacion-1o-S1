import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Random;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/** Clase que crea un tablero con todas las condidiones y ampliaciones del juego
 * @author Ana Fernández, Ismael Hernández y Javier Sánchez
 */
public class Tablero_v7 extends JPanel {
    private int[][] tablero; // Matriz que más adelante contendrá los números del tablero
    private int filas=9, columnas=9; // Guarda el número de columnas y de filas máximo
    private int tamaño = 50; // Guarda el tamaño de las casillas (el lado de los cuadrados del tablero)
    private int mX = 15, mY=50; // Guardan las coordenadas donde se ubica la primera casilla (arriba a la izquierda)
    private int vidas = 5; // Número inicial de vidas
    private int movimientosPosibles; // Inicializamos la variable de movimientos posibles
    private boolean primerClick = true; // Para seguir el estado de las casillas
    private int x_1 = -1, y_1 = -1; // Para recordar la casilla anterior seleccionada
    private int usosAñadirFila=5; // Guarda el número de veces que se puede pulsar el botón de añadir filas
    private int puntos=0; // Almacena los puntos del usuario
    private int usosPistas=5; // Guarda el número de veces que se puede pulsar el botón de añadir filas

    /** Constructor 
     * @param filas_usuario se crea un tablero con 9 filas y 9 columnas siempre pero solo albergan valor aquellas que esten dentro del intervalo establecido por filas_usuario
     */
    public Tablero_v7 (int filas_usuario) {
        tablero = new int[filas][columnas];
        Random rand = new Random();
        for (int i = 0; i < filas_usuario; i++) {
            for (int j = 0; j < columnas; j++) {
                tablero[i][j] = rand.nextInt(9) + 1;
            }
        }
        // Calculamos los movimientos posibles al inicio del juego
        movimientosPosibles = calcularMovimientosPosibles();
        addMouseListener(new MouseHandler());
    }
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        dibujarTablero(g);
        dibujarEstado(g);
    }
    /** Método para dibujar las casillas del tablero junto con los números que contienen
     */
    private void dibujarTablero(Graphics g) {
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                int x = mX + j * tamaño;
                int y = mY + i * tamaño;
                
                // El color de la casilla será diferente dependiendo de su situación en la partida
                if (i == x_1 && j == y_1) {
                    g.setColor(new Color(211, 211, 211));
                } else if (tablero[i][j]==0) {
                    g.setColor(Color.gray);
                } else {
                    g.setColor(Color.white);
                }
                g.fillRect(x, y, tamaño, tamaño);
                g.setColor(Color.black);
                g.drawRect(x, y, tamaño, tamaño);

                // Si el número es 0 no se pinta
                if (tablero[i][j] != 0) {
                    g.setFont(new Font("Arial", Font.PLAIN, 30));
                    String num = String.valueOf(tablero[i][j]);
                    g.drawString(num, x+tamaño/3, y+tamaño-15);
                }
            }
        }
    }
    /** Método para dibujar los elementos del tablero que no son casillas (botones y texto)
     */
    private void dibujarEstado(Graphics g) {
        // Muestra las vidas
        g.setFont(new Font("Arial", Font.PLAIN, 20));
        g.setColor(Color.red);
        g.drawString("Vidas: " + vidas, 10, 30);

        // Muestra los movimientos posibles en verde oscuro en la esquina superior derecha
        g.setColor(new Color(0, 128, 0)); // Verde oscuro
        g.drawString("Movimientos posibles: " + movimientosPosibles, 140, 30);

        // Muestra el botón para añadir filas
        g.setColor(new Color(245, 0, 135));
        g.fillRect(430, 5, 35, 35);
        g.setColor(Color.white);
        g.setFont(new Font("Arial", Font.PLAIN, 40));
        g.drawString("+", 435, 35);
        g.setFont(new Font("Arial", Font.PLAIN, 15));
        g.drawString(usosAñadirFila+"", 432, 38);

        // Muestra los puntos
        g.setColor(Color.black);
        g.setFont(new Font("Arial", Font.PLAIN, 20));
        g.drawString("Puntuación: "+puntos, 180, 530);

        // Muestra el botón de movimientos posibles
        g.setColor(Color.lightGray);
        g.fillRect(15, 510, 40, 40);
        g.setColor(Color.black);
        g.setFont(new Font("Arial", Font.PLAIN, 35));
        g.drawString("?", 25, 545);

        // Muestra el botón para pedir pistas
        g.setColor(new Color(173, 216, 230));
        g.fillRect(425, 510, 40, 40);
        g.setColor(Color.gray);
        g.fillRect(440, 535, 10, 10);
        g.setColor(new Color(255, 255, 0));
        g.fillRoundRect(433, 513, 25, 25, 25, 25);
        g.setColor(Color.black);
        g.setFont(new Font("Arial", Font.PLAIN, 15));
        g.drawString(usosPistas+"", 427, 548);
    }
    /** Clase que se encarga de controlar los eventos relacionados con los clicks del ratón, extrayendo las coordenadas del click y decidiendo qué hacer en cada caso
     */
    private class MouseHandler extends MouseAdapter {
        public void mousePressed(MouseEvent e) {
            if (e.getX()>=mX&&e.getX()<mX+columnas*tamaño&&
                e.getY()>=mY&&e.getY()<mY+filas*tamaño) {
                    
                int y_2 =(e.getX()-mX)/tamaño;
                int x_2 =(e.getY()-mY)/tamaño;

                // El primer click sirve para seleccionar una casilla
                if (primerClick) {
                    if (tablero[x_2][y_2]!=0) {
                        x_1=x_2;
                        y_1=y_2;
                        primerClick=false;  
                    }
                    repaint();
                } else {
                    // En el segundo click se evaluarán las condiciones para eliminar ambas casillas y sumar puntos (o restar una vida)
                    if (x_2 != x_1 || y_2 != y_1) {
                        System.out.printf("Coordenadas seleccionadas: (%d,%d) y (%d,%d)%n", x_1, y_1, x_2, y_2);
                        System.out.printf("Números seleccionados: %d y %d%n", tablero[x_1][y_1], tablero[x_2][y_2]);
                        if (sumaPuntos(y_1, y_2, x_1, x_2) > 0) {
                            puntos += sumaPuntos(y_1, y_2, x_1, x_2);
                            tablero[x_1][y_1] = 0;
                            tablero[x_2][y_2] = 0;
                            System.out.println("Movimiento válido.");
                        } else {
                            vidas--;
                            System.out.println("Movimiento inválido. Vidas restantes: " + vidas);
                            if (vidas<=0) {
                                JOptionPane.showMessageDialog(null, "Game Over!\n");
                                System.exit(0);
                            }
                        }

                        // Si quedan filas de ceros las elimina
                        int minX = Math.min(x_1, x_2);
                        int maxX = Math.max(x_1, x_2);
                        if (filaDeCeros(maxX)) {
                            eliminarFila(maxX);
                        }
                        if (filaDeCeros(minX)) {
                            eliminarFila(minX);
                        }

                        // Después de cada movimiento se recalculan los movimientos posibles
                        movimientosPosibles = calcularMovimientosPosibles();
                        repaint();

                        // Si no se puede hacer nada más el juego se acaba
                        if (((movimientosPosibles == 0) && (usosAñadirFila == 0)) || (numerosRestantes() == 0)) {
                            JOptionPane.showMessageDialog(null, "Ha terminado la partida, has obtenido " + puntos + " puntos.");
                            System.exit(0);
                        }

                        // Se vuelve al primer click
                        x_1 = -1;
                        y_1 = -1;
                        primerClick=true;
                    }
                }
                repaint();
            }
            // Si se pulsa el botón de añadir números al tablero y hay suficiente espacio y usos restantes se añaden
            else if ((e.getX() >= 430 && e.getX() <= 470)&&(e.getY() >= 5 && e.getY() <= 45)) {
                if ((numerosRestantes() <= casillasEnBlanco()) && (usosAñadirFila > 0)) {
                    añadeNumeros();
                    usosAñadirFila--;
                    movimientosPosibles = calcularMovimientosPosibles();
                    repaint();  
                }
                else JOptionPane.showMessageDialog(null, "En estos momentos no es posible añadir números al tablero.");
            }
            // Si se pulsa el botón de movimientos posibles se muestran todos los movimientos posibles
            else if ((e.getX() >= 15 && e.getX() <= 55)&&(e.getY() >= 510 && e.getY() <= 550)) {
                JOptionPane.showMessageDialog(null, movimientosPosibles());
            }
            // Si se pulsa el botón de la pista y quedan usos restantes se dará una pista
            else if ((e.getX() >= 425 && e.getX() <= 465)&&(e.getY() >= 510 && e.getY() <= 550)) {
                if ((movimientosPosibles > 0) && (usosPistas > 0)) {
                    String pista = "";
                    Random rand = new Random();
                    int multiplicador = rand.nextInt(movimientosPosibles);
                    int primerCaracter;
                    if (multiplicador > 9) primerCaracter = 3 + (19*9 + 1) + 20*(multiplicador-9);
                    else primerCaracter = 3 + 19*multiplicador;
                    for (int i=primerCaracter; i<=primerCaracter+14; i++) {
                        pista += movimientosPosibles().charAt(i);
                    }
                    JOptionPane.showMessageDialog(null, "Movimiento posible: " + pista);
                    usosPistas--;
                    repaint();  
                }
                else JOptionPane.showMessageDialog(null, "En estos momentos no es posible dar una pista.");
            }
            // Si se pulsa en cualquier otro lugar se mostrará un mensaje
            else JOptionPane.showMessageDialog(null, "Clic fuera del tablero.");
        }
    }
    /**
     * Método que calcula todos los movimentos posibles
     * @return número de movimientos posibles
     */
    private int calcularMovimientosPosibles() {
        int movimientos = 0;
        for (int x1 = 0; x1 < filas; x1++) {
            for (int y1 = 0; y1 < columnas; y1++) {
                if (tablero[x1][y1] != 0) { // Verifica solo celdas no vacías
                    for (int x2 = 0; x2 < filas; x2++) {
                        for (int y2 = 0; y2 < columnas; y2++) {
                            if ((x1 != x2 || y1 != y2) && tablero[x2][y2] != 0) {
                                // Comprueba si se puede eliminar según las condiciones
                                if (sumaPuntos(y1, y2, x1, x2) > 0) {
                                    movimientos++; // Cuenta los movimientos posibles
                                }
                            }
                        }
                    }
                }
            }
        }
        return movimientos/2;
    }
    /** Método que comprueba la vañidez de una jugada
     * @param y1 coordenada y del num1
     * @param y2 coordenada y del num2
     * @param x1 coordenada x del num1
     * @param x2 coordenada x del num2
     * @return int: si la jugada es válida --> número de puntos que suma dicha jugada; si la jugada no es válida --> -1
     */
    public int sumaPuntos(int y1, int y2, int x1, int x2) {
        int puntuacion = 0;
        // Verificación básica de coordenadas
        if (x1 < 0 || x2 < 0 || y1 < 0 || y2 < 0 || x1 >= filas || x2 >= filas || y1 >= columnas || y2 >= columnas) return -1;
        
        // Verifica que las coordenadas no sean las mismas
        if (x1 == x2 && y1 == y2) {
            return -1; // Si se selecciona la misma casilla dos veces, la jugada no es válida
        }

        // Verifica que las celdas no esten vacías
        if (tablero[x1][y1] == 0 || tablero[x2][y2] == 0) {
            return -1;
        }

        // Verifica que los números sean iguales o sumen 10
        if (tablero[x1][y1] != tablero[x2][y2] && tablero[x1][y1] + tablero[x2][y2] != 10) {
            return -1; // Si no son iguales ni suman 10, la jugada no es válida
        }

        // Verifica que no haya números entre ellos en la misma fila, columna o diagonal
        // Caso 1: En la misma fila
        if (x1 == x2) {
            int minY = Math.min(y1, y2);
            int maxY = Math.max(y1, y2);
			// Verifica que no haya números entre los dos en la misma fila
            for (int j = minY + 1; j < maxY; j++) {
                if (tablero[x1][j] != 0) return -1;
                puntuacion += 2;
            }
            return puntuacion + 1;
        }

        // Caso 2: En la misma columna
        if (y1 == y2) {
            int minX = Math.min(x1, x2);
            int maxX = Math.max(x1, x2);
			// Verifica que no haya números entre los dos en la misma columna
            for (int i = minX + 1; i < maxX; i++) {
                if (tablero[i][y1] != 0) return -1;
                puntuacion += 2;
            }
            return puntuacion + 1;
        }

        // Caso 3: Diagonal (izquierda-arriba a derecha-abajo)
        if (Math.abs(x1 - x2) == Math.abs(y1 - y2)) {
            // Verifica que no haya números entre los dos en la diagonal
            int dx = (x1 < x2) ? 1 : -1;
            int dy = (y1 < y2) ? 1 : -1;

            int i = x1 + dx;
            int j = y1 + dy;
            while (i != x2 && j != y2) {
                if (tablero[i][j] != 0) return -1;
                puntuacion += 4;
                i += dx;
                j += dy;
            }
            return puntuacion + 1;
        }

        // Caso 4: En filas diferentes pero sin estar en la misma columna o fila
        if (Math.abs(x1 - x2) == 1) { // Aseguramos que estamos en filas consecutivas
            int minX = Math.min(x1, x2);
            int maxX = Math.max(x1, x2);
            int minY;
            int maxY;
            if (minX == x1) {
                minY = y1;
                maxY = y2;
            }
            else {
                minY = y2;
                maxY = y1;
            }
			
			// Verificamos que no haya ceros entre el último número de la fila actual
            // y el primer número de la siguiente fila
            for (int i = minY + 1; i < columnas; i++) {
                // Si hay un número diferente de cero, no es válido
				if (tablero[minX][i] != 0) {
					return -1;
				}
                puntuacion += 3;
            }
            for (int i = 0; i < maxY; i++) {
                // Si hay un número diferente de cero, no es válido
				if (tablero[maxX][i] != 0) {
					return -1;
				} 
                puntuacion += 3;
            }
            
			return puntuacion + 1; // Si no hay números entre los dos, la jugada es válida
        }
        return -1; // Si no hay números entre los dos, la jugada es válida
    }
    /** Método que comprueba si la fila en cuestión es de ceros o tiene algún número diferente (si está vacía o no)
     * @return boolean: true --> si la fila está vacía; false --> si la fila contiene algún número que no sea 0
     */
    public boolean filaDeCeros(int fila) {
        for (int j=0; j<columnas; j++) {
                if (tablero[fila][j] != 0) return false;
        }
        return true;
    }
    /** Método que elimina la fila seleccionada y mueve las de debajo para ocupar el hueco libre
     */ 
    public void eliminarFila(int fila) {
        for (int i=fila; i<filas-1; i++) {
            for (int j=0; j<columnas; j++) {
                tablero[i][j] = tablero[i+1][j];
            }
        } 
        for (int j=0; j<columnas; j++) {
            tablero[filas-1][j] = 0;
        }
    }
    /** Método que devuelve la posición (fila y columna) en la que se encuentra la primera
     * casilla igual a 0 después del último número que se encuentra en el teclado.
     * @return vector con vector[0]=fila vector[1]=columna
     */
    public int[] primeraPos() {
        // Inicializamos a -1 para saber si no encontramos números
        int f=-1, c=-1;
        for (int i=0; i<filas; i++) {
            for (int j=0; j<columnas; j++) {
                if (tablero[i][j]!=0) {
                    f=i;
                    c=j;
                }
            }
        }
        if (f==-1) {
            f=0;
            c=0;
        } else if (c==columnas-1) {
            f=f+1;
            c=0;
        } else {
            c=c+1;

        }
        int[] ultimaPos={f, c};
        return ultimaPos;
    }
    /** Método que devuelve el número de números distintos de cero que quedan en el tablero
     */
    public int numerosRestantes() {
        int cont = 0;
        for (int i=0; i<filas; i++) {
            for (int j=0; j<columnas; j++) {
                if (tablero[i][j]!=0) cont++;
            }
        } 
        return cont;
    }
    /** Copia y almacena todos los número que quedan en el teclado en un vector.
     * @return vector con las condiciones anteriores
     */
    public int[] copiaNum() {
        int[] copiaNum= new int[numerosRestantes()];
        int k=0;
        for (int i=0; i<filas && k<copiaNum.length; i++) {
            for (int j=0; j<columnas && k<copiaNum.length; j++) {
                if (tablero[i][j]!=0) {
                    copiaNum[k]=tablero[i][j];
                    k++;
                }
            }
        }
        return copiaNum;
    }
    /** Método que añade tantos números al tablero como números distintos de cero queden en ese momento
     *  Los números que añade son los mismos que quedan y en su mismo orden
     * */ 
    public void añadeNumeros() {
        int[] num=copiaNum();
        int f=primeraPos()[0];
        int c=primeraPos()[1];
        int k=0;
        while (f<filas && k<num.length) {
            if (k!=0) c=0;
            while (c<columnas && k<num.length) {
                tablero[f][c]=num[k];
                k++;
                c++;
            }
            f++;
        }
    }
    /** Copia y almacena todos los número que quedan en el teclado en un vector.
     * @return vector con las condiciones anteriores
     */
    public int casillasEnBlanco() {
        int cont=0;
        int f=primeraPos()[0];
        int c=primeraPos()[1];
        for (; f<filas; f++) {
            int j=(f==primeraPos()[0])?c:0;
            for (; j<columnas; j++) {
                if (tablero[f][j]==0) cont++;
            }
        }
        return cont;
    }
    /** Método que comprueba si una jugada ya ha sido almacenada y contabilizada. Para comprobarlo expresamos todas
     * las coordenadas como una suma (cambiando los indices de como lo hacemos en el método de movimientosPosibles).
     * @param y1 coordenada y del num1
     * @param y2 coordenada y del num2
     * @param x1 coordenada x del num1
     * @param x2 coordenada x del num2
     * @param vector vector donde están almacenados la suma equivalente a todos los movimientos posibles encontrados por el momento
     * @return boolean: true --> si el movimiento ya está contabilizado; false --> si el movimiento no está contabilizado
     */
    private boolean esDiferente(int y1, int y2, int x1, int x2, int[] vector) {
        int suma=y2*1000+y1*100+x2*10+x1;
        for (int i=0; i<vector.length; i++) {
            if (vector[i]==suma) return true;
        }
        return false;
    }
    /** Método que guarda en un String todos lo movimiento posibles
     * @return String
     */
    private String movimientosPosibles() {
        String todosMov= "";
        int[] prevMov= new int[calcularMovimientosPosibles()];
        int index=0;
        for (int x1 = 0; x1 < filas; x1++) {
            for (int y1 = 0; y1 < columnas; y1++) {
                if (tablero[x1][y1] != 0) { // Verifica solo celdas no vacías
                    for (int x2 = 0; x2 < filas; x2++) {
                        for (int y2 = 0; y2 < columnas; y2++) {
                            if ((x1 != x2 || y1 != y2) && tablero[x2][y2] != 0) {
                                // Comprueba si se puede eliminar según las condiciones
                                if (sumaPuntos(y1, y2, x1, x2) > 0) {
                                    if (!esDiferente(y1, y2, x1, x2, prevMov)) {
                                        int suma=y1*1000+y2*100+x1*10+x2;
                                        prevMov[index]=suma;
                                        index++;
                                        todosMov+=String.format("%d: (%d, %d) - (%d, %d)\n", index, x1+1, y1+1, x2+1, y2+1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return todosMov;
    }
}