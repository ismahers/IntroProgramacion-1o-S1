import java.util.Scanner;

public class Condiciones {
    // Con este método se comprueba si las coordenadas de dos número estan seguidos arriba-abajo o izquierda-derecha
    public static boolean caso1_verticalhorizontal(int y1, int y2, int x1, int x2) {
        // Estan en la misma fila
        if(x1==x2) {
            // Si el segundo número está a la derecha o a la izquierda del primero se puede ejecutar la acción
            if((y1==y2+1)||(y1==y2-1)) return true;
            else return false;
        }
        // Estan en la misma columna
        else if(y1==y2) {
            // Si el segundo número está arriba o abajo del primero se puede ejecutar la acción
            if((x1==x2+1)||(x1==x2-1)) return true;
            else return false;
        }
         // Si no se cumplen niguna de las condiciones no es válida la acción 
        return false;
    }

    // Con este método se comprueba si las coordenadas de dos números que estan seguidos en su diagonal (en los 4 cuadrantes que se generarían)
    public static boolean caso1_diagonal(int y1, int y2, int x1, int x2) {
        // Os explico con un dibujito este que se entiende mejor
        if((y1==y2+1 && (x1==x2+1 || x1==x2-1))||(y1==y2-1 && (x1==x2+1 || x1==x2-1))) return true;
        else return false;
    }

    // Con este método se comprueban las dos condiciones anteriores
    public static boolean caso1(int y1, int y2, int x1, int x2, int[][] t) {
        if(caso1_verticalhorizontal(y1,y2,x1,x1)||caso1_diagonal(y1,y2,x1,x2)) {
            return true;
        }
        else return false;
    }

    /* Con este método se comprueba si las coordenadas de dos números estan en las mismas coordenadas arriba-abajo o izquierda-derecha sin estar seguidos y
    no tienen números entre ellos */
    public static boolean caso2_verticalhorizontal(int y1, int y2, int x1, int x2, int[][] t) {
        // Estan en la misma fila
        if(x1==x2) {
            // El primer número está a la derecha del segundo
            if(y1>y2) {
                // Tengo que recorrer todos los cuadrantes (entre número 1 y número 2) de derecha a izquiera y comprobar que estan vacios, por eso tengo que ir restando 1 a la coordenada y
                // i tiene que ser estricatmente mayor que y2 ya que si fuese >= comprobaria también la celda del segundo número y siempre daría falso
                for(int i=y1-1; i>y2; i--) {
                    // Si se encuentra con una celda que no está vacía la acción no se puede ejecutar
                    if(t[x1][i]!=0) return false;
                }
                return true;
            // El primer número está a la izquierda del segundo
            } else 
                // Tengo que recorrer todos los cuadrantes (entre número 1 y número 2) de izquierda a derecha y comprobar que estan vacios, por eso tengo que ir sumando 1 a la coordenada y
                // i tiene que ser estricatmente menor que y2 ya que si fuese <= comprobaria también la celda del segundo número y siempre daría falso
                for(int i=y1+1; i<y2; i++) {
                    // Si se encuentra con una celda que no está vacía la acción no se puede ejecutar
                    if(t[x1][i]!=0) return false;
                }
                return true;
        }

        // Estan en la misma columna
        if(y1==y2) {
            // El primero número está por encima del segundo 
            if(x1>x2) {
                // Tengo que recorrer todos los cuadrantes (entre número 1 y número 2) de arriba a abajo y comprobar que estan vacios, por eso tengo que ir restando 1 a la coordenada x
                // i tiene que ser estricatmente mayor que x2 ya que si fuese >= comprobaria también la celda del segundo número y siempre daría falso
                for(int i=x1-1; i>x2; i--) {
                    // Si se encuentra con una celda que no está vacía la acción no se puede ejecutar
                    if(t[i][y1]!=0) return false;
                }
                return true;
            // El primero número está por debajo del segundo 
            } else 
                // Tengo que recorrer todos los cuadrantes (entre número 1 y número 2) de abajo a arriba y comprobar que estan vacios, por eso tengo que ir sumando 1 a la coordenada x
                // i tiene que ser estricatmente menor que x2 ya que si fuese <= comprobaria también la celda del segundo número y siempre daría falso
                for(int i=x1+1; i<x2; i++) {
                    // Si se encuentra con una celda que no está vacía la acción no se puede ejecutar
                    if(t[i][y1]!=0) return false;
                }
                return true;
        }
        // Si no se cumplen niguna de las condiciones no es válida la acción
        return false;
    }

