package sistemafinanceiro.model;

/**
 * Conta corrente: permite saque além do saldo, até um limite
 * de cheque especial definido na criação da conta.
 */
public class ContaCorrente extends Conta {

    private final double limiteChequeEspecial;

    public ContaCorrente(Cliente titular, double limiteChequeEspecial) {
        super(titular);
        if (limiteChequeEspecial < 0) {
            throw new IllegalArgumentException("O limite de cheque especial não pode ser negativo.");
        }
        this.limiteChequeEspecial = limiteChequeEspecial;
    }

    @Override
    public boolean sacar(double valor) {
        if (valor <= 0) {
            return false;
        }
        if (valor <= getSaldo() + limiteChequeEspecial) {
            debitar(valor);
            return true;
        }
        return false;
    }

    public double getLimiteChequeEspecial() {
        return limiteChequeEspecial;
    }

    @Override
    public String getTipo() {
        return "Corrente";
    }
}
