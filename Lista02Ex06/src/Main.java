import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o codigo do produto: ");
        int codigo = entrada.nextInt();

        System.out.print("Digite a quantidade comprada: ");
        int quantidade = entrada.nextInt();

        double precoUnitario;

        if (codigo >= 1 && codigo <= 10) {
            precoUnitario = 10.00;
        } else if (codigo >= 11 && codigo <= 20) {
            precoUnitario = 15.00;
        } else if (codigo >= 21 && codigo <= 30) {
            precoUnitario = 20.00;
        } else if (codigo >= 31 && codigo <= 40) {
            precoUnitario = 30.00;
        } else {
            System.out.println("Codigo de produto invalido!");
            entrada.close();
            return;
        }

        double total = precoUnitario * quantidade;

        double porcentagem;

        if (total <= 250) {
            porcentagem = 0.05;
        } else if (total <= 500) {
            porcentagem = 0.10;
        } else {
            porcentagem = 0.15;
        }

        double desconto = total * porcentagem;
        double precoFinal = total - desconto;

        System.out.printf("Preco unitario: R$ %.2f%n", precoUnitario);
        System.out.printf("Preco total: R$ %.2f%n", total);
        System.out.printf("Valor do desconto: R$ %.2f%n", desconto);
        System.out.printf("Preco final: R$ %.2f%n", precoFinal);

        entrada.close();
    }
}