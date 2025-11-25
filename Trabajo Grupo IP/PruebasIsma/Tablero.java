import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class Tablero extends JPanel {

    int filas = 8;
    int filas_iniciales = 8;
    int columnas = 9;
    int x1 = 15;
    int y1 = 50;
    int tamaño = 50;
    int x_1 = -1; // Primer número seleccionado
    int y_1 = -1;
    int x_2 = -1; // Segundo número seleccionado
    int y_2 = -1;
    int[][] numeros = new int[filas][columnas];
    int vidas = 5; // Número inicial de vidas
    int movimientosPosibles; // Inicializamos la variable de movimientos posibles
    boolean[][] casillasSeleccionadas = new boolean[filas][columnas]; // Para seguir el estado de las casillas
    int prevX = -1, prevY = -1; // Para recordar la casilla anterior seleccionada
    int usosAñadirFila = 5;

    Tablero(int filas, int columnas, int[][] numeros) {
        setFilas(filas);

        for (int j = 0; j < columnas; j++) {
            for (int i = 0; i < filas; i++) {
                this.numeros[i][j] = numeros[i][j];
            }
        }

        for (int j = 0; j < columnas; j++) {
            for (int i = filas; i < filas_iniciales; i++) {
                this.numeros[i][j] = 0;
            }
        }

        // Calculamos los movimientos posibles al inicio del juego
        movimientosPosibles = calcularMovimientosPosibles(numeros);

        addMouseListener(new MouseHandler());
    }

    public void setFilas(int filas) {
        this.filas = filas;
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Dibujar las casillas del tablero
        for (int i = 0; i < filas_iniciales; i++) {
            for (int j = 0; j < columnas; j++) {
                if (numeros[i][j] == 0) {
                    g.setColor(Color.gray);
                } else if (casillasSeleccionadas[i][j]) {
                    g.setColor(new Color(211, 211, 211)); // Gris muy claro para casillas seleccionadas
                } else {
                    g.setColor(Color.white);
                }
                g.fillRect(x1 + j * tamaño, y1 + i * tamaño, tamaño, tamaño);
            }
        }

        g.setColor(Color.black);
        for (int j = 0; j <= columnas; j++) {
            g.drawLine(x1 + j * tamaño, y1, x1 + j * tamaño, y1 + filas_iniciales * tamaño);
        }
        for (int i = 0; i <= filas_iniciales; i++) {
            g.drawLine(x1, y1 + i * tamaño, x1 + columnas * tamaño, y1 + i * tamaño);
        }

        g.setFont(new Font("Arial", Font.PLAIN, 30));
        g.setColor(Color.black);
        for (int i = 0; i < filas_iniciales; i++) {
            for (int j = 0; j < columnas; j++) {
                if (numeros[i][j] != 0) {
                    g.drawString(String.valueOf(numeros[i][j]),
                            x1 + j * tamaño + tamaño / 3,
                            y1 + i * tamaño + tamaño / 2);
                }
            }
        }

        g.setFont(new Font("Arial", Font.PLAIN, 20));
        g.setColor(Color.red);
        g.drawString("Vidas: " + vidas, 10, 30);

        // Muestra los movimientos posibles en verde oscuro en la esquina superior derecha
        g.setColor(new Color(0, 128, 0)); // Verde oscuro
        g.drawString("Movimientos posibles: " + movimientosPosibles, 140, 30);

        g.setColor(new Color(245, 0, 135));
        g.fillRect(430, 5, 35, 35);
        g.setColor(Color.white);
        g.setFont(new Font("Arial", Font.PLAIN, 40));
        g.drawString("+", 435, 35);
        g.setFont(new Font("Arial", Font.PLAIN, 15));
        g.drawString(usosAñadirFila+"", 432, 38);
    }

    private class MouseHandler extends MouseAdapter {
        public void mousePressed(MouseEvent e) {
            if (e.getX() >= x1 && e.getX() < x1 + columnas * tamaño &&
                e.getY() >= y1 && e.getY() < y1 + filas_iniciales * tamaño) {

                int tempX = (e.getY() - y1) / tamaño;
                int tempY = (e.getX() - x1) / tamaño;

                if (tempX >= 0 && tempX < filas_iniciales && tempY >= 0 && tempY < columnas) {
                    // Si hay una casilla previamente seleccionada, recupera su color original
                    if (prevX != -1 && prevY != -1) {
                        casillasSeleccionadas[prevX][prevY] = false;
                    }

                    // Marca la nueva casilla como seleccionada
                    casillasSeleccionadas[tempX][tempY] = true;
                    prevX = tempX;
                    prevY = tempY;

                    repaint(); // Actualizar la visualización del tablero

                    // Si se está seleccionando un número, guarda las coordenadas
                    if (x_1 == -1 && y_1 == -1) {
                        // Primer clic
                        x_1 = tempX;
                        y_1 = tempY;
                    } else {
                        // Segundo clic
                        x_2 = tempX;
                        y_2 = tempY;

                        System.out.printf("Coordenadas seleccionadas: (%d,%d) y (%d,%d)%n", x_1, y_1, x_2, y_2);
                        System.out.printf("Números seleccionados: %d y %d%n", numeros[x_1][y_1], numeros[x_2][y_2]);

                        if (esValido(y_1, y_2, x_1, x_2, numeros)) {
                            numeros[x_1][y_1] = 0;
                            numeros[x_2][y_2] = 0;
                            System.out.println("Movimiento válido.");
                        } else {
                            vidas--;
                            System.out.println("Movimiento inválido. Vidas restantes: " + vidas);

                            if (vidas <= 0) {
                                JOptionPane.showMessageDialog(null, "¡Has perdido! No te quedan vidas.");
                                System.exit(0);
                            }
                        }

                        // Recalcular los movimientos posibles después de cada jugada
                        movimientosPosibles = calcularMovimientosPosibles(numeros);
                        
                        for (int i=0; i<numeros.length; i++) {
                            if (filaDeCeros(i)) eliminarFila(i);
                        }

                        repaint(); // Actualizar el tablero después del reinicio

                        // Si no hay más movimientos posibles, el juego termina
                        if ((movimientosPosibles == 0) && (usosAñadirFila == 0)) {
                            JOptionPane.showMessageDialog(null, "¡Has perdido! No hay más movimientos posibles.");
                            System.exit(0);
                        }

                        // Reiniciar para el siguiente movimiento
                        x_1 = -1;
                        y_1 = -1;
                        x_2 = -1;
                        y_2 = -1;
                    }
                }
            } else if ((e.getX() >= 430 && e.getX() <= 470) && (e.getY() >= 5 && e.getY() <= 45)) {
                if ((numerosRestantes() <= casillasEnBlanco()) && (usosAñadirFila > 0)) {
                    añadeNumeros();
                    usosAñadirFila --;
                    movimientosPosibles = calcularMovimientosPosibles(numeros);
                    repaint();
                }
                else System.out.println("En estos momentos no se pueden añadir números");
            }
            else System.out.println("Clic fuera del área del tablero.");
        }
    }

    // Método que calcula los movimientos posibles
    private int calcularMovimientosPosibles(int[][] tablero) {
        int movimientos = 0;
        for (int x1 = 0; x1 < tablero.length; x1++) {
            for (int y1 = 0; y1 < tablero[0].length; y1++) {
                if (tablero[x1][y1] != 0) { // Verifica solo celdas no vacías
                    for (int x2 = 0; x2 < tablero.length; x2++) {
                        for (int y2 = 0; y2 < tablero[0].length; y2++) {
                            if ((x1 != x2 || y1 != y2) && tablero[x2][y2] != 0) {
                                // Comprueba si se puede eliminar según las condiciones
                                if (esValido(y1, y2, x1, x2, tablero)) {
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

    public static boolean esValido(int y1, int y2, int x1, int x2, int[][] tablero) {

        // Verifica que las coordenadas no sean las mismas
        if (x1 == x2 && y1 == y2) {
            return false; // Si se selecciona la misma casilla dos veces, la jugada no es válida
        }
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
        }
        return true; // Si no hay números entre los dos, la jugada es válida
    }
    // Método que comprueba si la fila en cuestion es de ceros o tiene algún número diferente (si está vacía o no)
    public boolean filaDeCeros(int fila) {
        for (int j=0; j<numeros[0].length; j++) {
                if (numeros[fila][j] != 0) return false;
        }
        return true;
    }
    // Método que elimina la fila seleccionada y mueve las de debajo para ocupar el hueco libre
    public void eliminarFila(int fila) {
        for (int i=fila; i<numeros.length-1; i++) {
            for (int j=0; j<numeros[0].length; j++) {
                numeros[i][j] = numeros[i+1][j];
            }
        } 
    }
    // Método que devuelve la fila en la que se encuentra el último número distinto de cero
    public int ultimaFila() {
        for (int i=numeros.length-1; i>=0; i--) {
            for (int j=numeros[0].length-1; j>=0; j--) {
                if (numeros[i][j]!=0) return i;
            }
        } 
        return -1;
    }
    // Método que devuelve la columna en la que se encuentra el último número distinto de cero
    public int ultimaColumna() {
        for (int i=numeros.length-1; i>=0; i--) {
            for (int j=numeros[0].length-1; j>=0; j--) {
                if (numeros[i][j]!=0) return j;
            }
        } 
        return -1;
    }
    // Método que devuelve el número de números distintos de cero que quedan en el tablero
    public int numerosRestantes() {
        int contador = 0;
        for (int i=0; i<numeros.length; i++) {
            for (int j=0; j<numeros[0].length; j++) {
                if (numeros[i][j]!=0) contador++;
            }
        } 
        return contador;
    }
    // Método que añade tantos números al tablero como números distintos de cero queden en ese momento
    // Los números que añade son los mismos que quedan y en su mismo orden
    public void añadeNumeros() {
        int n = numerosRestantes();
        for (int k = 1; k <= n; k++) {
            int f = ultimaFila();
            int c = ultimaColumna();
            if (c == numeros[0].length-1) {
                numeros[f+1][0] = numeros[coordenadasNumero(k)[0]][coordenadasNumero(k)[1]];
            }
            else {
                numeros[f][c+1] = numeros[coordenadasNumero(k)[0]][coordenadasNumero(k)[1]];
            }
        }
    }
    // Método que devuelve el número de casillas con ceros que quedan tras la última casilla distinta de cero
    public int casillasEnBlanco() {
        int contador = -1;
        int f = ultimaFila();
        int c = ultimaColumna();
        for (int i = f; i <= f; i++) {
            for (int j = c; j < numeros[0].length; j++) {
                contador++;
            }
        }
        if (f < numeros.length-1) {
            for (int i = f+1; i < numeros.length; i++) {
                for (int j = 0; j < numeros[0].length; j++) {
                    contador++;
                }
            }
        }
        return contador;
    }
    // Método que devuelve un vector con las coordenadas [fila, columna] del n-ésimo elemento distinto de cero del tablero
    // Siendo n el número que introducimos en el método
    public int[] coordenadasNumero(int n) {
        if (n > numerosRestantes()) {
            int[] coord = {0, 0};
            return coord;
        }
        int contador = 0;
        for (int i = 0; i < numeros.length; i++) {
            for (int j = 0; j < numeros[0].length; j++) {
                if (numeros[i][j] != 0) contador++;
                if (contador == n) {
                    int[] coord = {i, j};
                    return coord;
                }
            }
        }
        int[] coord = {0, 0};
        return coord;
    }
}
