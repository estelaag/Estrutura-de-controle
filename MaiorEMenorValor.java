import java.util.Scanner;

public class MaiorEMenorValor {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int maior = 0;
        int menor = Integer.MAX_VALUE;
        boolean primeiroNumero = true;

        System.out.println("Digite números inteiros e positivos (0 para sair):");

        while (true) {
            System.out.print("Número: ");
            int numero = scanner.nextInt();

            if (numero == 0) {
                break;
            }
            if (numero < 0) {
                System.out.println("Número negativo ignorado.");
                continue;
            }

            if (numero > maior) {
                maior = numero;
            }
            if (numero < menor) {
                menor = numero;
            }
            primeiroNumero = false;
        }

        System.out.println("\n");
        if (primeiroNumero) {
            System.out.println("Nenhum número positivo foi digitado.");
        } else {
            System.out.println("Maior valor digitado: " + maior);
            System.out.println("Menor valor digitado: " + menor);
        }
        System.out.println("");

        scanner.close();
    }
}
