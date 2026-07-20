package model;

import java.time.LocalDate;

public class Biometria {

    private LocalDate data;
    private double pesoMedio;
    private double comprimentoMedio;

    public Biometria() {

    }

    public Biometria(LocalDate data, double pesoMedio, double comprimentoMedio) {
        this.data = data;
        this.pesoMedio = pesoMedio;
        this.comprimentoMedio = comprimentoMedio;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public double getPesoMedio() {
        return pesoMedio;
    }

    public void setPesoMedio(double pesoMedio) {
        this.pesoMedio = pesoMedio;
    }

    public double getComprimentoMedio() {
        return comprimentoMedio;
    }

    public void setComprimentoMedio(double comprimentoMedio) {
        this.comprimentoMedio = comprimentoMedio;
    }
}

