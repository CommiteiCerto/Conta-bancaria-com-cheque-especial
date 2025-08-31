# 💰 Simulador de Conta Bancária - Java OOP

Este projeto é um exercício prático em **Java** com foco em **abstração**, **encapsulamento** e **lógica de programação**, que simula uma **conta bancária com cheque especial, operações de débito, crédito e cobrança de taxa**.

---

## 📚 Funcionalidades implementadas

- Consultar saldo
- Consultar limite de cheque especial
- Verificar se a conta está usando cheque especial
- Depositar dinheiro
- Sacar dinheiro
- Pagar boletos
- Cobrar taxa de 20% do valor usado do cheque especial
- Menu interativo no terminal com opção de sair

---

## 📏 Regras de negócio

| Regra | Detalhes |
|-------|----------|
| Cheque especial fixo de R$50 | Se o depósito inicial for ≤ R$500 |
| Cheque especial de 50% | Se o depósito inicial for > R$500 |
| Saques e boletos | Podem usar o cheque especial |
| Uso do cheque especial | Saldo pode ficar negativo |
| Taxa de 20% | Aplicada ao sair do cheque especial |
| Exibição explicativa | Informa quanto foi usado e quanto será cobrado |

---

## 🧱 Estrutura de Classes

### ✅ `ContaBancaria.java`

Classe principal com os seguintes métodos:

- `consultarSaldo()`
- `consultarChequeEspecial()`
- `estaUsandoChequeEspecial()`
- `depositar(double valor)`
- `sacar(double valor)`
- `pagarBoleto(double valor)`
- `exibirUsoDoChequeEspecial()`

### ✅ `Main.java`

Controlador com menu interativo:

