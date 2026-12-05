import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite a temperatura em Celsius: ");
        double celsius = entrada.nextDouble();

        System.out.println("Escolha a conversao:");
        System.out.println("1 - Fahrenheit");
        System.out.println("2 - Kelvin");

        System.out.print("Digite a opcao desejada: ");
        int opcao = entrada.nextInt();

        if (opcao == 1) {
            double fahrenheit = celsius * 1.8 + 32;

            System.out.printf("Temperatura em Fahrenheit: %.2f%n", fahrenheit);
        } else if (opcao == 2) {
            double kelvin = celsius + 273.15;

            System.out.printf("Temperatura em Kelvin: %.2f%n", kelvin);
        } else {
            System.out.println("Opcao invalida!");
        }

        entrada.close();
    }
}