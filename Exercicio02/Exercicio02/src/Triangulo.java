import java.util.Scanner;

public class Triangulo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double a, b, c;

        System.out.print("Lado A: ");
        a = sc.nextDouble();

        System.out.print("Lado B: ");
        b = sc.nextDouble();

        System.out.print("Lado C: ");
        c = sc.nextDouble();

        // Verifica se é um triângulo válido
        if (a + b > c && a + c > b && b + c > a) {

            if (a == b && b == c) {
                System.out.println("Triângulo Equilátero");
            } else if (a == b || a == c || b == c) {
                System.out.println("Triângulo Isósceles");
            } else {
                System.out.println("Triângulo Escaleno");
            }

        } else {
            System.out.println("Os valores não formam um triângulo.");
        }

        sc.close();
    }
}