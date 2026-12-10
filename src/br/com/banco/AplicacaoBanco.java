import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class AplicacaoBanco {

    private static List<Cliente> clientes = new ArrayList<>();
    private static List<Conta> contas = new ArrayList<>();
    private static int proximoIdCliente = 1;
    private static int proximoNumeroConta = 1;

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in).useLocale(Locale.forLanguageTag("pt-BR"));
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n================================");
            System.out.println("SISTEMA BANCÁRIO");
            System.out.println("================================\n");
            System.out.println("1 - Cadastrar cliente");
            System.out.println("2 - Criar conta");
            System.out.println("3 - Consultar contas");
            System.out.println("4 - Consultar conta");
            System.out.println("5 - Depositar");
            System.out.println("6 - Sacar");
            System.out.println("7 - Transferir");
            System.out.println("0 - Sair\n");
            System.out.print("Escolha uma opção: ");

            while (!entrada.hasNextInt()) {
                System.out.print("Digite um número válido: ");
                entrada.next();
            }
            opcao = entrada.nextInt();
            entrada.nextLine(); // Consome o fim da linha

            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nome = entrada.nextLine();
                    System.out.print("CPF: ");
                    String cpf = entrada.nextLine();

                    Cliente novoCliente = new Cliente(proximoIdCliente++, nome, cpf);
                    clientes.add(novoCliente);
                    System.out.println("Cliente cadastrado! ID: " + novoCliente.getId());
                    break;

                case 2:
                    System.out.print("ID do cliente: ");
                    while (!entrada.hasNextInt()) {
                        System.out.print("Digite um ID válido: ");
                        entrada.next();
                    }
                    int idCliente = entrada.nextInt();
                    entrada.nextLine();

                    Cliente titular = buscarCliente(idCliente);
                    if (titular == null) {
                        System.out.println("Cliente não encontrado.");
                    } else {
                        Conta novaConta = new Conta(proximoNumeroConta++, titular);
                        contas.add(novaConta);
                        System.out.println("Conta criada! Número: " + novaConta.getNumero());
                    }
                    break;

                case 3:
                    if (contas.isEmpty()) {
                        System.out.println("Nenhuma conta cadastrada.");
                    } else {
                        for (Conta c : contas) {
                            System.out.println(c.descrever());
                        }
                    }
                    break;

                case 4:
                    int numConsulta = lerNumeroConta(entrada, "Número da conta: ");
                    Conta contaConsulta = buscarConta(numConsulta);
                    if (contaConsulta == null) {
                        System.out.println("Conta não encontrada.");
                    } else {
                        System.out.println(contaConsulta.descrever());
                    }
                    break;

                case 5:
                    int numDeposito = lerNumeroConta(entrada, "Número da conta: ");
                    Conta contaDeposito = buscarConta(numDeposito);
                    if (contaDeposito == null) {
                        System.out.println("Conta não encontrada.");
                    } else {
                        BigDecimal valorDep = lerValor(entrada, "Valor para depósito: ");
                        boolean sucesso = contaDeposito.depositar(valorDep);
                        if (sucesso) {
                            System.out.println("Depósito realizado com sucesso.");
                        } else {
                            System.out.println("Falha ao realizar depósito. Verifique o valor.");
                        }
                    }
                    break;

                case 6:
                    int numSaque = lerNumeroConta(entrada, "Número da conta: ");
                    Conta contaSaque = buscarConta(numSaque);
                    if (contaSaque == null) {
                        System.out.println("Conta não encontrada.");
                    } else {
                        BigDecimal valorSaq = lerValor(entrada, "Valor para saque: ");
                        boolean sucesso = contaSaque.sacar(valorSaq);
                        if (sucesso) {
                            System.out.println("Saque realizado com sucesso.");
                        } else {
                            System.out.println("Falha ao realizar saque. Saldo insuficiente ou valor inválido.");
                        }
                    }
                    break;

                case 7:
                    int numOrigem = lerNumeroConta(entrada, "Número da conta de origem: ");
                    int numDestino = lerNumeroConta(entrada, "Número da conta de destino: ");
                    BigDecimal valorTransf = lerValor(entrada, "Valor para transferência: ");

                    Conta origem = buscarConta(numOrigem);
                    Conta destino = buscarConta(numDestino);

                    if (origem == null || destino == null) {
                        System.out.println("Conta de origem ou destino não encontrada.");
                    } else {
                        boolean sucesso = transferir(origem, destino, valorTransf);
                        if (sucesso) {
                            System.out.println("Transferência realizada com sucesso.");
                        } else {
                            System.out.println("Não foi possível realizar a transferência.");
                        }
                    }
                    break;

                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida.");
                    break;
            }
        }

        entrada.close();
    }

    public static Conta buscarConta(int numero) {
        for (Conta c : contas) {
            if (c.getNumero() == numero) {
                return c;
            }
        }
        return null;
    }

    // Método provisório (tarefa do Integrante 1 no Exercício 62)
    public static boolean transferir(Conta origem, Conta destino, BigDecimal valor) {
        return false;
    }

    private static Cliente buscarCliente(int id) {
        for (Cliente c : clientes) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    private static int lerNumeroConta(Scanner entrada, String mensagem) {
        System.out.print(mensagem);
        while (!entrada.hasNextInt()) {
            System.out.print("Digite um número de conta válido: ");
            entrada.next();
        }
        int numero = entrada.nextInt();
        entrada.nextLine();
        return numero;
    }

    private static BigDecimal lerValor(Scanner entrada, String mensagem) {
        System.out.print(mensagem);
        while (!entrada.hasNextBigDecimal()) {
            System.out.print("Digite um valor válido (ex: 150,00): ");
            entrada.next();
        }
        BigDecimal valor = entrada.nextBigDecimal();
        entrada.nextLine();
        return valor;
    }
}