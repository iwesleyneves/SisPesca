# SisPesca - Sistema de Gestão de Piscicultura

O **SisPesca** é um sistema em Java desenvolvido para auxiliar no gerenciamento e acompanhamento da produção em piscicultura, controle de cooperados, criadouros (tanques-rede e viveiros escavados), manejo de lotes de peixes, biometrias periódicas, alimentação e cálculo de métricas de produtividade como a **Taxa de Conversão Alimentar (FCA)**.

---

## 📌 Sobre o Projeto

O objetivo do sistema é simplificar a gestão operacional e a análise de desempenho biológico e produtivo em cooperativas ou propriedades aquícolas. Através de uma interface interativa no terminal (console), o usuário pode gerenciar desde o cadastro dos cooperados proprietários até o controle detalhado de lote por lote de peixes.

### Principais Recursos
- **Gestão de Cooperados:** Cadastro e listagem de produtores cooperados associados a suas propriedades.
- **Gestão de Criadouros:** Suporte para diferentes tipos de estruturas de cultivo (**Tanque-Rede** e **Viveiro Escavado**), vinculados aos cooperados.
- **Manejo de Lotes (Povoamento):** Registro do ciclo produtivo no criadouro com controle da quantidade de alevinos, data de povoamento e peso inicial.
- **Registro de Biometria:** Acompanhamento do desenvolvimento dos peixes (peso e comprimento médios).
- **Controle Alimentar:** Registro da quantidade e tipo de ração distribuída, incluindo custos por quilo.
- **Relatórios de Produtividade & Métricas:**
  - Cálculo automático da **Taxa de Conversão Alimentar (FCA)**:
    $$\text{FCA} = \frac{\text{Total de Ração Consumida (kg)}}{\text{Ganho de Peso Total (kg)}}$$
  - Relatório individual por Criadouro.
  - Relatório consolidado por Cooperado.

---

## 🏗️ Arquitetura do Sistema

O projeto foi construído em Java seguindo a arquitetura em camadas (Apresentação, Serviços, Persistência e Domínio) e princípios de Orientação a Objetos (abstração, herança, polimorfismo e desacoplamento via injeção de dependências):

```text
src/main/java/
├── Main.java                        # Ponto de entrada da aplicação (Injeção de Dependências)
├── model/                           # Classes de domínio / Entidades
│   ├── Criadouro.java               # Interface comum para estruturas de cultivo
│   ├── TanqueRede.java              # Implementação da interface Criadouro
│   ├── Viveiro.java                 # Especialização de TanqueRede / Criadouro
│   ├── Cooperado.java               # Informações do produtor cooperado
│   ├── LotePeixe.java               # Dados do lote, biometrias, ração e cálculo de FCA
│   ├── Biometria.java               # Medições periódicas de peso e comprimento
│   └── Racao.java                   # Registros de alimentação e custo
├── repository/                      # Camada de Persistência
│   └── SisPescaRepository.java      # Armazenamento em memória (In-Memory Repository)
├── service/                         # Camada de Regras de Negócio e Serviços
│   ├── CooperadoService.java        # Gestão e validações de Cooperados
│   ├── CriadouroService.java        # Gestão e criação de Tanques-Rede e Viveiros
│   ├── ManejoService.java           # Gestão de Lotes, Biometria e Alimentação
│   └── RelatorioService.java        # Orquestração de relatórios de produtividade
├── ui/                              # Camada de Apresentação
│   └── MenuConsole.java             # Interface CLI interativa (CLI / Terminal)
└── util/                            # Utilitários e Formatação de Relatórios
    └── RelatorioProdutividade.java   # Gerador visual dos relatórios por Criadouro e Cooperado
```

---

## 🛠️ Tecnologias Utilizadas

- **Linguagem:** Java 23
- **Build / Automação:** Apache Maven
- **Persistência:** Em memória (Listas dinâmicas com Java Collections)
- **Interface de Usuário:** Console / Terminal (Scanner & CLI)

---

## 🚀 Como Executar o Projeto

### Pré-requisitos
- **Java Development Kit (JDK):** Versão 17 ou superior (configurado com a versão 23 no `pom.xml`).
- **Apache Maven:** Instalado e configurado no `PATH` do sistema.

### Passo a Passo

1. **Clonar ou baixar o repositório:**
   ```bash
   git clone https://github.com/iwesleyneves/SisPesca.git
   cd SisPesca
   ```

2. **Compilar o projeto:**
   ```bash
   mvn clean compile
   ```

3. **Executar a aplicação:**
   - **Via Maven (Recomendado):**
     ```bash
     mvn exec:java -Dexec.mainClass="Main"
     ```
   - **Via linha de comando convencional (após compilar):**
     ```bash
     java -cp target/classes Main
     ```
   - **Via IDE (IntelliJ IDEA, VS Code, Eclipse, etc.):**
     Abra a pasta do projeto na sua IDE preferida e execute a classe `Main.java` (`src/main/java/Main.java`).

---

## 💻 Exemplo de Uso (Navegação pelo Menu Console)

Ao iniciar o programa, o menu principal será exibido:

```text
=========================================
      SisPesca - Gestão de Piscicultura  
=========================================
1. Cooperado
2. Criadouro (Tanque-Rede / Viveiro)
3. Lotes e Manejo (Povoamento, Biometria, Ração)
4. Relatórios de Produtividade
0. Sair do Sistema
Escolha uma opção:
```

### Fluxo de Trabalho Sugerido:
1. **Cadastrar Cooperado:** Acesse a opção `1` e cadastre um produtor com Nome, CPF e Propriedade.
2. **Cadastrar Criadouro:** Acesse a opção `2` para criar um Tanque-Rede ou Viveiro informando o CPF do cooperado dono.
3. **Povoar Criadouro:** Acesse a opção `3` -> `1` para registrar um novo Lote de Peixes em um criadouro livre.
4. **Registrar Manejo:** Utilize as opções `3` -> `2` (Biometria) e `3` -> `3` (Ração) conforme o ciclo de crescimento dos peixes.
5. **Consultar Produtividade:** Utilize a opção `4` para visualizar o status do criadouro ou a consolidação por cooperado com cálculo de FCA.

---

## 👥 Colaboradores

- **Wesley Neves Batista** - [wesleyneves675@gmail.com](mailto:wesleyneves675@gmail.com)
- **Ana Carolina Bomfim Bandeira** - [bbomfim.ana@gmail.com](mailto:bbomfim.ana@gmail.com)
- **Breno Giovanni Batalha Frota** - [brenobr0409@gmail.com](mailto:brenobr0409@gmail.com)
- **Marley Gabriel Alves Lemos** - [marlealves077@gmail.com](mailto:marlealves077@gmail.com)
