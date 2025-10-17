import java.util.Locale;
import java.util.Scanner;

public class TransaçõesdaLoja {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        final int TOTAL_TRANSACOES = 15;
        double totalVista = 0.0;
        double totalPrazo = 0.0;

        for (int i = 1; i <= TOTAL_TRANSACOES; i++) {
            System.out.println("\n--- Transação " + i + " ---");

            System.out.print("Digite o código (V = à vista, P = a prazo): ");
            char codigo = scanner.next().toUpperCase().charAt(0);

            System.out.print("Digite o valor: R$ ");
            double valor = scanner.nextDouble();

            if (codigo == 'V') {
                totalVista += valor;
            } else if (codigo == 'P') {
                totalPrazo += valor;
            }
        }

        double totalCompras = totalVista + totalPrazo;
        double primeiraPrestacao = totalPrazo / 3.0;

        System.out.println("\n");
        System.out.println(" RELATÓRIO FINAL");
        System.out.println("==");
        System.out.printf("✓ Valor total das compras à vista: R$ %.2f\n", totalVista);
        System.out.printf("✓ Valor total das compras a prazo: R$ %.2f\n", totalPrazo);
        System.out.printf("✓ Valor total das compras efetuadas: R$ %.2f\n", totalCompras);
        System.out.printf("✓ Valor da 1ª prestação (compras a prazo): R$ %.2f\n", primeiraPrestacao);
        System.out.println("");

        scanner.close();
    }
}