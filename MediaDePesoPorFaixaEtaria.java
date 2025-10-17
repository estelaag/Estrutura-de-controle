import java.util.Locale;
import java.util.Scanner;

public class MediaDePesoPorFaixaEtaria {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        final int TOTAL_PESSOAS = 15;

        double somaPesoFaixa1 = 0;
        double somaPesoFaixa2 = 0;
        double somaPesoFaixa3 = 0;
        double somaPesoFaixa4 = 0;

        int contadorFaixa1 = 0;
        int contadorFaixa2 = 0;
        int contadorFaixa3 = 0;
        int contadorFaixa4 = 0;

        for (int i = 1; i <= TOTAL_PESSOAS; i++) {
            System.out.println("\n--- Dados da " + i + "ª pessoa ---");

            System.out.print("Digite a idade: ");
            int idade = scanner.nextInt();

            System.out.print("Digite o peso (kg): ");
            double peso = scanner.nextDouble();

            if (idade >= 1 && idade <= 10) {
                somaPesoFaixa1 += peso;
                contadorFaixa1++;
            } else if (idade >= 11 && idade <= 20) {
                somaPesoFaixa2 += peso;
                contadorFaixa2++;
            } else if (idade >= 21 && idade <= 30) {
                somaPesoFaixa3 += peso;
                contadorFaixa3++;
            } else if (idade >= 31) {
                somaPesoFaixa4 += peso;
                contadorFaixa4++;
            }
        }

        System.out.println("\n");
        System.out.println("      MÉDIA DE PESO POR FAIXA ETÁRIA");
        System.out.println("");

        if (contadorFaixa1 > 0) {
            System.out.printf("De 1 a 10 anos: %.2f kg\n", (somaPesoFaixa1 / contadorFaixa1));
        } else {
            System.out.println("De 1 a 10 anos: Nenhuma pessoa nesta faixa.");
        }

        if (contadorFaixa2 > 0) {
            System.out.printf("De 11 a 20 anos: %.2f kg\n", (somaPesoFaixa2 / contadorFaixa2));
        } else {
            System.out.println("De 11 a 20 anos: Nenhuma pessoa nesta faixa.");
        }

        if (contadorFaixa3 > 0) {
            System.out.printf("De 21 a 30 anos: %.2f kg\n", (somaPesoFaixa3 / contadorFaixa3));
        } else {
            System.out.println("De 21 a 30 anos: Nenhuma pessoa nesta faixa.");
        }

        if (contadorFaixa4 > 0) {
            System.out.printf("Acima de 31 anos: %.2f kg\n", (somaPesoFaixa4 / contadorFaixa4));
        } else {
            System.out.println("Acima de 31 anos: Nenhuma pessoa nesta faixa.");
        }

        System.out.println("");

        scanner.close();
    }
}