import java.util.Scanner;

public class ContagemDeNumerosPrimos {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int contadorPrimos = 0;

        System.out.println("Digite 10 números inteiros:");

        for (int i = 1; i <= 10; i++) {
            System.out.print(i + "º número: ");
            int numero = scanner.nextInt();

            if (ehPrimo(numero)) {
                contadorPrimos++;
            }
        }

        System.out.println("\n");
        System.out.println("RESULTADO");
        System.out.println(" ");
        System.out.println("Quantidade de números primos digitados: " + contadorPrimos);
        System.out.println(" ");

        scanner.close();
    }

    public static boolean ehPrimo(int numero) {
        if (numero <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(numero); i++) {
            if (numero % i == 0) {
                return false;
            }
        }
        return true;
    }
}