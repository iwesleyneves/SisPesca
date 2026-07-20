package ui;

import model.*;
import repository.SisPescaRepository;
import util.RelatorioProdutividade;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class MenuConsole {
    private SisPescaRepository repository;
    private Scanner scanner;

    public MenuConsole(SisPescaRepository repository) {
        this.repository = repository;
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        int opcao = -1;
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
                    case 0 -> {} // Apenas volta
                    default -> System.out.println("Opção inválida!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
            }
        }
    }

    private void listarCooperados() {
        System.out.println("\n--- Lista de Cooperados Cadastrados ---");
        List<Cooperado> lista = repository.getCooperados();
        if (lista.isEmpty()) {
            System.out.println("Nenhum cooperado cadastrado até o momento.");
            return;
        }
        for (Cooperado c : lista) {
            System.out.printf("Nome: %s | CPF: %s | Propriedade: %s\n", c.getNome(), c.getCpf(), c.getPropriedade());
        }
    }

    private void cadastrarCooperado() {
        System.out.println("\n--- Cadastro de Cooperado ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("CPF: ");
        String cpf = scanner.nextLine();

        if (repository.buscarCooperadoPorCpf(cpf) != null) {
            System.out.println("Erro: Já existe um cooperado com este CPF.");
            return;
        }

        System.out.print("Nome da Propriedade: ");
        String propriedade = scanner.nextLine();

        Cooperado novo = new Cooperado(nome, cpf, propriedade);
        repository.salvarCooperado(novo);
        System.out.println("Cooperado cadastrado com sucesso!");
    }

    // =========================================================================
    // SUBMENU 2: CRIADOURO
    // =========================================================================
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
                    case 0 -> {}
                    default -> System.out.println("Opção inválida!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
            }
        }
    }

    private void listarCriadouros() {
        System.out.println("\n--- Lista de Criadouros ---");
        List<Criadouro> lista = repository.getCriadouros();
        if (lista.isEmpty()) {
            System.out.println("Nenhum criadouro cadastrado.");
            return;
        }
        for (Criadouro c : lista) {
            String tipo = (c instanceof Viveiro) ? "Viveiro" : "Tanque-Rede";
            String status = c.estaOcupado() ? "Ocupado (Lote: " + c.getLoteAtual().getIdLote() + ")" : "Livre";
            System.out.printf("Código: %s | Tipo: %s | Cap: %.1f | Espécie: %s | Status: %s\n",
                    c.getCodigo(), tipo, c.getCapacidade(), c.getEspecieSuportada(), status);
        }
    }

    private void cadastrarCriadouro() {
        System.out.println("\n--- Cadastro de Criadouro ---");
        System.out.print("Digite o CPF do Cooperado dono deste criadouro: ");
        String cpf = scanner.nextLine();
        Cooperado dono = repository.buscarCooperadoPorCpf(cpf);

        if (dono == null) {
            System.out.println("Erro: Cooperado não cadastrado com esse CPF. Cadastre o cooperado primeiro!");
            return;
        }

        System.out.print("Código identificador do Criadouro (ex: TR-01): ");
        String codigo = scanner.nextLine();

        if (repository.buscarCriadouroPorCodigo(codigo) != null) {
            System.out.println("Erro: Já existe um criadouro com esse código.");
            return;
        }

        System.out.print("Espécie Alvo (ex: Tambaqui): ");
        String especie = scanner.nextLine();
        System.out.print("Tipo (1 - Tanque-Rede | 2 - Viveiro Escavado): ");
        int tipo = Integer.parseInt(scanner.nextLine());
        System.out.print("Capacidade Máxima (m³ ou m²): ");
        double capacidade = Double.parseDouble(scanner.nextLine());

        Criadouro criadouro = (tipo == 2)
                ? new Viveiro(codigo, capacidade, especie, dono)
                : new TanqueRede(codigo, capacidade, especie, dono);

        repository.salvarCriadouro(criadouro);
        System.out.println("Criadouro " + codigo + " associado ao cooperado " + dono.getNome() + " com sucesso!");
    }

    // =========================================================================
    // SUBMENU 3: LOTES E MANEJO
    // =========================================================================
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
                    case 0 -> {}
                    default -> System.out.println("Opção inválida!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
            }
        }
    }

    private void registrarLote() {
        System.out.println("\n--- Povoamento / Registro de Lote ---");
        System.out.print("Informe o código do Criadouro: ");
        String codigo = scanner.nextLine();
        Criadouro c = repository.buscarCriadouroPorCodigo(codigo);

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

        LotePeixe novoLote = new LotePeixe(idLote, LocalDate.now(), qtd, c.getEspecieSuportada(), pesoInicial);
        c.alocarLote(novoLote);
        System.out.println("Lote " + idLote + " povoado com sucesso no criadouro " + codigo + "!");
    }

    private void registrarBiometria() {
        System.out.println("\n--- Registro de Biometria ---");
        System.out.print("Código do Criadouro: ");
        String codigo = scanner.nextLine();
        Criadouro c = repository.buscarCriadouroPorCodigo(codigo);

        if (c == null || !c.estaOcupado()) {
            System.out.println("Criadouro não encontrado ou não possui lote ativo para medição.");
            return;
        }

        System.out.print("Peso Médio Atual (em kg): ");
        double peso = Double.parseDouble(scanner.nextLine());
        System.out.print("Comprimento Médio Atual (em cm): ");
        double comp = Double.parseDouble(scanner.nextLine());

        Biometria b = new Biometria(LocalDate.now(), peso, comp);
        c.getLoteAtual().adicionarBiometria(b);
        System.out.println("Biometria registrada com sucesso!");
    }

    private void registrarAlimentacao() {
        System.out.println("\n--- Registro de Consumo de Ração ---");
        System.out.print("Código do Criadouro: ");
        String codigo = scanner.nextLine();
        Criadouro c = repository.buscarCriadouroPorCodigo(codigo);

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

        Racao r = new Racao(tipo, qtd, custo);
        c.getLoteAtual().adicionarAlimentacao(r);
        System.out.println("Alimentação do lote computada!");
    }

    // =========================================================================
    // RELATÓRIOS
    // =========================================================================
    private void gerarRelatorio() {
        System.out.println("\n--- Menu de Relatórios ---");
        System.out.println("1. Relatório Produtividade por Criadouro (Tanque)");
        System.out.println("2. Relatório Produtividade por Cooperado");
        System.out.print("Escolha uma opção: ");
        try {
            int escolha = Integer.parseInt(scanner.nextLine());
            if (escolha == 1) {
                if (repository.getCriadouros().isEmpty()) {
                    System.out.println("Nenhum criadouro cadastrado.");
                    return;
                }
                for (Criadouro c : repository.getCriadouros()) {
                    RelatorioProdutividade.gerarRelatorioCriadouro(c);
                }
            } else if (escolha == 2) {
                System.out.print("Digite o CPF do Cooperado: ");
                String cpf = scanner.nextLine();
                Cooperado coop = repository.buscarCooperadoPorCpf(cpf);
                if (coop == null) {
                    System.out.println("Cooperado não encontrado.");
                    return;
                }
                // Emite o relatório filtrando os criadouros daquele cooperado específico
                RelatorioProdutividade.gerarRelatorioCooperado(coop, repository.getCriadouros());
            } else {
                System.out.println("Opção inválida.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida.");
        }
    }
}