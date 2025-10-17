import java.util.Scanner;

public class AudienciaTV {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int totalEspectadores = 0;
        int contCanal4 = 0;
        int contCanal5 = 0;
        int contCanal7 = 0;
        int contCanal12 = 0;

        System.out.println("Digite o canal assistido (4, 5, 7, 12). Digite 0 para finalizar.");

        while (true) {
            System.out.print("Canal: ");
            int canal = scanner.nextInt();

            if (canal == 0) {
                break;
            }

            switch (canal) {
                case 4:
                    contCanal4++;
                    break;
                case 5:
                    contCanal5++;
                    break;
                case 7:
                    contCanal7++;
                    break;
                case 12:
                    contCanal12++;
                    break;
                default:
                    System.out.println("Canal inválido. Tente novamente.");
                    continue;
            }
            totalEspectadores++;
        }

        System.out.println("\n");
        System.out.println("PERCENTUAL DE AUDIÊNCIA");
        System.out.println("");

        if (totalEspectadores > 0) {
            System.out.printf("Canal 4: %.2f%%\n", ((double) contCanal4 / totalEspectadores) * 100);
            System.out.printf("Canal 5: %.2f%%\n", ((double) contCanal5 / totalEspectadores) * 100);
            System.out.printf("Canal 7: %.2f%%\n", ((double) contCanal7 / totalEspectadores) * 100);
            System.out.printf("Canal 12: %.2f%%\n", ((double) contCanal12 / totalEspectadores) * 100);
        } else {
            System.out.println("Nenhum dado de audiência foi inserido.");
        }
        System.out.println("");

        scanner.close();
    }
}
