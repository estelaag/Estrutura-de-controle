import java.text.DecimalFormat;

public class CalculoLucroTeatro {

    public static void main(String[] args) {

        final double PRECO_BASE = 5.00;
        final int INGRESSOS_BASE = 120;
        final double DESPESAS_FIXAS = 200.00;
        final double REDUCAO_PRECO = 0.50;
        final int AUMENTO_INGRESSOS = 26;

        double lucroMaximo = Double.NEGATIVE_INFINITY;
        double precoOtimo = 0;
        int ingressosOtimo = 0;

        DecimalFormat df = new DecimalFormat("R$ #,##0.00");

        System.out.println(" ");
        System.out.println("Tabela de Previsão de Lucro do Espetáculo");
        System.out.println(" ");
        System.out.printf("%-15s %-15s %-15s %-15s%n", "Preço (R$)", "Ingressos", "Receita (R$)", "Lucro (R$)");
        System.out.println(" ");

        for (double precoAtual = PRECO_BASE; precoAtual >= 1.00; precoAtual -= REDUCAO_PRECO) {

            int passosDeDesconto = (int) ((PRECO_BASE - precoAtual) / REDUCAO_PRECO);
            int ingressosVendidos = INGRESSOS_BASE + (passosDeDesconto * AUMENTO_INGRESSOS);

            double receita = precoAtual * ingressosVendidos;

            double lucro = receita - DESPESAS_FIXAS;

            System.out.printf("%-15.2f %-15d %-15.2f %-15.2f%n",
                    precoAtual, ingressosVendidos, receita, lucro);

            if (lucro > lucroMaximo) {
                lucroMaximo = lucro;
                precoOtimo = precoAtual;
                ingressosOtimo = ingressosVendidos;
            }
        }

        System.out.println(" ");

        System.out.println("\n*** Resultado Ótimo ***");
        System.out.println("Lucro Máximo esperado: " + df.format(lucroMaximo));
        System.out.println("Preço do ingresso para lucro máximo: " + df.format(precoOtimo));
        System.out.println("Quantidade de ingressos vendidos: " + ingressosOtimo);
    }
}
