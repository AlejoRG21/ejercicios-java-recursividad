import java.util.Scanner;

public class Ejercicio9 {

    // Método recursivo para multiplicar con sumas sucesivas
    public static int multiplicar(int a, int b) {
        if (b == 0) {
            return 0; // Caso base: todo número multiplicado por 0 = 0
        } else {
            return a + multiplicar(a, b - 1); // Suma sucesiva
        }
    }

    static public void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el primer número: ");
        int a = sc.nextInt();

        System.out.print("Ingrese el segundo número: ");
        int b = sc.nextInt();

        int resultado = multiplicar(a, b);

        System.out.println("El resultado de " + a + " x " + b + " es: " + resultado);
    }
}
