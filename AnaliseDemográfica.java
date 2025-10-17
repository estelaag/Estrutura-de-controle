import java.util.Locale;
import java.util.Scanner;

public class AnaliseDemográfica {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        final int TOTAL_PESSOAS = 6;

        int contadorIdadePeso = 0;
        int somaIdadesAlturaBaixa = 0;
        int contadorAlturaBaixa = 0;
        int contadorOlhosAzuis = 0;
        int contadorRuivasNaoAzuis = 0;

        for (int i = 1; i <= TOTAL_PESSOAS; i++) {
            System.out.println("\n--- Dados da " + i + "ª pessoa ---");

            System.out.print("Idade: ");
            int idade = scanner.nextInt();

            System.out.print("Peso (kg): ");
            double peso = scanner.nextDouble();

            System.out.print("Altura (m): ");
            double altura = scanner.nextDouble();

            System.out.print("Cor dos olhos (A, P, V, C): ");
            char corOlhos = scanner.next().toUpperCase().charAt(0);

            System.out.print("Cor dos cabelos (P, C, L, R): ");
            char corCabelos = scanner.next().toUpperCase().charAt(0);

            if (idade > 50 && peso < 60) {
                contadorIdadePeso++;
            }

            if (altura < 1.50) {
                somaIdadesAlturaBaixa += idade;
                contadorAlturaBaixa++;
            }

            if (corOlhos == 'A') {
                contadorOlhosAzuis++;
            }

            if (corCabelos == 'R' && corOlhos != 'A') {
                contadorRuivasNaoAzuis++;
            }
        }

        double mediaIdades = 0.0;
        if (contadorAlturaBaixa > 0) {
            mediaIdades = (double) somaIdadesAlturaBaixa / contadorAlturaBaixa;
        }

        double porcentagemOlhosAzuis = ((double) contadorOlhosAzuis / TOTAL_PESSOAS) * 100.0;

        System.out.println("\n");
        System.out.println("RELATÓRIO DA ANÁLISE");
        System.out.println("");
        System.out.println("✓ Pessoas com idade > 50 anos e peso < 60 kg: " + contadorIdadePeso);

        if (contadorAlturaBaixa > 0) {
            System.out.printf("✓ Média de idade (pessoas com altura < 1,50 m): %.2f anos\n", mediaIdades);
        } else {
            System.out.println("✓ Média de idade (pessoas com altura < 1,50 m): Nenhuma pessoa encontrada.");
        }

        System.out.printf("✓ Porcentagem de pessoas com olhos azuis: %.2f%%\n", porcentagemOlhosAzuis);
        System.out.println("✓ Pessoas ruivas que não possuem olhos azuis: " + contadorRuivasNaoAzuis);
        System.out.println("");

        scanner.close();
    }
}