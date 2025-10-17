import java.util.Locale;
import java.util.Scanner;

public class MediaDeAltura {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        double somaAlturas = 0;
        int contador = 0;

        System.out.println("Digite a idade e a altura (idade <= 0 para finalizar):");

        while (true) {
            System.out.print("\nIdade: ");
            int idade = scanner.nextInt();

            if (idade <= 0) {
                break;
            }

            System.out.print("Altura (m): ");
            double altura = scanner.nextDouble();

            if (idade > 50) {
                somaAlturas += altura;
                contador++;
            }
        }

        System.out.println("\n");
        if (contador > 0) {
            double media = somaAlturas / contador;
            System.out.printf("A média de altura das pessoas com mais de 50 anos é: %.2f m\n", media);
        } else {
            System.out.println("Nenhuma pessoa com mais de 50 anos foi registrada.");
        }
        System.out.println("");

        scanner.close();
    }
}
