import java.util.Scanner;

public class Ejercicio10 {

    // Método recursivo para sumar los elementos del vector
    public static int sumarElementos(int[] vector, int indice) {
        if (indice == vector.length) {
            return 0; // Caso base: ya recorrimos todo el vector
        } else {
            return vector[indice] + sumarElementos(vector, indice + 1);
        }
    }

    static public void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de números: ");
        int n = sc.nextInt();

        int[] vector = new int[n];

        // Lectura de los valores
        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese el número en la posición " + (i + 1) + ": ");
            vector[i] = sc.nextInt();
        }

        int suma = sumarElementos(vector, 0);

        System.out.println("La suma de los elementos del vector es: " + suma);
    }
}
