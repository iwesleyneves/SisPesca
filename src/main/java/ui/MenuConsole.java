package ui;

import model.*;
import repository.SisPescaRepository;
import service.CooperadoService;
import service.CriadouroService;
import service.ManejoService;
import service.RelatorioService;

import java.util.List;
import java.util.Scanner;

// Interface gráfica via terminal para o sistema SisPesca.
// Responsável pela interação com o usuário, leitura de entradas e delegação para a camada de serviços.
public class MenuConsole {

    // Serviços injetados
    private final CooperadoService cooperadoService;
    private final CriadouroService criadouroService;
    private final ManejoService manejoService;
    private final RelatorioService relatorioService;
    
    // Leitor de entradas do teclado
    private final Scanner scanner;

    // Construtor legado com injeção direta do repositório (auto-instancia os serviços).
    public MenuConsole(SisPescaRepository repository) {
        this(
            new CooperadoService(repository),
            new CriadouroService(repository),
            new ManejoService(repository),
            new RelatorioService(repository)
        );
    }

    // Construtor principal com injeção dos serviços de negócio.
    public MenuConsole(CooperadoService cooperadoService,
                       CriadouroService criadouroService,
                       ManejoService manejoService,
                       RelatorioService relatorioService) {
        this.cooperadoService = cooperadoService;
        this.criadouroService = criadouroService;
        this.manejoService = manejoService;
        this.relatorioService = relatorioService;
        this.scanner = new Scanner(System.in);
    }

    // Inicia o loop interativo do menu principal no terminal.
    public void iniciar() {
        int opcao = -1;
        // Mantém o programa rodando até o usuário digitar 0 para sair
        while (opcao != 0) {
            exibirMenuPrincipal();
            try {
                opcao = Integer.parseInt(scanner.nextLine());
                processarMenuPrincipal(opcao);
            } catch (NumberFormatException e) {
                System.out.println("Por favor, digite um número válido.");
            }
        }
    }

    // Imprime no terminal o cabeçalho e as opções do menu principal.
    private void exibirMenuPrincipal() {
        System.out.println("\n=========================================");
        System.out.println("      SisPesca - Gestão de Piscicultura  ");
        System.out.println("=========================================");
        System.out.println("1. Cooperado");
        System.out.println("2. Criadouro (Tanque-Rede / Viveiro)");
        System.out.println("3. Lotes e Manejo (Povoamento, Biometria, Ração)");
        System.out.println("4. Relatórios de Produtividade");
        System.out.println("0. Sair do Sistema");
        System.out.print("Escolha uma opção: ");
    }

    // Direciona a opção escolhida pelo usuário para o respectivo submenu.
    private void processarMenuPrincipal(int opcao) {
        switch (opcao) {
            case 1 -> menuCooperado();
            case 2 -> menuCriadouro();
            case 3 -> menuManejo();
            case 4 -> gerarRelatorio();
            case 0 -> System.out.println("Encerrando o SisPesca... Até logo!");
            default -> System.out.println("Opção inválida! Tente novamente.");
        }
    }

    // =========================================================================
    // SUBMENU 1: COOPERADO
    // =========================================================================

