import java.util.Scanner;

public class Ejercicio7 {

    static public void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el primer número (M): ");
        int m = sc.nextInt();

        System.out.print("Ingrese el segundo número (N): ");
        int n = sc.nextInt();

        int resultado = mcd(m, n);

        System.out.println("El MCD de " + m + " y " + n + " es: " + resultado);
    }

    // Método recursivo para calcular el MCD usando Euclides
    public static int mcd(int m, int n) {
        if (n == 0) {
            return m; // Caso base
        } else {
            return mcd(n, m % n); // Paso recursivo
        }
    }


}
