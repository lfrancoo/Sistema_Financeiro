# Sistema Financeiro

Projeto de portfólio em Java, no mesmo estilo do Sistema de Biblioteca, explorando
POO, encapsulamento, separação em pacotes e, agora, **herança**.

## Como executar

Compile e rode a partir da pasta `src`:

```bash
cd src
javac -d ../bin $(find . -name "*.java")
cd ../bin
java sistemafinanceiro.Main
```

Ou, se estiver usando uma IDE (IntelliJ, Eclipse, VS Code), basta importar a pasta
`sistema-financeiro` como um projeto Java e rodar a classe `Main`.

## Estrutura

```
src/sistemafinanceiro/
├── Main.java
├── model/
│   ├── Cliente.java
│   ├── Conta.java            (abstrata)
│   ├── ContaCorrente.java    (extends Conta)
│   └── ContaPoupanca.java    (extends Conta)
├── service/
│   └── BancoService.java     (regras de negócio)
└── view/
    └── Menu.java             (interação via console)
```

## Conceitos praticados

- **Herança**: `ContaCorrente` e `ContaPoupanca` estendem a classe abstrata `Conta`,
  reaproveitando saldo, número da conta, titular e depósito.
- **Polimorfismo**: `Conta.sacar()` é abstrato — cada subclasse implementa sua
  própria regra (a corrente considera o limite de cheque especial, a poupança não).
  O `BancoService` chama `conta.sacar(valor)` sem saber qual subtipo está por trás.
- **Encapsulamento**: atributos como `saldo` são privados e só podem ser alterados
  através de métodos da própria classe (`depositar`, `debitar`).
- **Abstração**: `Conta` não pode ser instanciada diretamente — só faz sentido
  como uma conta corrente ou poupança.
- **Separação de responsabilidades**: `model` guarda dados e regras próprias de
  cada entidade, `service` concentra a lógica de negócio, `view` cuida só da
  interação com o usuário.

## Regras de negócio implementadas

- Um saque não pode ultrapassar o saldo disponível (ou saldo + limite, na conta
  corrente).
- Uma transferência só ocorre se a conta de origem tiver saldo suficiente para o
  saque — a transferência primeiro tenta sacar da origem, e só deposita no destino
  se o saque for bem-sucedido.
- Toda conta pertence a um cliente já cadastrado.
- Um cliente não pode ser excluído se ainda tiver contas ativas.

## Possíveis evoluções (para você exercitar mais)

- Persistência em arquivo (CSV/texto), como no projeto de chamada pública.
- Histórico de transações por conta (lista de extratos).
- Validação de CPF.
- Testes unitários para as regras de saque/transferência.
- Uma terceira subclasse de `Conta` (ex.: `ContaInvestimento`) para reforçar o
  polimorfismo.
