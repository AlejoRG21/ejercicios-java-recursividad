import java.util.Scanner;

public class Ejercicio6 {

    static public void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la base: ");
        int base = sc.nextInt();

        System.out.print("Ingrese el exponente: ");
        int exponente = sc.nextInt();

        int resultado = potencia(base, exponente);

        System.out.println(base + " elevado a " + exponente + " es: " + resultado);
    }

    // Método recursivo para calcular la potencia
    public static int potencia(int base, int exponente) {
        if (exponente == 0) {
            return 1; // Caso base: cualquier número a la 0 = 1
        } else {
            return base * potencia(base, exponente - 1);
        }
    }


}
