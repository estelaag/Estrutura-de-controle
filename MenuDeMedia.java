import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class MenuDeMedia {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);
        int opcao = 0;

        do {
            System.out.println("\nMENU DE CÁLCULO");
            System.out.println("1 - Média Aritmética");
            System.out.println("2 - Média Ponderada");
            System.out.println("3 - Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = scanner.nextInt();

                switch (opcao) {
                    case 1:
                        System.out.print("Digite a primeira nota: ");
                        double nota1 = scanner.nextDouble();
                        System.out.print("Digite a segunda nota: ");
                        double nota2 = scanner.nextDouble();
                        double mediaAritmetica = (nota1 + nota2) / 2.0;
                        System.out.printf("Resultado: A média aritmética é %.2f\n", mediaAritmetica);
                        break;
                    case 2:
                        System.out.print("Digite a nota 1: ");
                        double n1 = scanner.nextDouble();
                        System.out.print("Digite o peso 1: ");
                        double p1 = scanner.nextDouble();

                        System.out.print("Digite a nota 2: ");
                        double n2 = scanner.nextDouble();
                        System.out.print("Digite o peso 2: ");
                        double p2 = scanner.nextDouble();

                        System.out.print("Digite a nota 3: ");
                        double n3 = scanner.nextDouble();
                        System.out.print("Digite o peso 3: ");
                        double p3 = scanner.nextDouble();

                        double mediaPonderada = (n1 * p1 + n2 * p2 + n3 * p3) / (p1 + p2 + p3);
                        System.out.printf("Resultado: A média ponderada é %.2f\n", mediaPonderada);
                        break;
                    case 3:
                        System.out.println("Encerrando o programa...");
                        break;
                    default:
                        System.out.println("Opção inválida! Por favor, escolha 1, 2 ou 3.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Erro: Entrada inválida. Por favor, digite um número.");
                scanner.next();
            }

        } while (opcao != 3);

        scanner.close();
    }
}
