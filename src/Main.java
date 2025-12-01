import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Calculadora Básica ===");
        System.out.print("Ingresa el primer número: ");
        double a = scanner.nextDouble();

        System.out.print("Ingresa el segundo número: ");
        double b = scanner.nextDouble();

        System.out.println("\nResultados:");
        System.out.println("Suma: " + (a + b));
        System.out.println("Resta: " + (a - b));
        System.out.println("Multiplicación: " + (a * b));

        if (b == 0) {
            System.out.println("División: No se puede dividir entre 0");
        } else {
            System.out.println("División: " + (a / b));
        }

        scanner.close();
    }
}
