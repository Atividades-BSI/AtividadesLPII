import java.util.Scanner;

public class CalculadoraSeguro {

    public static double calcularSeguro(int idade, double valorCarro) {
        if (valorCarro <= 0) {
            throw new IllegalArgumentException("O valor do veículo deve ser maior que zero!");
        }

        double seguro = valorCarro * 0.05;

        if (idade < 25) {
            seguro += valorCarro * 0.02;
        }

        return seguro;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Digite a idade do condutor: ");
            int idade = scanner.nextInt();

            if (idade < 18) {
                throw new IdadeInvalidaException("Idade do condutor inválida!");
            }

            System.out.print("Digite o valor do veículo: ");
            double valorCarro = scanner.nextDouble();

            double seguro = calcularSeguro(idade, valorCarro);

            System.out.printf("Valor do seguro: R$ %.2f%n", seguro);

        } catch (IdadeInvalidaException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        } finally {
            System.out.println("Processo encerrado.");
            scanner.close();
        }
    }
}