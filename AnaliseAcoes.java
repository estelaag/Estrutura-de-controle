import java.util.Locale;
import java.util.Scanner;

public class AnaliseAcoes {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        double lucroTotal = 0.0;
        int acoesLucroMaior1000 = 0;
        int acoesLucroMenor200 = 0;
        int totalAcoes = 0;

        System.out.println("Digite os dados das ações. Tipo 'F' para finalizar.");

        while (true) {
            System.out.print("\nTipo da ação: ");
            char tipoAcao = scanner.next().toUpperCase().charAt(0);

            if (tipoAcao == 'F') {
                break;
            }

            System.out.print("Preço de compra: R$ ");
            double precoCompra = scanner.nextDouble();

            System.out.print("Preço de venda: R$ ");
            double precoVenda = scanner.nextDouble();

            double lucroAcao = precoVenda - precoCompra;
            lucroTotal += lucroAcao;
            totalAcoes++;

            System.out.printf("Lucro da ação %c: R$ %.2f\n", tipoAcao, lucroAcao);

            if (lucroAcao > 1000) {
                acoesLucroMaior1000++;
            }
            if (lucroAcao < 200) {
                acoesLucroMenor200++;
            }
        }

        System.out.println("\n");
        System.out.println("RELATÓRIO DE TRANSAÇÕES");
        System.out.println("");

        if (totalAcoes > 0) {
            System.out.println("Ações com lucro > R$ 1000,00: " + acoesLucroMaior1000);
            System.out.println("Ações com lucro < R$ 200,00: " + acoesLucroMenor200);
            System.out.printf("Lucro total da empresa: R$ %.2f\n", lucroTotal);
        } else {
            System.out.println("Nenhuma ação foi registrada.");
        }
        System.out.println("");

        scanner.close();
    }
}
