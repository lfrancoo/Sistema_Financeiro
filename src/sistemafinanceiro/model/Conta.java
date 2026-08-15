package sistemafinanceiro.model;

/**
 * Classe abstrata que representa uma conta bancária genérica.
 * Não pode ser instanciada diretamente: só faz sentido existir
 * como uma especialização (ContaCorrente, ContaPoupanca, ...).
 *
 * Concentra o que é comum a toda conta (número, saldo, titular,
 * depósito) e deixa a regra de saque para cada subclasse decidir,
 * já que cada tipo de conta tem uma regra de negócio diferente.
 */
public abstract class Conta {

    private static int proximoNumero = 1;

    private final int numero;
    private double saldo;
    private final Cliente titular;

    protected Conta(Cliente titular) {
        this.numero = proximoNumero++;
        this.titular = titular;
        this.saldo = 0.0;
    }

    public void depositar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("O valor do depósito deve ser maior que zero.");
        }
        this.saldo += valor;
    }

    /**
     * Tenta sacar o valor informado. Cada subclasse implementa sua
     * própria regra (ex.: conta corrente pode ter limite de cheque
     * especial, conta poupança não).
     *
     * @return true se o saque foi realizado, false caso contrário.
     */
    public abstract boolean sacar(double valor);

    /**
     * Retorna um rótulo com o tipo da conta, usado em listagens.
     * Cada subclasse sobrescreve para se identificar.
     */
    public abstract String getTipo();

    protected void debitar(double valor) {
        this.saldo -= valor;
    }

    public int getNumero() {
        return numero;
    }

    public double getSaldo() {
        return saldo;
    }

    public Cliente getTitular() {
        return titular;
    }

    @Override
    public String toString() {
        return String.format(
                "Conta %s [nº %d] - Titular: %s - Saldo: R$ %.2f",
                getTipo(), numero, titular.getNome(), saldo
        );
    }
}
