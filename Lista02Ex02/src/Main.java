import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o consumo em kWh: ");
        double consumo = entrada.nextDouble();

        double valorConta;

        if (consumo <= 100) {
            valorConta = consumo * 0.50;
        } else if (consumo <= 200) {
            valorConta = consumo * 0.70;
        } else {
            valorConta = consumo * 0.90;
        }

        System.out.printf("Valor da conta: R$ %.2f%n", valorConta);

        entrada.close();
    }
}