import java.util.Scanner;

public class Contador {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int N;

        System.out.print("Digite N: ");
        N = sc.nextInt();

        if (N <= 0) {
            System.out.println("Valor inválido. N deve ser maior que zero.");
        } else {
            int contador = 1;

            while (contador <= N) {
                System.out.println(contador);
                contador++;
            }

            System.out.println("Contagem concluída.");
        }

        sc.close();
    }
}