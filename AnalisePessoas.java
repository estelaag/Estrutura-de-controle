import java.util.Locale;
import java.util.Scanner;

public class AnalisePessoas {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        double somaSalarios = 0;
        int totalPessoas = 0;
        int maiorIdade = 0;
        int menorIdade = Integer.MAX_VALUE;
        int mulheresAte200 = 0;

        double menorSalario = Double.MAX_VALUE;
        int idadeMenorSalario = 0;
        char sexoMenorSalario = ' ';

        System.out.println("Digite os dados (idade, sexo [M/F], salário). Idade negativa para sair.");

        while (true) {
            System.out.print("\nIdade: ");
            int idade = scanner.nextInt();
            if (idade < 0) {
                break;
            }

            System.out.print("Sexo (M/F): ");
            char sexo = scanner.next().toUpperCase().charAt(0);

            System.out.print("Salário: R$ ");
            double salario = scanner.nextDouble();

            somaSalarios += salario;
            totalPessoas++;

            if (idade > maiorIdade)
                maiorIdade = idade;
            if (idade < menorIdade)
                menorIdade = idade;

            if (sexo == 'F' && salario <= 200) {
                mulheresAte200++;
            }

            if (salario < menorSalario) {
                menorSalario = salario;
                idadeMenorSalario = idade;
                sexoMenorSalario = sexo;
            }
        }

        System.out.println("\n");
        System.out.println("RESULTADO DA PESQUISA");
        System.out.println("");

        if (totalPessoas > 0) {
            System.out.printf("Média de salários do grupo: R$ %.2f\n", (somaSalarios / totalPessoas));
            System.out.println("Maior idade do grupo: " + maiorIdade + " anos");
            System.out.println("Menor idade do grupo: " + menorIdade + " anos");
            System.out.println("Mulheres com salário até R$ 200,00: " + mulheresAte200);
            System.out.printf("Dados da pessoa com menor salário (R$ %.2f): Idade %d, Sexo %c\n",
                    menorSalario, idadeMenorSalario, sexoMenorSalario);
        } else {
            System.out.println("Nenhum dado foi inserido.");
        }
        System.out.println("");

        scanner.close();
    }
}
