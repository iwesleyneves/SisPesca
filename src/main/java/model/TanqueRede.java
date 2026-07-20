package model;

public class TanqueRede implements Criadouro{

    private String codigo;
    private double capacidade;
    private String especieSuportada;
    private LotePeixe loteAtual;

    private Cooperado cooperado;

    public TanqueRede() {

    }

    public TanqueRede(String codigo, double capacidade, String especieSuportada, Cooperado cooperado) {
        this.codigo = codigo;
        this.capacidade = capacidade;
        this.especieSuportada = especieSuportada;
        this.cooperado = cooperado;
        this.loteAtual = null;
    }

    @Override
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    @Override
    public double getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(double capacidade) {
        this.capacidade = capacidade;
    }

    @Override
    public String getEspecieSuportada() {
        return especieSuportada;
    }

    public void setEspecieSuportada(String especieSuportada) {
        this.especieSuportada = especieSuportada;
    }

    @Override
    public void alocarLote(LotePeixe lote) {
        this.loteAtual = lote;
    }

    @Override
    public boolean estaOcupado() {
        return this.loteAtual != null;
    }

    @Override
    public LotePeixe getLoteAtual() {
        return loteAtual;
    }

    @Override
    public void desocupar() {
        this.loteAtual = null;
    }

    @Override
    public Cooperado getCooperado() {
        return cooperado;
    }

    @Override
    public void setCooperado(Cooperado cooperado) {
        this.cooperado = cooperado;
    }
}
