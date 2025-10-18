import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa un número entero positivo (N): ");
        int N = scanner.nextInt();

        if (N < 1) {
            System.out.println("Por favor, ingresa un número mayor o igual a 1.");
        } else {
            int suma = 0;
            System.out.println("Números del 1 al " + N + ":");
            for (int i = 1; i <= N; i++) {
                System.out.println(i);
                suma += i; // Acumular la suma
            }
            System.out.println("La suma total es: " + suma);
        }

        scanner.close();
    }
}
