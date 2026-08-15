package sistemafinanceiro.service;

import sistemafinanceiro.model.Cliente;
import sistemafinanceiro.model.Conta;
import sistemafinanceiro.model.ContaCorrente;
import sistemafinanceiro.model.ContaPoupanca;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Centraliza as regras de negócio do sistema: cadastro de clientes,
 * criação de contas e operações financeiras.
 *
 * As telas (Menu) não acessam as listas diretamente, apenas
 * chamam métodos deste serviço.
 */
public class BancoService {

    private final List<Cliente> clientes = new ArrayList<>();
    private final List<Conta> contas = new ArrayList<>();

    // ---------------------- CLIENTES ----------------------

    public boolean cadastrarCliente(Cliente cliente) {
        if (buscarClientePorCpf(cliente.getCpf()).isPresent()) {
            return false; // já existe cliente com esse CPF
        }
        clientes.add(cliente);
        return true;
    }

    public List<Cliente> listarClientes() {
        return new ArrayList<>(clientes);
    }

    public Optional<Cliente> buscarClientePorCpf(String cpf) {
        return clientes.stream()
                .filter(c -> c.getCpf().equals(cpf))
                .findFirst();
    }

    /**
     * Remove um cliente, desde que ele não possua contas ativas.
     */
    public boolean excluirCliente(String cpf) {
        Optional<Cliente> clienteOpt = buscarClientePorCpf(cpf);
        if (clienteOpt.isEmpty()) {
            return false;
        }
        boolean possuiContas = contas.stream()
                .anyMatch(conta -> conta.getTitular().getCpf().equals(cpf));
        if (possuiContas) {
            throw new IllegalStateException("Não é possível excluir um cliente que possui contas ativas.");
        }
        clientes.remove(clienteOpt.get());
        return true;
    }

    // ---------------------- CONTAS ----------------------

    public ContaCorrente criarContaCorrente(String cpfTitular, double limiteChequeEspecial) {
        Cliente titular = buscarClientePorCpf(cpfTitular)
                .orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado para o CPF informado."));
        ContaCorrente conta = new ContaCorrente(titular, limiteChequeEspecial);
        contas.add(conta);
        return conta;
    }

    public ContaPoupanca criarContaPoupanca(String cpfTitular) {
        Cliente titular = buscarClientePorCpf(cpfTitular)
                .orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado para o CPF informado."));
        ContaPoupanca conta = new ContaPoupanca(titular);
        contas.add(conta);
        return conta;
    }

    public List<Conta> listarContas() {
        return new ArrayList<>(contas);
    }

    public List<Conta> listarContasPorCliente(String cpf) {
        List<Conta> resultado = new ArrayList<>();
        for (Conta conta : contas) {
            if (conta.getTitular().getCpf().equals(cpf)) {
                resultado.add(conta);
            }
        }
        return resultado;
    }

    public Optional<Conta> buscarContaPorNumero(int numero) {
        return contas.stream()
                .filter(c -> c.getNumero() == numero)
                .findFirst();
    }

    // ---------------------- OPERAÇÕES ----------------------

    public void depositar(int numeroConta, double valor) {
        Conta conta = buscarContaPorNumero(numeroConta)
                .orElseThrow(() -> new IllegalArgumentException("Conta não encontrada."));
        conta.depositar(valor);
    }

    /**
     * @return true se o saque foi realizado, false se não havia saldo/limite suficiente.
     */
    public boolean sacar(int numeroConta, double valor) {
        Conta conta = buscarContaPorNumero(numeroConta)
                .orElseThrow(() -> new IllegalArgumentException("Conta não encontrada."));
        return conta.sacar(valor);
    }

    /**
     * Transfere um valor entre duas contas. Só efetiva o depósito na
     * conta destino se o saque na conta origem for bem-sucedido —
     * é assim que a regra "saldo suficiente" é garantida.
     *
     * @return true se a transferência foi realizada, false caso contrário.
     */
    public boolean transferir(int numeroContaOrigem, int numeroContaDestino, double valor) {
        Conta origem = buscarContaPorNumero(numeroContaOrigem)
                .orElseThrow(() -> new IllegalArgumentException("Conta de origem não encontrada."));
        Conta destino = buscarContaPorNumero(numeroContaDestino)
                .orElseThrow(() -> new IllegalArgumentException("Conta de destino não encontrada."));

        if (origem.getNumero() == destino.getNumero()) {
            throw new IllegalArgumentException("Conta de origem e destino não podem ser a mesma.");
        }

        if (origem.sacar(valor)) {
            destino.depositar(valor);
            return true;
        }
        return false;
    }

    public double consultarSaldo(int numeroConta) {
        Conta conta = buscarContaPorNumero(numeroConta)
                .orElseThrow(() -> new IllegalArgumentException("Conta não encontrada."));
        return conta.getSaldo();
    }
}
