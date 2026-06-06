package app;

import java.util.*;

import entities.*;
import service.*;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ClienteService clienteService = new ClienteService();
        FuncionarioService funcionarioService = new FuncionarioService();
        MedicamentoService medicamentoService = new MedicamentoService();
        VendasService vendasService = new VendasService();
        FolhaPagamentoService folhaPagamentoService = new FolhaPagamentoService();

        UsuarioService usuarioService =
                new UsuarioService();

        System.out.print("Login: ");
        String login = scanner.nextLine();

        System.out.print("Senha: ");
        String senha = scanner.nextLine();

        Usuario usuarioLogado =
                usuarioService.autenticar(login, senha);

        if (usuarioLogado == null) {

            System.out.println("Login inválido!");
            return;
        }

        String nivelAcessoUsuario = usuarioLogado.getNivelAcesso();

        if(nivelAcessoUsuario
                .equals("ADMINISTRADOR")) {

            System.out.println(
                    "Acesso total liberado."
            );
        }

        if(nivelAcessoUsuario
                .equals("GERENTE")) {

            System.out.println(
                    "Acesso de gerente."
            );
        }

        if(nivelAcessoUsuario
                .equals("FUNCIONARIO")) {

            System.out.println(
                    "Acesso funcionário."
            );
        }

        System.out.println(
                "Bem-vindo: " + usuarioLogado.getLogin()
        );

        System.out.println(
                "Acesso: " + nivelAcessoUsuario
        );


        int opcao;

        do {

            System.out.println("\n====== SISTEMA DE GESTÃO ======");
            System.out.println("1 - Clientes"); // GERENTE
            System.out.println("2 - Funcionários"); // GERENTE
            System.out.println("3 - Medicamentos"); // FUNCIONARIO
            System.out.println("4 - Vendas"); //FUNCIONARIO / GERENTE
            System.out.println("5 - Relatórios"); //ADMIN / GERENTE
            System.out.println("0 - Sair");
            System.out.println("===============================");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();

            switch (opcao) {

                case 1:
                    menuClientes(scanner, clienteService);
                    break;

                case 2:
                    List<String> acessoPermitido = Arrays.asList("ADMINISTRADOR", "GERENTE");
                    if (!acessoPermitido.contains(nivelAcessoUsuario)) {
                        System.out.println("Acesso não permitido!");
                        break;
                    }
                    menuFuncionarios(scanner, funcionarioService, folhaPagamentoService);
                    break;

                case 3:
                    menuMedicamentos(scanner, medicamentoService);
                    break;

                case 4:
                    menuVendas(scanner, vendasService, medicamentoService);
                    break;

                case 5:
                    acessoPermitido = Arrays.asList("ADMINISTRADOR", "GERENTE");
                    if (!acessoPermitido.contains(nivelAcessoUsuario)) {
                        System.out.println("Acesso não permitido!");
                        break;
                    }
                    System.out.println("Relatórios em desenvolvimento...");
                    break;

                case 0:
                    System.out.println("Encerrando sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        scanner.close();
    }

    private static void menuVendas(Scanner scanner, VendasService vendasService, MedicamentoService medicamentoService) {
    }

    private static void menuClientes(Scanner scanner,ClienteService clienteService) {

        int opcao;

        do {
            Cliente c = new Cliente();

            System.out.println("\n======== MENU CLIENTES ========");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("3 - Atualizar");
            System.out.println("4 - Deletar");
            System.out.println("0 - Sair");
            System.out.println("===============================");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:

                    System.out.print("Nome: ");
                    c.setNome(scanner.next());

                    System.out.print("CPF: ");
                    c.setCpf(scanner.next());

                    System.out.print("Telefone: ");
                    c.setTelefone(scanner.next());

                    System.out.print("Endereco: ");
                    c.setEndereco(scanner.next());

                    clienteService.cadastrarCliente(c);

                    break;

                case 2:

                    System.out.println("CLIENTES\n");
                    clienteService.listarClientes();

                    break;

                case 3:

                    System.out.print("Informe o CPF do cliente: ");
                    String cpf = scanner.nextLine();

                    System.out.println("Novo telefone: ");
                    String telefone = scanner.nextLine();
                    System.out.println("Novo endereco: ");
                    String endereco = scanner.nextLine();

                    clienteService.atualizarCliente(cpf, telefone, endereco);

                    break;

                case 4:

                    System.out.println("Informe o CPF para excluir: ");
                    cpf = scanner.nextLine();

                    clienteService.deletarCliente(cpf);

                    break;

                case 0:

                    System.out.println("Saindo do sistema...");
                    break;

                default:

                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        scanner.close();
    }

    private static void menuFuncionarios(Scanner scanner, FuncionarioService funcionarioService, FolhaPagamentoService folhaPagamentoService) {

        int opcao;

        do {
            Funcionario f = new Funcionario();

            System.out.println("\n====== MENU FUNCIONÁRIOS ======");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("3 - Atualizar");
            System.out.println("4 - Desligar funcionario");
            System.out.println("5 - Folha de pagamento");
            System.out.println("0 - Voltar");
            System.out.println("===============================");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();

            switch (opcao) {

                case 1:
                    System.out.print("Nome: ");
                    f.setNome(scanner.next());

                    System.out.print("CPF: ");
                    f.setCpf(scanner.next());

                    System.out.print("Telefone: ");
                    f.setTelefone(scanner.next());

                    System.out.print("Endereco: ");
                    f.setEndereco(scanner.next());

                    System.out.print("Cargo: ");
                    f.setCargo(scanner.next());

                    System.out.print("Salário: ");
                    f.setSalario(scanner.nextDouble());

                    funcionarioService.cadastrarFuncionario(f);

                    break;

                case 2:
                    funcionarioService.listarFuncionarios();

                    break;

                case 3:

                    System.out.print("Informe o CPF do funcionário: ");
                    String cpf = scanner.next();
                    System.out.print("Novo telefone: ");
                    String telefone = scanner.next();
                    System.out.print("Novo endereco: ");
                    String endereco = scanner.next();
                    System.out.print("Novo cargo: ");
                    String cargo = scanner.next();
                    System.out.print("Novo salário: ");
                    double salario = scanner.nextDouble();

                    funcionarioService.atualizarFuncionario(cpf, telefone, endereco,  cargo, salario);

                    break;

                case 4:

                    System.out.print("Informe o CPF para o desligamento no sistema: ");
                    cpf = scanner.next();

                    break;

                case 5:
                    System.out.print("Informe o CPF para gerar folha de pagamento: ");
                    cpf = scanner.next();
                    folhaPagamentoService.gerarFolha(funcionarioService.buscaPorCpf(cpf));
                    break;

            }

        } while (opcao != 0);
    }



    private static void menuMedicamentos(Scanner scanner,
                                     MedicamentoService medicamentoService) {

        int opcao;

        do {
            Medicamento m = new Medicamento();

            System.out.println("\n====== MENU MEDICAMENTOS ======");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("3 - Atualizar");
            System.out.println("4 - Deletar");
            System.out.println("0 - Voltar");
            System.out.println("===============================");
            System.out.println("Escolha uma opção: ");

            opcao = scanner.nextInt();

            switch (opcao) {

                case 1:
                    medicamentoService.cadastrarMedicamento(m);
                    System.out.print("Codigo: ");
                    m.setCodigo(scanner.next());

                    System.out.print("Nome: ");
                    m.setNome(scanner.next());

                    System.out.print("Quantidade em estoque: ");
                    m.setQuantidadeEstoque(scanner.nextInt());

                    System.out.print("Endereco: ");
                    m.setDataValidade(scanner.next());

                    medicamentoService.cadastrarMedicamento(m);
                    break;

                case 2:

                    System.out.println("MEDICAMENTOS\n");
                    medicamentoService.listarMedicamento();

                    break;

                case 3:
                    String codMedicamento = scanner.nextLine();
                    int novoPreco = scanner.nextInt();
                    medicamentoService.atualizarMedicamento(codMedicamento, novoPreco);
                    break;

                case 4:
                    codMedicamento = scanner.nextLine();
                    medicamentoService.deletarMedicamento(codMedicamento);
                    break;

            }

        } while (opcao != 0);
    }

    private static void menuVendas(Scanner scanner, VendasService vendaService, MedicamentoService medicamentoService, ClienteService clienteService) {

        int opcao;

        do {
            Venda venda = new Venda();

            System.out.println("\n========= MENU VENDAS =========");
            System.out.println("1 - Realizar Venda");
            System.out.println("2 - Listar Vendas");
            System.out.println("0 - Voltar");
            System.out.println("===============================");
            System.out.println("Escolha uma opção: ");

            opcao = scanner.nextInt();

            switch (opcao) {

                case 1:
                    System.out.print("CPF do Cliente: ");
                    String cpfCliente = scanner.next();

                    System.out.print("Código do medicamento: ");
                    String codigo = scanner.next();

                    System.out.print("Quantidade: ");
                    int quantidade = scanner.nextInt();

                    boolean vendaRealizada = medicamentoService.realizarVenda(codigo, quantidade);

                    if (vendaRealizada) {
                        Medicamento medicamento = medicamentoService.buscarPorCodigo(codigo);
                        System.out.println("VENDA CONCLUÍDA!\n");
                        venda.setValorTotal(medicamento.getPreco() * quantidade);
                        venda.setItens(Arrays.asList(medicamento));
                        venda.setCliente(clienteService.buscaPorCpf(cpfCliente));
                        venda.setCodigo(UUID.randomUUID().toString());
                        vendaService.realizarVenda(venda);
                    }

                    break;

                case 2:
                    vendaService.listarVendas();
                    break;
            }

        } while (opcao != 0);
    }

    private static void menuVendas(Scanner sc, MedicamentoService medicamentoService) {

        System.out.println("\n===== REALIZAR VENDA =====");
        System.out.print("Código do medicamento: ");
        String codigo = sc.nextLine();
        System.out.print("Quantidade: ");
        int quantidade = sc.nextInt();
        sc.nextLine();
        medicamentoService.realizarVenda(codigo, quantidade);
    }

    public static boolean temPermissao(
            Usuario usuario,
            String nivelNecessario) {

        return usuario.getNivelAcesso().equals(nivelNecessario);
    }

    private static void menuRelatorios(
            Scanner sc,
            RelatorioService relatorioService,
            ArrayList<Medicamento> medicamentos,
            ArrayList<Venda> vendas) {

        int opcao;

        do {

            System.out.println("\n========= RELATÓRIOS ==========");
            System.out.println("1 - Estoque");
            System.out.println("2 - Vendas");
            System.out.println("3 - Produtos Vencidos");
            System.out.println("4 - Lucro Mensal");
            System.out.println("0 - Voltar");
            System.out.println("===============================");

            opcao = sc.nextInt();

            switch (opcao) {

                case 1:
                    relatorioService.relatorioEstoque(medicamentos);
                    break;

                case 2:
                    relatorioService.relatorioVendas(vendas);
                    break;

                case 3:
                    relatorioService.relatorioProdutosVencidos(medicamentos);
                    break;

                case 4:
                    relatorioService.relatorioLucroMensal(vendas);
                    break;
            }

        } while (opcao != 0);
    }

    private static void menuEstoque(
            Scanner sc,
            MedicamentoService medicamentoService) {

        int opcao;

        do {

            System.out.println("\n===== CONTROLE DE ESTOQUE =====");
            System.out.println("1 - Consultar Estoque");
            System.out.println("2 - Verificar Estoque Baixo");
            System.out.println("0 - Voltar");
            System.out.println("===============================");

            opcao = sc.nextInt();

            switch (opcao) {

                case 1:

                    System.out.print("Código: ");
                    String codigo = sc.next();

                    medicamentoService.consultarEstoque(codigo);

                    break;

                case 2:

                    medicamentoService.verificarEstoqueBaixo();

                    break;
            }

        } while (opcao != 0);
    }

    private static void menuFolhaPagamento(Scanner sc, FuncionarioService funcionarioService, FolhaPagamentoService folhaService) {

        System.out.print("Informe o CPF do funcionário: ");

        String cpf = sc.next();

        Funcionario funcionario = funcionarioService.buscaPorCpf(cpf);

        if (funcionario == null) {

            System.out.println("Funcionário não encontrado.");

            return;
        }

        folhaService.gerarFolha(funcionario);
    }

}