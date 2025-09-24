import java.util.Scanner;

public class Ejercicio8 {

    // Método recursivo para calcular el cociente usando restas sucesivas
    public static int cociente(int dividendo, int divisor) {
        if (dividendo < divisor) {
            return 0; // Caso base: ya no se puede seguir restando
        } else {
            return 1 + cociente(dividendo - divisor, divisor); // Resta y suma 1 al cociente
        }
    }

    static public void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el dividendo: ");
        int dividendo = sc.nextInt();

        System.out.print("Ingrese el divisor: ");
        int divisor = sc.nextInt();

        if (divisor == 0) {
            System.out.println("Error: no se puede dividir entre 0.");
        } else {
            int resultado = cociente(dividendo, divisor);
            System.out.println("El cociente entero de " + dividendo + " / " + divisor + " es: " + resultado);
        }
    }
}
