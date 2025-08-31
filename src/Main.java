import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Bem-vindo ao Banco da vida da gente ===");
        System.out.print("Digite o valor inicial da conta: R$ ");
        double valorInicial = scanner.nextDouble();

        ContaBancaria conta = new ContaBancaria(valorInicial);

        int opcao;

        do {
            System.out.println("\n=== MENU CONTA BANCÁRIA ===");
            System.out.println("1 - Consultar saldo");
            System.out.println("2 - Consultar limite do cheque especial");
            System.out.println("3 - Verificar uso do cheque especial");
            System.out.println("4 - Depositar dinheiro");
            System.out.println("5 - Sacar dinheiro");
            System.out.println("6 - Pagar boleto");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();

            switch (opcao) {
                case 1 -> conta.consultarSaldo();
                case 2 -> conta.consultarChequeEspecial();
                case 3 -> conta.exibirUsoDoChequeEspecial();
                case 4 -> {
                    System.out.print("Valor para depósito: R$ ");
                    double valor = scanner.nextDouble();
                    conta.depositar(valor);
                }
                case 5 -> {
                    System.out.print("Valor para saque: R$ ");
                    double valor = scanner.nextDouble();
                    conta.sacar(valor);
                }
                case 6 -> {
                    System.out.print("Valor do boleto: R$ ");
                    double valor = scanner.nextDouble();
                    conta.pagarBoleto(valor);
                }
                case 0 -> System.out.println("Saindo... Obrigado por usar o Banco da vida da gente!");
                default -> System.out.println("Opção inválida. Tente novamente.");
            }

        } while (opcao != 0);
    }
}
