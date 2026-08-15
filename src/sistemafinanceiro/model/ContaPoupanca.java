package sistemafinanceiro.model;

/**
 * Conta poupança: só permite saque dentro do saldo disponível
 * (sem cheque especial), e possui rendimento próprio.
 */
public class ContaPoupanca extends Conta {

    private static final double TAXA_RENDIMENTO_PADRAO = 0.005; // 0,5% ao mês

    public ContaPoupanca(Cliente titular) {
        super(titular);
    }

    @Override
    public boolean sacar(double valor) {
        if (valor <= 0) {
            return false;
        }
        if (valor <= getSaldo()) {
            debitar(valor);
            return true;
        }
        return false;
    }

    /**
     * Aplica o rendimento padrão da poupança sobre o saldo atual.
     * Funcionalidade exclusiva desta subclasse, que não existe
     * na conta corrente — reforça a ideia de especialização.
     */
    public void aplicarRendimento() {
        depositar(getSaldo() * TAXA_RENDIMENTO_PADRAO);
    }

    @Override
    public String getTipo() {
        return "Poupança";
    }
}
