import java.util.Scanner;
import java.util.InputMismatchException;

public class FuncionMatematica {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Ingrese el valor inicial: ");
        int inicio = input.nextInt();

        System.out.println("Ingrese el valor final: ");
        int fin = input.nextInt();

        evaluarEnRango(inicio, fin);
    }

    public static double evaluarFuncion(double x) {
        return Math.pow(x, 2) - 3 * x + 2;
    }

    public static void evaluarEnRango(int inicio, int fin) {
//        try {
//            inicio = input.NextInt();
//        } catch (InputMismatchException) {
//            System.out.println("El valor tiene que ser un numero");
//        }

        for (int x = inicio; x <= fin; x++) {
            double resultado = evaluarFuncion(x);
            System.out.println("x = " + x + " f(x) = " + resultado);
        }
    }

}

