package model;

// Representa um produtor aquícola cooperado no sistema.
// Contém informações essenciais como nome, CPF e nome da propriedade.
public class Cooperado {

    // Nome completo do cooperado
    private String nome;
    // CPF do cooperado (usado como identificador único)
    private String cpf;
    // Nome da propriedade rural/fazenda aquícola
    private String propriedade;

    // Construtor padrão
    public Cooperado() {

    }

    // Construtor completo
    public Cooperado(String nome, String cpf, String propriedade) {
        this.nome = nome;
        this.cpf = cpf;
        this.propriedade = propriedade;
    }

    // Obtém o nome do cooperado
    public String getNome() {
        return nome;
    }

    // Define o nome do cooperado
    public void setNome(String nome) {
        this.nome = nome;
    }

    // Obtém o CPF do cooperado
    public String getCpf() {
        return cpf;
    }

    // Define o CPF do cooperado
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    // Obtém a propriedade do cooperado
    public String getPropriedade() {
        return propriedade;
    }

    // Define a propriedade do cooperado
    public void setPropriedade(String propriedade) {
        this.propriedade = propriedade;
    }
}
