package model;

// Especialização de TanqueRede representando um Viveiro Escavado (cultivo em lâmina d'água/terra).
public class Viveiro extends TanqueRede {

    // Construtor do Viveiro Escavado.
    public Viveiro(String codigo, double capacidade, String especieSuportada, Cooperado cooperado) {
        super(codigo, capacidade, especieSuportada, cooperado);
    }
}
