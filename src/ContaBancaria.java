public class ContaBancaria {

    private double saldo;
    private double limiteChequeEspecial;
    private double valorUsadoDoChequeEspecial;

    public ContaBancaria(double valorInicial) {
        this.saldo = valorInicial;

        if (valorInicial <= 500) {
            this.limiteChequeEspecial = 50.0;
        } else {
            this.limiteChequeEspecial = valorInicial * 0.5;
        }

        this.valorUsadoDoChequeEspecial = 0.0;
    }

    public void consultarSaldo() {
        System.out.printf("Saldo atual: R$ %.2f\n", saldo);
    }

    public void consultarChequeEspecial() {
        System.out.printf("Limite do cheque especial: R$ %.2f\n", limiteChequeEspecial);
    }

    public boolean estaUsandoChequeEspecial() {
        return saldo < 0;
    }

    public void depositar(double valor) {
        if (valor <=0){
            System.out.println("O valor do depósito deve ser maior que zero.");
            return;
        }

        System.out.printf("Depositando R$ %.2f\n", valor);
        saldo += valor;

        // Se estava usando o cheque especial
        if (valorUsadoDoChequeEspecial > 0 && saldo > 0) {
            double taxa = valorUsadoDoChequeEspecial * 0.2;

            if (saldo >= taxa) {
                saldo -= taxa;
                System.out.printf("Taxa de R$ %.2f cobrada por uso do cheque especial.\n", taxa);
                valorUsadoDoChequeEspecial = 0;
            } else {
                System.out.println("Saldo não suficiente para cobrar a taxa de uso do cheque especial.");
            }
        }
    }

    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("O valor do saque deve ser maior que zero.");
            return;
        }

        System.out.printf("Tentando sacar R$ %.2f\n", valor);
        double limiteTotal = saldo + limiteChequeEspecial;

        if (valor <= limiteTotal) {
            saldo -= valor;

            if (saldo < 0) {
                valorUsadoDoChequeEspecial = -saldo; // quanto entrou no cheque especial
            }

            System.out.println("Saque realizado com sucesso!");
        } else {
            System.out.println("Saldo insuficiente, mesmo com o cheque especial.");
        }
    }

    public void pagarBoleto(double valor) {
        if (valor <= 0) {
            System.out.println("O valor do boleto deve ser maior que zero.");
            return;
        }

        System.out.printf("Tentando pagar boleto de R$ %.2f\n", valor);
        double limiteTotal = saldo + limiteChequeEspecial;

        if (valor <= limiteTotal) {
            saldo -= valor;

            if (saldo < 0) {
                valorUsadoDoChequeEspecial = -saldo;
            }

            System.out.println("Boleto pago com sucesso!");
        } else {
            System.out.println("Saldo insuficiente para pagar o boleto.");
        }
    }

    public void exibirUsoDoChequeEspecial() {
        if (!estaUsandoChequeEspecial()) {
            System.out.println("Você não está usando o cheque especial no momento.");
            return;
        }

        double valorDisponivel = limiteChequeEspecial - valorUsadoDoChequeEspecial;
        double taxa = valorUsadoDoChequeEspecial * 0.2;

        System.out.printf("⚠️ Cheque especial em uso!\n");
        System.out.printf("Valor usado do cheque especial: R$ %.2f\n", valorUsadoDoChequeEspecial);
        System.out.printf("Valor ainda disponível: R$ %.2f\n", valorDisponivel);
        System.out.printf("Taxa que será cobrada ao sair do cheque especial: R$ %.2f\n", taxa);
    }
}