    /* Con este método se comprueba si las coordenadas de dos números estan en la misma diagonal sin estar seguidos y
    no tienen números entre ellos */
    public static boolean caso2_diagonal(int y1, int y2, int x1, int x2, int[][] t) {
        if(y1>y2) {
            if(x1>x2) {
                int i=y1-1;
                int j=x1-1;
                while(i>=y2 && j>=x2) {
                    if(t[j][i]!=0) return false;
                    i--;
                    j--;
                }
                return true;
            } else;
                int i=y1-1;
                int j=x1+1;
                while(i>=y2 && j<=x2) {
                    if(t[j][i]!=0) return false;
                    i--;
                    j++;
                }
                return true;
        }
        else if(x1>x2) {
                int i=y1+1;
                int j=x1-1;
                while(i<=y2 && j>=x2) {
                    if(t[j][i]!=0) return false;
                    i++;
                    j--;
                }
                return true;
            } else;
                int i=y1+1;
                int j=x1+1;
                while(i<=y2 && j<=x2) {
                    if(t[j][i]!=0) return false;
                    i++;
                    j++;
                }
                return true;
    }
    public static void caso2(int y1, int y2, int x1, int x2, int[][] t) {
        if(caso2_verticalhorizontal(y1,y2,x1,x2,t)||caso2_diagonal(y1,y2,x1,x2,t)) {
            t[x1][y1]=0;
            t[x2][y2]=0;
        }
        // else no se puede realizar la acción
    }
    public static boolean caso3_seguidos(int y1, int y2, int x1, int x2, int[][] t) {
        if((y1==t[0].length-1 && y2==1 && x2==x1+1)||(y1==1 && y2==t[0].length-1 && x1==x2+1)) return true;
        else return false;
    }
    public static boolean caso3_separados(int y1, int y2, int x1, int x2, int[][] t) {
        if(x1>x2) {
            int j=x1;
            int i=y1-1;
            while(j!=x2 && i!=y2) {
                if(t[j][i]!=0) return false;
                if(i==0) {
                    i=t[0].length;
                    j--;
                } else i--;
            }
            return true;
        } else;
            int j=x1;
            int i=y1+1;
            while(j!=x2 && i!=y2) {
                if(t[j][i]!=0) return false;
                if(i==t[0].length) {
                    i=0;
                    j++;
                } else i++;
            }
            return true;
    }
    public static void caso3(int y1, int y2, int x1, int x2, int[][] t) {
        if(caso3_seguidos(y1,y2,x1,x2,t)||caso3_separados(y1,y2,x1,x2,t)) {
            t[x1][y1]=0;
            t[x2][y2]=0;
        }
    }
    public static int[][] creaMatrizInt() {
        int[][] matriz= new int[3][9];

        for(int i=0; i<matriz.length; i++) {
            for(int j=0; j<matriz[0].length; j++) {
                int n=(int)(Math.random()*9)+1;
                matriz[i][j]=n;
            }
        }
        return matriz;
    }
    public static void imprimeMatrizInt(int v[][]) {
        for(int i=0; i<v.length; i++) {
            for(int j=0; j<v[0].length; j++) {
                System.out.printf("%d ", v[i][j]);
            }
            System.out.print("\n");
        }
    }
    public static void main(String []args) {
        Scanner teclado=new Scanner(System.in);

        int[][] tablero=creaMatrizInt();
        imprimeMatrizInt(tablero);

        System.out.print("\n Introduce las coordenadas de dos números que desees eliminar: ");
        int x1=teclado.nextInt()-1;
        int y1=teclado.nextInt()-1;
        int x2=teclado.nextInt()-1;
        int y2=teclado.nextInt()-1;

        if(caso1(y1,y2,x1,x2,tablero)) {
            tablero[x1][y1]=0;
            tablero[x2][y2]=0;
        }
        imprimeMatrizInt(tablero);

        teclado.close();
    }
}