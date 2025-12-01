import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== CALCULADORA ===");

        System.out.print("Ingresa el primer número: ");
        double a = sc.nextDouble();

        System.out.print("Ingresa el segundo número: ");
        double b = sc.nextDouble();

        System.out.println("\nSelecciona una operación:");
        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Multiplicación");
        System.out.println("4. División");
        System.out.println("5. MCD (Máximo común divisor)");
        System.out.println("6. MCM (Mínimo común múltiplo)");
        System.out.print("Opción: ");

        int op = sc.nextInt();
        System.out.println();

        switch (op) {
            case 1:
                System.out.println("Resultado: " + (a + b));
                break;

            case 2:
                System.out.println("Resultado: " + (a - b));
                break;

            case 3:
                System.out.println("Resultado: " + (a * b));
                break;

            case 4:
                if (b == 0)
                    System.out.println("Error: No se puede dividir entre 0");
                else
                    System.out.println("Resultado: " + (a / b));
                break;

            case 5:
                System.out.println("Resultado: " + mcd((int)a, (int)b));
                break;

            case 6:
                System.out.println("Resultado: " + mcm((int)a, (int)b));
                break;

            default:
                System.out.println("Opción no válida");
        }

        sc.close();
    }

    // Función MCD usando Euclides
    static int mcd(int x, int y) {
        x = Math.abs(x);
        y = Math.abs(y);
        while (y != 0) {
            int t = y;
            y = x % y;
            x = t;
        }
        return x;
    }

    // Función MCM usando fórmula con MCD
    static int mcm(int x, int y) {
        if (x == 0 || y == 0) return 0;
        return Math.abs(x / mcd(x, y) * y);
    }
}
