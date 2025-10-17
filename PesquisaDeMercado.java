import java.util.Scanner;

public class PesquisaDeMercado {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final int TOTAL_ENTREVISTADOS = 10;

        int contadorSim = 0;
        int contadorNao = 0;
        int contadorMulheresSim = 0;
        int totalHomens = 0;
        int contadorHomensNao = 0;

        for (int i = 1; i <= TOTAL_ENTREVISTADOS; i++) {
            System.out.println("\n--- Entrevistado " + i + " ");

            char sexo;
            while (true) {
                System.out.print("Digite o sexo (M/F): ");
                sexo = scanner.next().toUpperCase().charAt(0);
                if (sexo == 'M' || sexo == 'F') {
                    break;
                }
                System.out.println("Opção inválida. Tente novamente.");
            }

            char resposta;
            while (true) {
                System.out.print("Aprovou o produto? (S/N): ");
                resposta = scanner.next().toUpperCase().charAt(0);
                if (resposta == 'S' || resposta == 'N') {
                    break;
                }
                System.out.println("Opção inválida. Tente novamente.");
            }

            if (resposta == 'S') {
                contadorSim++;
            } else {
                contadorNao++;
            }

            if (sexo == 'F') {
                if (resposta == 'S') {
                    contadorMulheresSim++;
                }
            } else { // Se não é 'F', é 'M'
                totalHomens++;
                if (resposta == 'N') {
                    contadorHomensNao++;
                }
            }
        }

        double porcentagemHomensNao = 0.0;
        if (totalHomens > 0) {
            porcentagemHomensNao = ((double) contadorHomensNao / totalHomens) * 100.0;
        }

        System.out.println("\n");
        System.out.println("RESULTADO DA PESQUISA");
        System.out.println(" ");
        System.out.println("✓ Pessoas que responderam 'sim': " + contadorSim);
        System.out.println("✓ Pessoas que responderam 'não': " + contadorNao);
        System.out.println("✓ Mulheres que responderam 'sim': " + contadorMulheresSim);

        if (totalHomens > 0) {
            System.out.printf("✓ Porcentagem de homens que responderam 'não': %.2f%%\n", porcentagemHomensNao);
        } else {
            System.out.println("✓ Porcentagem de homens que responderam 'não': N/A (Nenhum homem entrevistado).");
        }
        System.out.println("3");

        scanner.close();
    }
}