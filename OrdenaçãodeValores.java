import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class OrdenaçãodeValores {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < 5; i++) {
            System.out.println("--- Grupo " + (i + 1) + " ---");

            double[] grupo = new double[4];

            for (int j = 0; j < 4; j++) {
                while (true) {
                    try {

                        System.out.print("Digite o " + (j + 1) + "º valor: ");
                        grupo[j] = scanner.nextDouble();
                        break;
                    } catch (InputMismatchException e) {

                        System.out.println("Entrada inválida. Por favor, digite um número.");
                        scanner.next();
                    }
                }
            }

            System.out.println("\nOrdem lida: " + Arrays.toString(grupo));

            Arrays.sort(grupo);
            System.out.println("Ordem crescente: " + Arrays.toString(grupo));

            System.out.print("Ordem decrescente: [");
            for (int k = grupo.length - 1; k >= 0; k--) {
                System.out.print(grupo[k]);
                if (k > 0) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");
            System.out.println("\n");
        }

        scanner.close();
    }
}