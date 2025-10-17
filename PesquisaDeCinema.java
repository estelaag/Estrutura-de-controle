import java.util.InputMismatchException;
import java.util.Scanner;

public class PesquisaDeCinema {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final int TOTAL_ESPECTADORES = 15;

        int somaIdadeOtimo = 0;
        int contadorOtimo = 0;
        int contadorRegular = 0;
        int contadorBom = 0;

        for (int i = 1; i <= TOTAL_ESPECTADORES; i++) {
            System.out.println("\n--- Espectador " + i + " ---");

            int idade;
            while (true) {
                try {
                    System.out.print("Digite a idade: ");
                    idade = scanner.nextInt();
                    if (idade >= 0)
                        break;
                    else
                        System.out.println("Idade inválida. Tente novamente.");
                } catch (InputMismatchException e) {
                    System.out.println("Entrada inválida. Digite um número inteiro.");
                    scanner.next();
                }
            }

            int opiniao;
            while (true) {
                try {
                    System.out.print("Digite a opinião (3-ótimo, 2-bom, 1-regular): ");
                    opiniao = scanner.nextInt();
                    if (opiniao >= 1 && opiniao <= 3)
                        break;
                    else
                        System.out.println("Opinião inválida. Digite 1, 2 ou 3.");
                } catch (InputMismatchException e) {
                    System.out.println("Entrada inválida. Digite um número.");
                    scanner.next();
                }
            }

            if (opiniao == 3) {
                somaIdadeOtimo += idade;
                contadorOtimo++;
            } else if (opiniao == 2) {
                contadorBom++;
            } else if (opiniao == 1) {
                contadorRegular++;
            }
        }

        System.out.println("\n");
        System.out.println("RESULTADO DA PESQUISA");
        System.out.println(" ");

        if (contadorOtimo > 0) {
            double mediaIdadeOtimo = (double) somaIdadeOtimo / contadorOtimo;
            System.out.printf("Média de idade (opinião 'ótimo'): %.2f anos\n", mediaIdadeOtimo);
        } else {
            System.out.println("Média de idade (opinião 'ótimo'): Ninguém respondeu 'ótimo'.");
        }

        System.out.println("Quantidade de pessoas (opinião 'regular'): " + contadorRegular);

        double porcentagemBom = ((double) contadorBom / TOTAL_ESPECTADORES) * 100.0;
        System.out.printf("Porcentagem de pessoas (opinião 'bom'): %.2f%%\n", porcentagemBom);

        System.out.println(" ");

        scanner.close();
    }
}
