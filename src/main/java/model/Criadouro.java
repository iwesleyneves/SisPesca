package model;

// Interface que define o contrato genérico para qualquer estrutura de cultivo de peixes (Tanque-Rede, Viveiro Escavado, etc.).
public interface Criadouro {

    // Obtém o código identificador único do criadouro.
    String getCodigo();

    // Obtém a capacidade máxima suportada (em volume m³ ou área m²).
    double getCapacidade();

    // Obtém a espécie de peixe suportada pela estrutura.
    String getEspecieSuportada();

    // Aloca um novo lote de peixes no criadouro.
    void alocarLote(LotePeixe lote);

    // Verifica se o criadouro possui um lote ativo em cultivo.
    boolean estaOcupado();

    // Obtém o lote de peixes ativo atualmente no criadouro.
    LotePeixe getLoteAtual();

    // Libera/desocupa o criadouro após o encerramento do lote.
    void desocupar();

    // Obtém o cooperado proprietário do criadouro.
    Cooperado getCooperado();

    // Define o cooperado proprietário do criadouro.
    void setCooperado(Cooperado cooperado);
}
