import java.io.PrintStream;
import java.util.Scanner;

public class Ejercicio4 {
    public Ejercicio4() {
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int inv = 0;
        System.out.print("Ingrese un número entero: ");
        int n = sc.nextInt();
        Ejercicio4 numInv = new Ejercicio4();
        PrintStream var10000 = System.out;
        int var10001 = numInv.Invertido(n, inv);
        var10000.println("El número invertido es: " + var10001);
    }

    int Invertido(int n, int inv) {
        return n > 0 ? this.Invertido(n / 10, n % 10 + inv * 10) : inv;
    }
}