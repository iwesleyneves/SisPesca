package model;

public interface Criadouro {
    String getCodigo();
    double getCapacidade();
    String getEspecieSuportada();
    void alocarLote(LotePeixe lote);
    boolean estaOcupado();
    LotePeixe getLoteAtual();
    void desocupar();

    Cooperado getCooperado();
    void setCooperado(Cooperado cooperado);
}
