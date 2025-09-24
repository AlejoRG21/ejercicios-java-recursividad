import java.util.Scanner;

public class Ejercicio11 {

    // Método recursivo para sumar los elementos de la matriz
    public static int sumarMatriz(int[][] matriz, int fila, int columna) {
        if (fila == matriz.length) {
            return 0; // Caso base: ya no hay más filas
        }
        if (columna == matriz[fila].length) {
            return sumarMatriz(matriz, fila + 1, 0); // Pasar a la siguiente fila
        }
        return matriz[fila][columna] + sumarMatriz(matriz, fila, columna + 1);
    }

    static public void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el número de filas (m): ");
        int m = sc.nextInt();

        System.out.print("Ingrese el número de columnas (n): ");
        int n = sc.nextInt();

        int[][] matriz = new int[m][n];

        // Lectura de la matriz
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("Ingrese el elemento [" + i + "][" + j + "]: ");
                matriz[i][j] = sc.nextInt();
            }
        }

        int suma = sumarMatriz(matriz, 0, 0);

        System.out.println("La suma de los elementos de la matriz es: " + suma);
    }
}
