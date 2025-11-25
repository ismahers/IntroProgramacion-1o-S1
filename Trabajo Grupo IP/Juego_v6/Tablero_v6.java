import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Random;

import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class Tablero_v6 extends JPanel {
    private int[][] tablero;
    private int filas=9, columnas=9;
    private int tamaño = 50;
    private int mX = 15, mY=50;
    private int vidas = 5; // Número inicial de vidas
    private int movimientosPosibles; // Inicializamos la variable de movimientos posibles
    private boolean primerClick = true; // Para seguir el estado de las casillas
    private int x_1 = -1, y_1 = -1; // Para recordar la casilla anterior seleccionada
    private int usosAñadirFila=5;
    private int puntos=0;
    private int usosPistas=5;

    /** Constructor 
     * @param filas_usuario se crea un tablero con 8 filas y 9 columnas siempre pero solo albergan valor aquellas que esten dentro del intervalor establecido por filas_usuario
     */
    public Tablero_v6(int filas_usuario) {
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

    private void dibujarTablero(Graphics g) {
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                int x = mX + j * tamaño;
                int y = mY + i * tamaño;
                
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

                if (tablero[i][j] != 0) {
                    g.setFont(new Font("Arial", Font.PLAIN, 30));
                    String num = String.valueOf(tablero[i][j]);
                    g.drawString(num, x+tamaño/3, y+tamaño-15);
                }
            }
        }
    }
    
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
        g.setColor(new Color(255, 255, 0));
        g.fillRect(435, 515, 20, 20);
        g.setColor(Color.gray);
        g.fillRect(440, 535, 10, 10);
        g.setColor(Color.black);
        g.setFont(new Font("Arial", Font.PLAIN, 15));
        g.drawString(usosPistas+"", 427, 548);
    }

    private class MouseHandler extends MouseAdapter {
        public void mousePressed(MouseEvent e) {
            if (e.getX()>=mX&&e.getX()<mX+columnas*tamaño&&
                e.getY()>=mY&&e.getY()<mY+filas*tamaño) {
                    
                int y_2 =(e.getX()-mX)/tamaño;
                int x_2 =(e.getY()-mY)/tamaño;

                if (primerClick) {
                    if (tablero[x_2][y_2]!=0) {
                        x_1=x_2;
                        y_1=y_2;
                        primerClick=false;  
                    }
                    repaint();
                } else {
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

                        if (filaDeCeros(x_2)) {
                            eliminarFila(x_2);
                        }
                        if (filaDeCeros(x_1)) {
                            eliminarFila(x_1);
                        }

                        movimientosPosibles = calcularMovimientosPosibles();
                        repaint();

                        if (((movimientosPosibles == 0) && (usosAñadirFila == 0)) || (numerosRestantes() == 0)) {
                            JOptionPane.showMessageDialog(null, "Ha terminado la partida, has obtenido " + puntos + " puntos.");
                            System.exit(0);
                        }

                        x_1 = -1;
                        y_1 = -1;
                        primerClick=true;
                    }
                }
                repaint();
            }
            else if ((e.getX() >= 430 && e.getX() <= 470)&&(e.getY() >= 5 && e.getY() <= 45)) {
                if ((numerosRestantes() <= casillasEnBlanco()) && (usosAñadirFila > 0)) {
                    añadeNumeros();
                    usosAñadirFila--;
                    movimientosPosibles = calcularMovimientosPosibles();
                    repaint();  
                }
                else JOptionPane.showMessageDialog(null, "En estos momentos no es posible añadir números al tablero.");
            }
            else if ((e.getX() >= 15 && e.getX() <= 55)&&(e.getY() >= 510 && e.getY() <= 550)) {
                JOptionPane.showMessageDialog(null, movimientosPosibles());
            }
            else if ((e.getX() >= 425 && e.getX() <= 465)&&(e.getY() >= 510 && e.getY() <= 550)) {
                if ((movimientosPosibles > 0) && (usosPistas > 0)) {
                    JOptionPane.showMessageDialog(null, "Movimiento posible: " + pista());
                    usosPistas--;
                    repaint();  
                }
                else JOptionPane.showMessageDialog(null, "En estos momentos no es posible dar una pista.");
            }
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
     * @return si la jugada es válida --> número de puntos que suma dicha jugada; si la jugada no es válida --> -1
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
			
			// Verificamos que no haya ceros entre el último número de la fila actual
            // y el primer número de la siguiente fila
            for (int i = y1 + 1; i < columnas; i++) {
                // Si hay un número diferente de cero, no es válido
				if (tablero[x1][i] != 0) {
					return -1;
				}
                puntuacion += 3;
            }
            for (int i = 0; i < y2; i++) {
                // Si hay un número diferente de cero, no es válido
				if (tablero[x2][i] != 0) {
					return -1;
				} 
                puntuacion += 3;
            }
            
			return puntuacion + 1; // Si no hay números entre los dos, la jugada es válida
        }
        return -1; // Si no hay números entre los dos, la jugada es válida
    }
    
    /** Método que comprueba si la fila en cuestion es de ceros o tiene algún número diferente (si está vacía o no)
     * @return true --> si la fila está vacía; false --> si la fila contiene algún número que no sea 0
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
    /** Método que devuelve la fila en la que se encuentra el último número distinto de cero
     */
    public int[] ultimaPos() {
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
        int f=ultimaPos()[0];
        int c=ultimaPos()[1];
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
        /* for (int k = 0; k < num.length; k++) {
            tablero[f][c]=num[k];
            if (c==columnas-1) {
                c=0;
                f=f+1;
            } else {
                c=c+1;
            }
        } */
    }
    /** Método que devuelve el número de casillas con ceros que quedan tras la última casilla distinta de cero
     */ 
    public int casillasEnBlanco() {
        int cont=0;
        int f=ultimaPos()[0];
        int c=ultimaPos()[1];
        for (; f<filas; f++) {
            int j=(f==ultimaPos()[0])?c:0;
            for (; j<columnas; j++) {
                if (tablero[f][j]==0) cont++;
            }
        }
        return cont;
    }

    public String movimientosPosibles(){
        String cadena = "Jugadas posibles:\n";
        int contador = 1;
        for (int i=0; i<filas; i++) {
            for (int j=0; j<columnas; j++) {
                if (horizontal(i, j).length()>0) {
                    cadena = cadena + String.format("%d: %s ", contador, horizontal(i, j));
                    contador++;
                }
                if (vertical(i, j).length()>0) {
                    cadena = cadena + String.format("%d: %s ", contador, vertical(i, j));
                    contador++;
                }
                if (diagonalHaciaArriba(i, j).length()>0) {
                    cadena = cadena + String.format("%d: %s ", contador, diagonalHaciaArriba(i, j));
                    contador++;
                }
                if (diagonalHaciaAbajo(i, j).length()>0) {
                    cadena = cadena + String.format("%d: %s ", contador, diagonalHaciaAbajo(i, j));
                    contador++;
                }
                if (diferenteFila(i, j).length()>0) {
                    cadena = cadena + String.format("%d: %s ", contador, diferenteFila(i, j));
                    contador++;
                }
            }
            cadena += "\n";
        }
        return cadena;
    }

    public String pista() {
        String cadena = "";
        for (int i=0; i<filas; i++) {
            for (int j=0; j<columnas; j++) {
                cadena = cadena + horizontal(i, j);
                if (cadena.length()>0) break;
                cadena = cadena + vertical(i, j);
                if (cadena.length()>0) break;
                cadena = cadena + diagonalHaciaArriba(i, j);
                if (cadena.length()>0) break;
                cadena = cadena + diagonalHaciaAbajo(i, j);
                if (cadena.length()>0) break;
                cadena = cadena + diferenteFila(i, j);
                if (cadena.length()>0) break;
            }
            if (cadena.length()>0) break;
        }
        return cadena;
    }

    public String horizontal(int y1, int x1) {
        int x2=x1+1;
        int y2=y1;
        if (x2>=columnas) return "";
        while ((x2<columnas)&&(tablero[y2][x2]==0)){
            x2++;
        }
        if (x2==columnas) return "";
        if (sumaPuntos(x1, x2, y1, y2)>0) return String.format("(%d,%d)-(%d,%d)", x1+1, y1+1, x2+1, y2+1);
        return "";
    }
    public String vertical(int y1, int x1) {
        int x2=x1;
        int y2=y1+1;
        if (y2>=filas) return "";
        while ((y2<filas)&&(tablero[y2][x2]==0)){
            y2++;
        }
        if (y2==filas) return "";
        if (sumaPuntos(x1, x2, y1, y2)>0) return String.format("(%d,%d)-(%d,%d)", x1+1, y1+1, x2+1, y2+1);
        return "";
    }
    public String diagonalHaciaArriba(int y1, int x1) {
        int x2=x1+1;
        int y2=y1-1;
        if (x2>=columnas) return "";
        if (y2<0) return "";
        while ((x2<columnas)&&(y2>=0)&&(tablero[y2][x2]==0)){
            x2++;
            y2--;
        }
        if (x2==columnas) return "";
        if (y2<0) return "";
        if (sumaPuntos(x1, x2, y1, y2)>0) return String.format("(%d,%d)-(%d,%d)", x1+1, y1+1, x2+1, y2+1);
        return "";
    }
    public String diagonalHaciaAbajo(int y1, int x1) {
        int x2=x1+1;
        int y2=y1+1;
        if (x2>=columnas) return "";
        if (y2>=filas) return "";
        while ((x2<columnas)&&(y2<filas)&&(tablero[y2][x2]==0)){
            x2++;
            y2++;
        }
        if (x2==columnas) return "";
        if (y2==filas) return "";
        if (sumaPuntos(x1, x2, y1, y2)>0) return String.format("(%d,%d)-(%d,%d)", x1+1, y1+1, x2+1, y2+1);
        return "";
    }
    public String diferenteFila(int y1, int x1) {
        int x2=0;
        int y2=y1+1;
        if (y2>=filas) return "";
        while ((y2<filas)&&(tablero[y2][x2]==0)) {
            while ((x2<columnas)&&(tablero[y2][x2]==0)) {
                x2++;
            }
            if (x2<columnas) break;
            x2=0;
            y2++;
        }
        if (y2==filas) return "";
        if (sumaPuntos(x1, x2, y1, y2)>0) return String.format("(%d,%d)-(%d,%d)", x1+1, y1+1, x2+1, y2+1);
        return "";
    }
}