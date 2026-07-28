# Diagramas de Classe do Sistema SisPesca (Mermaid)

Este documento contém os diagramas de classe UML detalhados para cada pacote do projeto **SisPesca**, além do diagrama geral de arquitetura do sistema.

---

## 🌐 1. Diagrama de Visão Geral da Arquitetura Completa

O diagrama a seguir ilustra a relação e dependência entre todas as camadas do sistema: **UI**, **Service**, **Repository**, **Model** e **Util**.

```mermaid
classDiagram
    direction TB

    %% Main & UI
    class Main {
        +main(String[] args)$ void
    }
    class MenuConsole {
        -cooperadoService: CooperadoService
        -criadouroService: CriadouroService
        -manejoService: ManejoService
        -relatorioService: RelatorioService
        -scanner: Scanner
        +iniciar() void
    }

    %% Service Layer
    class CooperadoService {
        -repository: SisPescaRepository
        +cadastrarCooperado(String nome, String cpf, String propriedade) boolean
        +buscarPorCpf(String cpf) Cooperado
        +listarTodos() List~Cooperado~
    }
    class CriadouroService {
        -repository: SisPescaRepository
        +buscarPorCodigo(String codigo) Criadouro
        +cadastrarCriadouro(String codigo, int tipo, double capacidade, String especie, Cooperado dono) boolean
        +listarTodos() List~Criadouro~
    }
    class ManejoService {
        -repository: SisPescaRepository
        +povoarCriadouro(String codigoCriadouro, String idLote, int qtdAlevinos, double pesoInicial) boolean
        +registrarBiometria(String codigoCriadouro, double pesoMedio, double comprimentoMedio) boolean
        +registrarAlimentacao(String codigoCriadouro, String tipoRacao, double quantidadeKg, double custoPorKg) boolean
    }
    class RelatorioService {
        -repository: SisPescaRepository
        +gerarRelatorioTodosCriadouros() boolean
        +gerarRelatorioCooperado(String cpf) boolean
    }

    %% Repository Layer
    class SisPescaRepository {
        -cooperados: List~Cooperado~
        -criadouros: List~Criadouro~
        +salvarCooperado(Cooperado cooperado) void
        +buscarCooperadoPorCpf(String cpf) Cooperado
        +salvarCriadouro(Criadouro criadouro) void
        +buscarCriadouroPorCodigo(String codigo) Criadouro
        +getCriadouros() List~Criadouro~
        +getCooperados() List~Cooperado~
    }

    %% Model Layer
    class Criadouro {
        <<interface>>
        +getCodigo() String
        +getCapacidade() double
        +getEspecieSuportada() String
        +alocarLote(LotePeixe lote) void
        +estaOcupado() boolean
        +getLoteAtual() LotePeixe
        +desocupar() void
        +getCooperado() Cooperado
        +setCooperado(Cooperado cooperado) void
    }
    class TanqueRede {
        -codigo: String
        -capacidade: double
        -especieSuportada: String
        -loteAtual: LotePeixe
        -cooperado: Cooperado
    }
    class Viveiro {
    }
    class Cooperado {
        -nome: String
        -cpf: String
        -propriedade: String
    }
    class LotePeixe {
        -idLote: String
        -dataPovoamento: LocalDate
        -quantidadeAlevinos: int
        -especie: String
        -pesoInicialAlevino: double
        -historicoBiometria: List~Biometria~
        -historicoAlimentacao: List~Racao~
    }
    class Biometria {
        -data: LocalDate
        -pesoMedio: double
        -comprimentoMedio: double
    }
    class Racao {
        -tipo: String
        -qunatidadeKg: double
        -custoPorKg: double
    }

    %% Util
    class RelatorioProdutividade {
        +gerarRelatorioCriadouro(Criadouro criadouro)$ void
        +gerarRelatorioCooperado(Cooperado cooperado, List~Criadouro~ todosCriadouros)$ void
    }

    %% Dependencies & Relationships
    Main ..> SisPescaRepository : instancia
    Main ..> CooperadoService : instancia
    Main ..> CriadouroService : instancia
    Main ..> ManejoService : instancia
    Main ..> RelatorioService : instancia
    Main ..> MenuConsole : instancia e inicia

    MenuConsole --> CooperadoService
    MenuConsole --> CriadouroService
    MenuConsole --> ManejoService
    MenuConsole --> RelatorioService

    CooperadoService --> SisPescaRepository
    CriadouroService --> SisPescaRepository
    ManejoService --> SisPescaRepository
    RelatorioService --> SisPescaRepository

    SisPescaRepository "1" o-- "0..*" Cooperado
    SisPescaRepository "1" o-- "0..*" Criadouro

    Criadouro <|.. TanqueRede : implementa
    TanqueRede <|-- Viveiro : herda
    TanqueRede --> Cooperado : proprietario
    TanqueRede --> LotePeixe : lote ativo
    LotePeixe "1" *-- "0..*" Biometria
    LotePeixe "1" *-- "0..*" Racao

    RelatorioProdutividade ..> Criadouro
    RelatorioProdutividade ..> Cooperado
```

