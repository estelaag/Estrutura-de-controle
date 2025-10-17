import java.util.InputMismatchException;
import java.util.Scanner;

public class tabuada {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int numero = 0;

        while (true) {
            try {
                System.out.print("Digite um número para ver a sua tabuada: ");
                numero = scanner.nextInt();
                break;
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, digite um número inteiro.");
                scanner.next();
            }
        }

        System.out.println("\n--- Tabuada do " + numero + " ---");

        for (int i = 0; i <= 10; i++) {
            int resultado = numero * i;

            System.out.println(numero + " x " + i + " = " + resultado);
        }

        System.out.println(" ");

        scanner.close();
    }
}