package model;

public class Racao {

    private String tipo;
    private double qunatidadeKg;
    private double custoPorKg;

    public Racao() {

    }

    public Racao(String tipo, double qunatidadeKg, double custoPorKg) {
        this.tipo = tipo;
        this.qunatidadeKg = qunatidadeKg;
        this.custoPorKg = custoPorKg;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getQunatidadeKg() {
        return qunatidadeKg;
    }

    public void setQunatidadeKg(double qunatidadeKg) {
        this.qunatidadeKg = qunatidadeKg;
    }

    public double getCustoPorKg() {
        return custoPorKg;
    }

    public void setCustoPorKg(double custoPorKg) {
        this.custoPorKg = custoPorKg;
    }
}
