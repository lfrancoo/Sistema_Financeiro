package sistemafinanceiro.view;

import sistemafinanceiro.model.Cliente;
import sistemafinanceiro.model.Conta;
import sistemafinanceiro.service.BancoService;

import java.util.List;
import java.util.Scanner;


//Esta classe apenas lê entradas, chama o serviço e exibe resultados.


public class Menu {

    private final Scanner scanner = new Scanner(System.in);
    private final BancoService bancoService = new BancoService();

    public void iniciar() {
        int opcao;
        do {
            exibirMenuPrincipal();
            opcao = lerInteiro("Escolha uma opção: ");
            switch (opcao) {
                case 1:
                    menuClientes();
                    break;
                case 2:
                    menuContas();
                    break;
                case 3:
                    menuOperacoes();
                    break;
                case 0:
                    System.out.println("Encerrando o sistema. Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private void exibirMenuPrincipal() {
        System.out.println("\n===== SISTEMA FINANCEIRO =====");
        System.out.println("1 - Clientes");
        System.out.println("2 - Contas");
        System.out.println("3 - Operações");
        System.out.println("0 - Sair");
    }

    // ---------------------- CLIENTES ----------------------

    private void menuClientes() {
        int opcao;
        do {
            System.out.println("\n--- CLIENTES ---");
            System.out.println("1 - Cadastrar cliente");
            System.out.println("2 - Listar clientes");
            System.out.println("3 - Buscar cliente");
            System.out.println("4 - Excluir cliente");
            System.out.println("0 - Voltar");
            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {
                case 1:
                    cadastrarCliente();
                    break;
                case 2:
                    listarClientes();
                    break;
                case 3:
                    buscarCliente();
                    break;
                case 4:
                    excluirCliente();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private void cadastrarCliente() {
        String cpf = lerTexto("CPF: ");
        String nome = lerTexto("Nome: ");
        String email = lerTexto("Email: ");
        String telefone = lerTexto("Telefone: ");

        boolean sucesso = bancoService.cadastrarCliente(new Cliente(cpf, nome, email, telefone));
        System.out.println(sucesso
                ? "Cliente cadastrado com sucesso!"
                : "Já existe um cliente cadastrado com esse CPF.");
    }

    private void listarClientes() {
        List<Cliente> clientes = bancoService.listarClientes();
        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }
        clientes.forEach(System.out::println);
    }

    private void buscarCliente() {
        String cpf = lerTexto("CPF do cliente: ");
        bancoService.buscarClientePorCpf(cpf)
                .ifPresentOrElse(
                        System.out::println,
                        () -> System.out.println("Cliente não encontrado.")
                );
    }

    private void excluirCliente() {
        String cpf = lerTexto("CPF do cliente: ");
        try {
            boolean sucesso = bancoService.excluirCliente(cpf);
            System.out.println(sucesso ? "Cliente excluído com sucesso!" : "Cliente não encontrado.");
        } catch (IllegalStateException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    // ---------------------- CONTAS ----------------------

    private void menuContas() {
        int opcao;
        do {
            System.out.println("\n--- CONTAS ---");
            System.out.println("1 - Criar conta corrente");
            System.out.println("2 - Criar conta poupança");
            System.out.println("3 - Consultar conta");
            System.out.println("4 - Listar contas");
            System.out.println("0 - Voltar");
            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {
                case 1:
                    criarContaCorrente();
                    break;
                case 2:
                    criarContaPoupanca();
                    break;
                case 3:
                    consultarConta();
                    break;
                case 4:
                    listarContas();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private void criarContaCorrente() {
        try {
            String cpf = lerTexto("CPF do titular: ");
            double limite = lerDouble("Limite de cheque especial: ");
            Conta conta = bancoService.criarContaCorrente(cpf, limite);
            System.out.println("Conta criada: " + conta);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void criarContaPoupanca() {
        try {
            String cpf = lerTexto("CPF do titular: ");
            Conta conta = bancoService.criarContaPoupanca(cpf);
            System.out.println("Conta criada: " + conta);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void consultarConta() {
        int numero = lerInteiro("Número da conta: ");
        bancoService.buscarContaPorNumero(numero)
                .ifPresentOrElse(
                        System.out::println,
                        () -> System.out.println("Conta não encontrada.")
                );
    }

    private void listarContas() {
        List<Conta> contas = bancoService.listarContas();
        if (contas.isEmpty()) {
            System.out.println("Nenhuma conta cadastrada.");
            return;
        }
        contas.forEach(System.out::println);
    }

    // ---------------------- OPERAÇÕES ----------------------

    private void menuOperacoes() {
        int opcao;
        do {
            System.out.println("\n--- OPERAÇÕES ---");
            System.out.println("1 - Depositar");
            System.out.println("2 - Sacar");
            System.out.println("3 - Transferir");
            System.out.println("4 - Consultar saldo");
            System.out.println("0 - Voltar");
            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {
                case 1:
                    depositar();
                    break;
                case 2:
                    sacar();
                    break;
                case 3:
                    transferir();
                    break;
                case 4:
                    consultarSaldo();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private void depositar() {
        try {
            int numero = lerInteiro("Número da conta: ");
            double valor = lerDouble("Valor a depositar: ");
            bancoService.depositar(numero, valor);
            System.out.println("Depósito realizado com sucesso!");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void sacar() {
        try {
            int numero = lerInteiro("Número da conta: ");
            double valor = lerDouble("Valor a sacar: ");
            boolean sucesso = bancoService.sacar(numero, valor);
            System.out.println(sucesso
                    ? "Saque realizado com sucesso!"
                    : "Saldo insuficiente para realizar o saque.");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void transferir() {
        try {
            int origem = lerInteiro("Número da conta de origem: ");
            int destino = lerInteiro("Número da conta de destino: ");
            double valor = lerDouble("Valor a transferir: ");
            boolean sucesso = bancoService.transferir(origem, destino, valor);
            System.out.println(sucesso
                    ? "Transferência realizada com sucesso!"
                    : "Saldo insuficiente para realizar a transferência.");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void consultarSaldo() {
        try {
            int numero = lerInteiro("Número da conta: ");
            double saldo = bancoService.consultarSaldo(numero);
            System.out.printf("Saldo atual: R$ %.2f%n", saldo);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    // ---------------------- LEITURA AUXILIAR ----------------------

    private int lerInteiro(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine();
            try {
                return Integer.parseInt(entrada.trim());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, digite um número inteiro válido.");
            }
        }
    }

    private double lerDouble(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine();
            try {
                return Double.parseDouble(entrada.trim().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Por favor, digite um valor numérico válido.");
            }
        }
    }

    private String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine();
    }
}
