import java.util.Locale;
import java.util.Scanner;

public class EstatisticasDeGrupo {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        final int TOTAL_PESSOAS = 10;

        int somaIdades = 0;
        int contadorPesoAltura = 0;

        int contadorAlturaSuperior190 = 0;
        int contadorIdadeEAltura = 0;

        for (int i = 1; i <= TOTAL_PESSOAS; i++) {
            System.out.println("\n--- Dados da " + i + "ª pessoa ---");

            System.out.print("Digite a idade: ");
            int idade = scanner.nextInt();

            System.out.print("Digite o peso (kg): ");
            double peso = scanner.nextDouble();

            System.out.print("Digite a altura (m): ");
            double altura = scanner.nextDouble();

            somaIdades += idade;

            if (peso > 90 && altura < 1.50) {
                contadorPesoAltura++;
            }

            if (altura > 1.90) {
                contadorAlturaSuperior190++;
                if (idade >= 10 && idade <= 30) {
                    contadorIdadeEAltura++;
                }
            }
        }

        double mediaIdades = (double) somaIdades / TOTAL_PESSOAS;

        double porcentagemIdadeAltura = 0.0;
        if (contadorAlturaSuperior190 > 0) {
            porcentagemIdadeAltura = ((double) contadorIdadeEAltura / contadorAlturaSuperior190) * 100.0;
        }

        System.out.println("\n");
        System.out.println("RESULTADO");
        System.out.println(" ");
        System.out.printf("Média das idades: %.2f anos\n", mediaIdades);
        System.out.println("Pessoas com mais de 90 kg e menos de 1,50 m: " + contadorPesoAltura);

        if (contadorAlturaSuperior190 > 0) {
            System.out.printf("Porcentagem de pessoas com 10-30 anos (dentre os que medem > 1,90 m): %.2f%%\n",
                    porcentagemIdadeAltura);
        } else {
            System.out.println(
                    "Porcentagem de pessoas com 10-30 anos (dentre os que medem > 1,90 m): N/A (Ninguém mede mais de 1,90 m)");
        }

        System.out.println(" ");

        scanner.close();
    }
}