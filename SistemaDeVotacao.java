import java.util.Scanner;

public class SistemaDeVotacao {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int votosCandidato1 = 0, votosCandidato2 = 0, votosCandidato3 = 0, votosCandidato4 = 0;
        int votosNulos = 0, votosBrancos = 0, totalVotos = 0;

        System.out.println("---------- URNA ELETRÔNICA ----------");
        System.out.println("Digite o código do seu voto:");
        System.out.println("1, 2, 3, 4 - Voto para Candidato");
        System.out.println("5 - Voto Nulo");
        System.out.println("6 - Voto em Branco");
        System.out.println("0 - Encerrar Votação");

        while (true) {
            System.out.print("\nSeu voto: ");
            int voto = scanner.nextInt();

            if (voto == 0) {
                break; // Encerra o loop de votação
            }

            switch (voto) {
                case 1:
                    votosCandidato1++;
                    break;
                case 2:
                    votosCandidato2++;
                    break;
                case 3:
                    votosCandidato3++;
                    break;
                case 4:
                    votosCandidato4++;
                    break;
                case 5:
                    votosNulos++;
                    break;
                case 6:
                    votosBrancos++;
                    break;
                default:
                    System.out.println("Voto inválido. Tente novamente.");
                    continue;
            }
            totalVotos++;
        }

        System.out.println("\n");
        System.out.println("RESULTADO DA VOTAÇÃO");
        System.out.println("");

        if (totalVotos > 0) {
            System.out.println("Total de votos para o Candidato 1: " + votosCandidato1);
            System.out.println("Total de votos para o Candidato 2: " + votosCandidato2);
            System.out.println("Total de votos para o Candidato 3: " + votosCandidato3);
            System.out.println("Total de votos para o Candidato 4: " + votosCandidato4);
            System.out.println("Total de votos Nulos: " + votosNulos);
            System.out.println("Total de votos em Branco: " + votosBrancos);
            System.out.println("");

            double percNulos = ((double) votosNulos / totalVotos) * 100.0;
            double percBrancos = ((double) votosBrancos / totalVotos) * 100.0;

            System.out.printf("Porcentagem de votos Nulos sobre o total: %.2f%%\n", percNulos);
            System.out.printf("Porcentagem de votos em Branco sobre o total: %.2f%%\n", percBrancos);
        } else {
            System.out.println("Nenhum voto foi computado.");
        }
        System.out.println("");

        scanner.close();
    }
}
