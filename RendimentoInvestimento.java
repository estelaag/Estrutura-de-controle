import java.util.Locale;
import java.util.Scanner;

public class RendimentoInvestimento {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        double totalInvestido = 0;
        double totalJuros = 0;

        System.out.println("Controle de Investimentos (código do cliente <= 0 para sair)");

        while (true) {
            System.out.print("\nCódigo do cliente: ");
            int codigo = scanner.nextInt();
            if (codigo <= 0) {
                break;
            }

            System.out.print("Tipo de investimento (1-Poupança, 2-Poupança Plus, 3-Renda Fixa): ");
            int tipo = scanner.nextInt();

            System.out.print("Valor investido: R$ ");
            double valor = scanner.nextDouble();

            double rendimento = 0;
            switch (tipo) {
                case 1:
                    rendimento = valor * 0.015;
                    break; // 1.5%
                case 2:
                    rendimento = valor * 0.02;
                    break; // 2%
                case 3:
                    rendimento = valor * 0.04;
                    break; // 4%
                default:
                    System.out.println("Tipo de investimento inválido.");
                    continue;
            }

            totalInvestido += valor;
            totalJuros += rendimento;

            System.out.printf("Rendimento mensal: R$ %.2f\n", rendimento);
        }

        System.out.println("\n");
        System.out.println("           TOTAL GERAL");
        System.out.println(" ");
        System.out.printf("Total investido: R$ %.2f\n", totalInvestido);
        System.out.printf("Total de juros pagos: R$ %.2f\n", totalJuros);
        System.out.println(" ");

        scanner.close();
    }
}
