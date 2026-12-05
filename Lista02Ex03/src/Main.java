import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite um numero: ");
        int numero = entrada.nextInt();

        if (numero % 2 == 0) {
            int quadrado = numero * numero;

            System.out.println("O numero e PAR.");
            System.out.println("O quadrado e: " + quadrado);
        } else {
            int cubo = numero * numero * numero;

            System.out.println("O numero e IMPAR.");
            System.out.println("O cubo e: " + cubo);
        }

        entrada.close();
    }
}