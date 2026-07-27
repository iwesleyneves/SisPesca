package model;

// Implementação da interface Criadouro representando um Tanque-Rede (cultivo intensivo flutuante).
public class TanqueRede implements Criadouro {

    // Código identificador único do tanque-rede
    private String codigo;
    // Capacidade volumétrica (m³)
    private double capacidade;
    // Espécie de peixe suportada
    private String especieSuportada;
    // Lote ativo alocado atualmente
    private LotePeixe loteAtual;
    // Cooperado proprietário
    private Cooperado cooperado;

    // Construtor padrão
    public TanqueRede() {

    }

    // Construtor com inicialização dos atributos principais
    public TanqueRede(String codigo, double capacidade, String especieSuportada, Cooperado cooperado) {
        this.codigo = codigo;
        this.capacidade = capacidade;
        this.especieSuportada = especieSuportada;
        this.cooperado = cooperado;
        this.loteAtual = null;
    }

    // Obtém o código identificador
    @Override
    public String getCodigo() {
        return codigo;
    }

    // Define o código identificador
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    // Obtém a capacidade volumétrica
    @Override
    public double getCapacidade() {
        return capacidade;
    }

    // Define a capacidade volumétrica
    public void setCapacidade(double capacidade) {
        this.capacidade = capacidade;
    }

    // Obtém a espécie suportada
    @Override
    public String getEspecieSuportada() {
        return especieSuportada;
    }

    // Define a espécie suportada
    public void setEspecieSuportada(String especieSuportada) {
        this.especieSuportada = especieSuportada;
    }

    // Aloca um lote de peixes no tanque-rede
    @Override
    public void alocarLote(LotePeixe lote) {
        this.loteAtual = lote;
    }

    // Verifica se o tanque-rede está ocupado por um lote
    @Override
    public boolean estaOcupado() {
        return this.loteAtual != null;
    }

    // Obtém o lote ativo atual
    @Override
    public LotePeixe getLoteAtual() {
        return loteAtual;
    }

    // Remove o lote atual do tanque-rede
    @Override
    public void desocupar() {
        this.loteAtual = null;
    }

    // Obtém o cooperado proprietário
    @Override
    public Cooperado getCooperado() {
        return cooperado;
    }

    // Define o cooperado proprietário
    @Override
    public void setCooperado(Cooperado cooperado) {
        this.cooperado = cooperado;
    }
}
