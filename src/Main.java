import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Calculadora: Suma y Resta ===");
        System.out.println("1. Sumar");
        System.out.println("2. Restar");
        System.out.print("Selecciona una opción (1-2): ");

        int opcion = scanner.nextInt();

        System.out.print("Ingresa el primer número: ");
        double num1 = scanner.nextDouble();

        System.out.print("Ingresa el segundo número: ");
        double num2 = scanner.nextDouble();

        if (opcion == 1) {
            System.out.println("Resultado: " + (num1 + num2));
        } else if (opcion == 2) {
            System.out.println("Resultado: " + (num1 - num2));
        } else {
            System.out.println("Opción inválida.");
        }

        scanner.close();
    }
}
