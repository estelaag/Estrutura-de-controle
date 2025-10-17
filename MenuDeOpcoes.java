import java.util.Locale;
import java.util.Scanner;

public class MenuDeOpcoes {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);
        int opcao = 0;

        do {
            System.out.println("\n---------- MENU DE OPÇÕES ----------");
            System.out.println("1. Novo salário");
            System.out.println("2. Férias");
            System.out.println("3. Décimo terceiro");
            System.out.println("4. Sair");
            System.out.print("Digite a opção desejada: ");

            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o salário: R$ ");
                    double salario = scanner.nextDouble();
                    double novoSalario;
                    if (salario < 210)
                        novoSalario = salario * 1.15;
                    else if (salario <= 600)
                        novoSalario = salario * 1.10;
                    else
                        novoSalario = salario * 1.05;
                    System.out.printf("Novo salário: R$ %.2f\n", novoSalario);
                    break;
                case 2:
                    System.out.print("Digite o salário: R$ ");
                    salario = scanner.nextDouble();
                    double ferias = salario + (salario / 3.0);
                    System.out.printf("Valor das férias: R$ %.2f\n", ferias);
                    break;
                case 3:
                    System.out.print("Digite o salário: R$ ");
                    salario = scanner.nextDouble();
                    System.out.print("Digite o número de meses trabalhados (1-12): ");
                    int meses = scanner.nextInt();
                    if (meses >= 1 && meses <= 12) {
                        double decimoTerceiro = (salario * meses) / 12.0;
                        System.out.printf("Valor do décimo terceiro: R$ %.2f\n", decimoTerceiro);
                    } else {
                        System.out.println("Número de meses inválido.");
                    }
                    break;
                case 4:
                    System.out.println("Encerrando programa.");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 4);

        scanner.close();
    }
}
