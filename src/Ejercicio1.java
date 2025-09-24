import java.util.Scanner;

public class Ejercicio1 {
    public Ejercicio1() {
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un nùmero entero: ");
        int n = sc.nextInt();
        int resultado = factorialRec(n);
        System.out.println("El factorial es: " + resultado);
    }

    public static int factorialRec(int n) {
        return n == 1 ? 1 : n * factorialRec(n - 1);
    }
}