    // Exibe e processa o submenu de gerenciamento de cooperados.
    private void menuCooperado() {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n--- Menu: Cooperado ---");
            System.out.println("1. Ver lista de cooperados cadastrados");
            System.out.println("2. Cadastrar novo Cooperado");
            System.out.println("0. Voltar ao Menu Principal");
            System.out.print("Escolha uma opção: ");
            try {
                opcao = Integer.parseInt(scanner.nextLine());
                switch (opcao) {
                    case 1 -> listarCooperados();
                    case 2 -> cadastrarCooperado();
                    case 0 -> {} // Retorna ao menu anterior
                    default -> System.out.println("Opção inválida!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
            }
        }
    }

    // Imprime a lista de cooperados retornada pelo serviço de cooperados.
    private void listarCooperados() {
        System.out.println("\n--- Lista de Cooperados Cadastrados ---");
        List<Cooperado> lista = cooperadoService.listarTodos();
        // Exibe mensagem caso a lista esteja vazia
        if (lista.isEmpty()) {
            System.out.println("Nenhum cooperado cadastrado até o momento.");
            return;
        }
        // Exibe os dados de cada cooperado
        for (Cooperado c : lista) {
            System.out.printf("Nome: %s | CPF: %s | Propriedade: %s\n", c.getNome(), c.getCpf(), c.getPropriedade());
        }
    }

    // Lê os dados e solicita ao serviço o cadastro de um novo cooperado.
    private void cadastrarCooperado() {
        System.out.println("\n--- Cadastro de Cooperado ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("CPF: ");
        String cpf = scanner.nextLine();

        // Valida se o CPF já está cadastrado antes de prosseguir
        if (cooperadoService.buscarPorCpf(cpf) != null) {
            System.out.println("Erro: Já existe um cooperado com este CPF.");
            return;
        }

        System.out.print("Nome da Propriedade: ");
        String propriedade = scanner.nextLine();

        // Delega o salvamento para o serviço
        cooperadoService.cadastrarCooperado(nome, cpf, propriedade);
        System.out.println("Cooperado cadastrado com sucesso!");
    }

    // =========================================================================
    // SUBMENU 2: CRIADOURO
    // =========================================================================

    // Exibe e processa o submenu de gerenciamento de criadouros.
    private void menuCriadouro() {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n--- Menu: Criadouro ---");
            System.out.println("1. Ver lista de criadouros");
            System.out.println("2. Cadastrar novo Criadouro");
            System.out.println("0. Voltar ao Menu Principal");
            System.out.print("Escolha uma opção: ");
            try {
                opcao = Integer.parseInt(scanner.nextLine());
                switch (opcao) {
                    case 1 -> listarCriadouros();
                    case 2 -> cadastrarCriadouro();
                    case 0 -> {} // Retorna ao menu anterior
                    default -> System.out.println("Opção inválida!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
            }
        }
    }

    // Imprime a lista de criadouros retornada pelo serviço de criadouros.
    private void listarCriadouros() {
        System.out.println("\n--- Lista de Criadouros ---");
        List<Criadouro> lista = criadouroService.listarTodos();
        // Exibe mensagem caso não haja criadouros
        if (lista.isEmpty()) {
            System.out.println("Nenhum criadouro cadastrado.");
            return;
        }
        // Exibe os dados formatados de cada criadouro
        for (Criadouro c : lista) {
            String tipo = (c instanceof Viveiro) ? "Viveiro" : "Tanque-Rede";
            String status = c.estaOcupado() ? "Ocupado (Lote: " + c.getLoteAtual().getIdLote() + ")" : "Livre";
            System.out.printf("Código: %s | Tipo: %s | Cap: %.1f | Espécie: %s | Status: %s\n",
                    c.getCodigo(), tipo, c.getCapacidade(), c.getEspecieSuportada(), status);
        }
    }

    // Lê os dados e solicita ao serviço o cadastro de um novo criadouro.
    private void cadastrarCriadouro() {
        System.out.println("\n--- Cadastro de Criadouro ---");
        System.out.print("Digite o CPF do Cooperado dono deste criadouro: ");
        String cpf = scanner.nextLine();
        Cooperado dono = cooperadoService.buscarPorCpf(cpf);

        // Valida se o cooperado existe no sistema
        if (dono == null) {
            System.out.println("Erro: Cooperado não cadastrado com esse CPF. Cadastre o cooperado primeiro!");
            return;
        }

        System.out.print("Código identificador do Criadouro (ex: TR-01): ");
        String codigo = scanner.nextLine();

        // Valida se o código do criadouro já está em uso
        if (criadouroService.buscarPorCodigo(codigo) != null) {
            System.out.println("Erro: Já existe um criadouro com esse código.");
            return;
        }

        System.out.print("Espécie Alvo (ex: Tambaqui): ");
        String especie = scanner.nextLine();
        System.out.print("Tipo (1 - Tanque-Rede | 2 - Viveiro Escavado): ");
        int tipo = Integer.parseInt(scanner.nextLine());
        System.out.print("Capacidade Máxima (m³ ou m²): ");
        double capacidade = Double.parseDouble(scanner.nextLine());

        // Solicitado a criação do criadouro ao serviço
        criadouroService.cadastrarCriadouro(codigo, tipo, capacidade, especie, dono);
        System.out.println("Criadouro " + codigo + " associado ao cooperado " + dono.getNome() + " com sucesso!");
    }

    // =========================================================================
    // SUBMENU 3: LOTES E MANEJO
    // =========================================================================

    // Exibe e processa o submenu de manejo de lotes, biometria e alimentação.
    private void menuManejo() {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n--- Menu: Lotes e Manejo ---");
            System.out.println("1. Registrar Lote (Povoamento)");
            System.out.println("2. Registrar Biometria Periódica");
            System.out.println("3. Registrar Consumo de Ração");
            System.out.println("0. Voltar ao Menu Principal");
            System.out.print("Escolha uma opção: ");
            try {
                opcao = Integer.parseInt(scanner.nextLine());
                switch (opcao) {
                    case 1 -> registrarLote();
                    case 2 -> registrarBiometria();
                    case 3 -> registrarAlimentacao();
                    case 0 -> {} // Retorna ao menu anterior
                    default -> System.out.println("Opção inválida!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
            }
        }
    }

    // Lê as informações e solicita ao serviço o povoamento de um novo lote.
    private void registrarLote() {
        System.out.println("\n--- Povoamento / Registro de Lote ---");
        System.out.print("Informe o código do Criadouro: ");
        String codigo = scanner.nextLine();
        Criadouro c = criadouroService.buscarPorCodigo(codigo);

        // Valida se o criadouro existe e se está livre
        if (c == null) {
            System.out.println("Criadouro não encontrado!");
            return;
        }
        if (c.estaOcupado()) {
            System.out.println("Este criadouro já possui um lote ativo!");
            return;
        }

        System.out.print("ID único para o Lote: ");
        String idLote = scanner.nextLine();
        System.out.print("Quantidade de Alevinos: ");
        int qtd = Integer.parseInt(scanner.nextLine());
        System.out.print("Peso Inicial do Alevino (em kg, ex: 0.05): ");
        double pesoInicial = Double.parseDouble(scanner.nextLine());

        // Delega o povoamento para o serviço
        manejoService.povoarCriadouro(codigo, idLote, qtd, pesoInicial);
        System.out.println("Lote " + idLote + " povoado com sucesso no criadouro " + codigo + "!");
    }

    // Lê dados biométricos e registra no lote ativo do criadouro.
    private void registrarBiometria() {
        System.out.println("\n--- Registro de Biometria ---");
        System.out.print("Código do Criadouro: ");
        String codigo = scanner.nextLine();
        Criadouro c = criadouroService.buscarPorCodigo(codigo);

        // Valida se o criadouro existe e se tem lote ativo
        if (c == null || !c.estaOcupado()) {
            System.out.println("Criadouro não encontrado ou não possui lote ativo para medição.");
            return;
        }

        System.out.print("Peso Médio Atual (em kg): ");
        double peso = Double.parseDouble(scanner.nextLine());
        System.out.print("Comprimento Médio Atual (em cm): ");
        double comp = Double.parseDouble(scanner.nextLine());

        // Delega o registro de biometria ao serviço
        manejoService.registrarBiometria(codigo, peso, comp);
        System.out.println("Biometria registrada com sucesso!");
    }

    // Lê informações de ração e registra no lote ativo do criadouro.
    private void registrarAlimentacao() {
        System.out.println("\n--- Registro de Consumo de Ração ---");
        System.out.print("Código do Criadouro: ");
        String codigo = scanner.nextLine();
        Criadouro c = criadouroService.buscarPorCodigo(codigo);

        // Valida se o criadouro existe e se possui lote ativo
        if (c == null || !c.estaOcupado()) {
            System.out.println("Criadouro não possui lote ativo para alimentar.");
            return;
        }

        System.out.print("Tipo/Marca da Ração: ");
        String tipo = scanner.nextLine();
        System.out.print("Quantidade Distribuída (em kg): ");
        double qtd = Double.parseDouble(scanner.nextLine());
        System.out.print("Custo por kg (R$): ");
        double custo = Double.parseDouble(scanner.nextLine());

        // Delega a alimentação ao serviço
        manejoService.registrarAlimentacao(codigo, tipo, qtd, custo);
        System.out.println("Alimentação do lote computada!");
    }

    // =========================================================================
    // RELATÓRIOS
    // =========================================================================

    // Exibe o menu de relatórios de produtividade e chama o serviço de relatórios.
    private void gerarRelatorio() {
        System.out.println("\n--- Menu de Relatórios ---");
        System.out.println("1. Relatório Produtividade por Criadouro (Tanque)");
        System.out.println("2. Relatório Produtividade por Cooperado");
        System.out.print("Escolha uma opção: ");
        try {
            int escolha = Integer.parseInt(scanner.nextLine());
            if (escolha == 1) {
                // Solicita relatório de todos os criadouros ao serviço
                if (!relatorioService.gerarRelatorioTodosCriadouros()) {
                    System.out.println("Nenhum criadouro cadastrado.");
                }
            } else if (escolha == 2) {
                System.out.print("Digite o CPF do Cooperado: ");
                String cpf = scanner.nextLine();
                // Solicita relatório do cooperado específico ao serviço
                if (!relatorioService.gerarRelatorioCooperado(cpf)) {
                    System.out.println("Cooperado não encontrado.");
                }
            } else {
                System.out.println("Opção inválida.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida.");
        }
    }
}