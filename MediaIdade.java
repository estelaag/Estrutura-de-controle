import java.util.Scanner;

public class MediaIdade {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int somaIdades = 0;
        int contador = 0;

        System.out.println("Digite as idades (digite 0 para finalizar):");

        while (true) {
            System.out.print("Idade: ");
            int idade = scanner.nextInt();

            if (idade == 0) {
                break;
            }

            somaIdades += idade;
            contador++;
        }

        System.out.println("\n");
        if (contador > 0) {
            double media = (double) somaIdades / contador;
            System.out.printf("A média das %d idades é: %.2f\n", contador, media);
        } else {
            System.out.println("Nenhuma idade foi inserida.");
        }
        System.out.println("");

        scanner.close();
    }
}