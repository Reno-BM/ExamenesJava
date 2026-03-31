import java.util.Scanner;

public class Fibonacci {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Ingrese un numero para calcular fibonacci: ");
        int n = input.nextInt();

        imprimirSerie(n);
    }

    public static int fibonacci(int n) {
        if (n < 2) {
            return n;
        }

        int a = 0;
        int b = 1;
        int resultado = 0;

        for (int i = 2; i <= n; i++) {
            resultado = a + b;
            a = b;
            b = resultado;
        }

        return resultado;
    }


    public static void imprimirSerie(int n) {
        if (n <= 0) {
            System.out.println("El valor tiene que ser mayor a 0");
            return;
        }

        for (int i = 0; i < n; i++) {
            System.out.println(fibonacci(i) + "");
        }
    }
}
