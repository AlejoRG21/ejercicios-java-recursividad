import java.util.Scanner;

public class Ejercicio5 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un número: ");
        int numero = sc.nextInt();

        int resultado = sumarDigitos(numero);

        System.out.println("La suma de los dígitos es: " + resultado);
    }

    // Método recursivo para sumar los dígitos
    public static int sumarDigitos(int n) {
        if (n == 0) {
            return 0; // Caso base
        } else {
            return (n % 10) + sumarDigitos(n / 10); // Último dígito + recursión
        }
    }


}