---

## 📦 2. Diagrama do Pacote `model`

Contém as entidades de domínio, interfaces de estrutura de cultivo, lotes de peixes, biometria, ração e cooperados.

```mermaid
classDiagram
    class Criadouro {
        <<interface>>
        +getCodigo() String
        +getCapacidade() double
        +getEspecieSuportada() String
        +alocarLote(LotePeixe lote) void
        +estaOcupado() boolean
        +getLoteAtual() LotePeixe
        +desocupar() void
        +getCooperado() Cooperado
        +setCooperado(Cooperado cooperado) void
    }

    class TanqueRede {
        -codigo: String
        -capacidade: double
        -especieSuportada: String
        -loteAtual: LotePeixe
        -cooperado: Cooperado
        +getCodigo() String
        +setCodigo(String codigo) void
        +getCapacidade() double
        +setCapacidade(double capacidade) void
        +getEspecieSuportada() String
        +setEspecieSuportada(String especieSuportada) void
        +alocarLote(LotePeixe lote) void
        +estaOcupado() boolean
        +getLoteAtual() LotePeixe
        +desocupar() void
        +getCooperado() Cooperado
        +setCooperado(Cooperado cooperado) void
    }

    class Viveiro {
        +Viveiro(String codigo, double capacidade, String especieSuportada, Cooperado cooperado)
    }

    class Cooperado {
        -nome: String
        -cpf: String
        -propriedade: String
        +getNome() String
        +setNome(String nome) void
        +getCpf() String
        +setCpf(String cpf) void
        +getPropriedade() String
        +setPropriedade(String propriedade) void
    }

    class LotePeixe {
        -idLote: String
        -dataPovoamento: LocalDate
        -quantidadeAlevinos: int
        -especie: String
        -pesoInicialAlevino: double
        -historicoBiometria: List~Biometria~
        -historicoAlimentacao: List~Racao~
        +adicionarBiometria(Biometria b) void
        +adicionarAlimentacao(Racao r) void
        +calcularTaxaConversaoAlimentar() double
        +getIdLote() String
        +getDataPovoamento() LocalDate
        +getQuantidadeAlevinos() int
        +getEspecie() String
        +getPesoInicialAlevino() double
        +getHistoricoBiometria() List~Biometria~
        +getHistoricoAlimentacao() List~Racao~
    }

    class Biometria {
        -data: LocalDate
        -pesoMedio: double
        -comprimentoMedio: double
        +getData() LocalDate
        +setData(LocalDate data) void
        +getPesoMedio() double
        +setPesoMedio(double pesoMedio) void
        +getComprimentoMedio() double
        +setComprimentoMedio(double comprimentoMedio) void
    }

    class Racao {
        -tipo: String
        -qunatidadeKg: double
        -custoPorKg: double
        +getTipo() String
        +setTipo(String tipo) void
        +getQunatidadeKg() double
        +setQunatidadeKg(double qunatidadeKg) void
        +getCustoPorKg() double
        +setCustoPorKg(double custoPorKg) void
    }

    %% Relações do Modelo
    Criadouro <|.. TanqueRede : implementa
    TanqueRede <|-- Viveiro : herda
    TanqueRede --> Cooperado : proprietário
    TanqueRede --> LotePeixe : lote ativo
    LotePeixe "1" *-- "0..*" Biometria : histórico biometria
    LotePeixe "1" *-- "0..*" Racao : histórico alimentacao
```

