import java.util.Scanner;

public class Ejercicio3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un número entero: ");
        int n = sc.nextInt();

        double resultado = sumatoria(n);

        System.out.println("La sumatoria es: " + resultado);
    }
    // Método recursivo para calcular la sumatoria
    public static double sumatoria(int n) {
        if (n == 1) {
            return 1; // Caso base
        } else {
            return 1.0 / n + sumatoria(n - 1); // Caso recursivo
        }
    }

}
