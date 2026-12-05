import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o primeiro numero: ");
        int numero1 = entrada.nextInt();

        System.out.print("Digite o segundo numero: ");
        int numero2 = entrada.nextInt();

        System.out.print("Digite o terceiro numero: ");
        int numero3 = entrada.nextInt();

        if (numero1 >= numero2 && numero1 >= numero3) {
            System.out.println("O maior numero e: " + numero1);
        } else if (numero2 >= numero1 && numero2 >= numero3) {
            System.out.println("O maior numero e: " + numero2);
        } else {
            System.out.println("O maior numero e: " + numero3);
        }

        entrada.close();
    }
}