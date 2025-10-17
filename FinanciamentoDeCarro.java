import java.util.Locale;
import java.util.Scanner;

public class FinanciamentoDeCarro {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o valor do carro: R$ ");
        double valorCarro = scanner.nextDouble();

        System.out.println("\n");
        System.out.printf("%-20s | %-25s | %-20s\n", "Preço Final", "Quantidade de Parcelas", "Valor da Parcela");
        System.out.println(" ");

        // Opção à vista
        double precoAVista = valorCarro * 0.80; // 20% de desconto
        System.out.printf("R$ %-17.2f | %-25s | %-20s\n", precoAVista, "1 (à vista com 20% desc)", "N/A");

        System.out.println(" ");

        // Opções a prazo
        for (int parcelas = 6; parcelas <= 60; parcelas += 6) {
            double percentualAcrescimo = parcelas / 2.0;
            double precoFinal = valorCarro * (1 + percentualAcrescimo / 100.0);
            double valorParcela = precoFinal / parcelas;

            System.out.printf("R$ %-17.2f | %-25s | R$ %-17.2f\n", precoFinal,
                    parcelas + "x (" + (int) percentualAcrescimo + "% de acréscimo)", valorParcela);
        }

        System.out.println(" ");

        scanner.close();
    }
}