---

## 🗄️ 3. Diagrama do Pacote `repository`

Gerencia o armazenamento e consulta em memória das entidades do sistema.

```mermaid
classDiagram
    class SisPescaRepository {
        -cooperados: List~Cooperado~
        -criadouros: List~Criadouro~
        +salvarCooperado(Cooperado cooperado) void
        +buscarCooperadoPorCpf(String cpf) Cooperado
        +salvarCriadouro(Criadouro criadouro) void
        +buscarCriadouroPorCodigo(String codigo) Criadouro
        +getCriadouros() List~Criadouro~
        +getCooperados() List~Cooperado~
    }
```

---

## ⚙️ 4. Diagrama do Pacote `service`

Encapsula as regras de negócio, validações e orquestração entre a interface de usuário e o repositório.

```mermaid
classDiagram
    class CooperadoService {
        -repository: SisPescaRepository
        +cadastrarCooperado(String nome, String cpf, String propriedade) boolean
        +buscarPorCpf(String cpf) Cooperado
        +listarTodos() List~Cooperado~
    }

    class CriadouroService {
        -repository: SisPescaRepository
        +buscarPorCodigo(String codigo) Criadouro
        +cadastrarCriadouro(String codigo, int tipo, double capacidade, String especie, Cooperado dono) boolean
        +listarTodos() List~Criadouro~
    }

    class ManejoService {
        -repository: SisPescaRepository
        +povoarCriadouro(String codigoCriadouro, String idLote, int qtdAlevinos, double pesoInicial) boolean
        +registrarBiometria(String codigoCriadouro, double pesoMedio, double comprimentoMedio) boolean
        +registrarAlimentacao(String codigoCriadouro, String tipoRacao, double quantidadeKg, double custoPorKg) boolean
    }

    class RelatorioService {
        -repository: SisPescaRepository
        +gerarRelatorioTodosCriadouros() boolean
        +gerarRelatorioCooperado(String cpf) boolean
    }

    CooperadoService --> SisPescaRepository : utiliza
    CriadouroService --> SisPescaRepository : utiliza
    ManejoService --> SisPescaRepository : utiliza
    RelatorioService --> SisPescaRepository : utiliza
```

---

## 🖥️ 5. Diagrama do Pacote `ui`

Interface via terminal (CLI) que recebe os comandos do usuário e invoca os serviços correspondentes.

```mermaid
classDiagram
    class MenuConsole {
        -cooperadoService: CooperadoService
        -criadouroService: CriadouroService
        -manejoService: ManejoService
        -relatorioService: RelatorioService
        -scanner: Scanner
        +iniciar() void
        -exibirMenuPrincipal() void
        -processarMenuPrincipal(int opcao) void
        -menuCooperado() void
        -listarCooperados() void
        -cadastrarCooperado() void
        -menuCriadouro() void
        -listarCriadouros() void
        -cadastrarCriadouro() void
        -menuManejo() void
        -registrarLote() void
        -registrarBiometria() void
        -registrarAlimentacao() void
        -gerarRelatorio() void
    }

    MenuConsole --> CooperadoService
    MenuConsole --> CriadouroService
    MenuConsole --> ManejoService
    MenuConsole --> RelatorioService
```

---

## 🛠️ 6. Diagrama do Pacote `util`

Classe utilitária estática para formatação e exibição textual dos relatórios no terminal.

```mermaid
classDiagram
    class RelatorioProdutividade {
        +gerarRelatorioCriadouro(Criadouro criadouro)$ void
        +gerarRelatorioCooperado(Cooperado cooperado, List~Criadouro~ todosCriadouros)$ void
    }
```
