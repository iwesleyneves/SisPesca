package model;

public class Cooperado {

    private String nome;
    private String cpf;
    private String propriedade;

    public Cooperado() {

    }

    public Cooperado(String nome, String cpf, String propriedade) {
        this.nome = nome;
        this.cpf = cpf;
        this.propriedade = propriedade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getPropriedade() {
        return propriedade;
    }

    public void setPropriedade(String propriedade) {
        this.propriedade = propriedade;
    }
}
