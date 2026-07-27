package model;

import java.time.LocalDate;

// Representa uma medição biométrica realizada em um lote de peixes.
// Armazena a data da medição, peso médio e comprimento médio.
public class Biometria {

    // Data da amostragem biométrica
    private LocalDate data;
    // Peso médio dos peixes amostrados (em kg)
    private double pesoMedio;
    // Comprimento médio dos peixes amostrados (em cm)
    private double comprimentoMedio;

    // Construtor padrão
    public Biometria() {

    }

    // Construtor completo
    public Biometria(LocalDate data, double pesoMedio, double comprimentoMedio) {
        this.data = data;
        this.pesoMedio = pesoMedio;
        this.comprimentoMedio = comprimentoMedio;
    }

    // Obtém a data da medição
    public LocalDate getData() {
        return data;
    }

    // Define a data da medição
    public void setData(LocalDate data) {
        this.data = data;
    }

    // Obtém o peso médio dos peixes em kg
    public double getPesoMedio() {
        return pesoMedio;
    }

    // Define o peso médio dos peixes em kg
    public void setPesoMedio(double pesoMedio) {
        this.pesoMedio = pesoMedio;
    }

    // Obtém o comprimento médio dos peixes em cm
    public double getComprimentoMedio() {
        return comprimentoMedio;
    }

    // Define o comprimento médio dos peixes em cm
    public void setComprimentoMedio(double comprimentoMedio) {
        this.comprimentoMedio = comprimentoMedio;
    }
}
