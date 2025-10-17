import java.util.InputMismatchException;
import java.util.Scanner;

public class FaixaEtária {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final int TOTAL_PESSOAS = 8;

        int[] contagemFaixas = new int[5];

        for (int i = 1; i <= TOTAL_PESSOAS; i++) {
            int idade = 0;
            while (true) {
                try {
                    System.out.print("Digite a idade da " + i + "ª pessoa: ");
                    idade = scanner.nextInt();
                    if (idade >= 0) {
                        break;
                    } else {
                        System.out.println("Erro: A idade não pode ser negativa. Tente novamente.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Erro: Entrada inválida. Por favor, digite um número inteiro.");
                    scanner.next();
                }
            }

            if (idade <= 15) {
                contagemFaixas[0]++;
            } else if (idade <= 30) {
                contagemFaixas[1]++;
            } else if (idade <= 45) {
                contagemFaixas[2]++;
            } else if (idade <= 60) {
                contagemFaixas[3]++;
            } else {
                contagemFaixas[4]++;
            }
        }

        double porcentagemPrimeiraFaixa = ((double) contagemFaixas[0] / TOTAL_PESSOAS) * 100.0;
        double porcentagemUltimaFaixa = ((double) contagemFaixas[4] / TOTAL_PESSOAS) * 100.0;

        System.out.println("\n");
        System.out.println("RESULTADO DA ANÁLISE");
        System.out.println(" ");

        System.out.println(" Quantidade de Pessoas por Faixa Etária");
        System.out.println("1ª Faixa (Até 15 anos): " + contagemFaixas[0]);
        System.out.println("2ª Faixa (De 16 a 30 anos): " + contagemFaixas[1]);
        System.out.println("3ª Faixa (De 31 a 45 anos): " + contagemFaixas[2]);
        System.out.println("4ª Faixa (De 46 a 60 anos): " + contagemFaixas[3]);
        System.out.println("5ª Faixa (Acima de 60 anos): " + contagemFaixas[4]);

        System.out.println("\n--- Porcentagens Sobre o Total de " + TOTAL_PESSOAS + " Pessoas ---");
        System.out.printf("Porcentagem na 1ª faixa (Até 15 anos):   %.2f%%\n", porcentagemPrimeiraFaixa);
        System.out.printf("Porcentagem na 5ª faixa (Acima de 60 anos): %.2f%%\n", porcentagemUltimaFaixa);

        System.out.println(" ");

        scanner.close();
    }
}
