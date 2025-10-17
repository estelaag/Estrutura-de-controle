public class MúltiplasTabuadas {

    public static void main(String[] args) {

        System.out.println(" ");
        System.out.println("   Exibindo as Tabuadas de 1 a 10");
        System.out.println(" ");

        for (int numero = 1; numero <= 10; numero++) {

            System.out.println("\n---------- Tabuada do " + numero + " ----------");

            for (int multiplicador = 1; multiplicador <= 10; multiplicador++) {

                int resultado = numero * multiplicador;

                System.out.printf("%d x %2d = %2d\n", numero, multiplicador, resultado);
            }
        }

        System.out.println("\n");
    }
}
