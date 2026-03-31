import java.util.Scanner;

public class Tabuada {
    public static void main(String[] args) {

        // Criando o Scanner corretamente
        Scanner scanner = new Scanner(System.in);

        int numero;
        int multiplicador = 1;

        System.out.print("Digite o número: ");
        numero = scanner.nextInt();

        // Loop da tabuada
        while (multiplicador <= 10) {
            System.out.println(numero + " x " + multiplicador + " = " + (numero * multiplicador));
            multiplicador++;
        }

        // Fechando o Scanner
        scanner.close();
    }
}