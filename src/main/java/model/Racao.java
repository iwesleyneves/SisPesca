package model;

// Representa o registro de arraçoamento/alimentação fornecido a um lote de peixes.
// Guarda o tipo/marca da ração, quantidade em kg e o custo por kg.
public class Racao {

    // Tipo ou marca da ração utilizada
    private String tipo;
    // Quantidade fornecida em quilos (kg)
    private double qunatidadeKg;
    // Custo por quilo em reais (R$/kg)
    private double custoPorKg;

    // Construtor padrão
    public Racao() {

    }

    // Construtor completo
    public Racao(String tipo, double qunatidadeKg, double custoPorKg) {
        this.tipo = tipo;
        this.qunatidadeKg = qunatidadeKg;
        this.custoPorKg = custoPorKg;
    }

    // Obtém o tipo/marca da ração
    public String getTipo() {
        return tipo;
    }

    // Define o tipo/marca da ração
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    // Obtém a quantidade em kg
    public double getQunatidadeKg() {
        return qunatidadeKg;
    }

    // Define a quantidade em kg
    public void setQunatidadeKg(double qunatidadeKg) {
        this.qunatidadeKg = qunatidadeKg;
    }

    // Obtém o custo por kg
    public double getCustoPorKg() {
        return custoPorKg;
    }

    // Define o custo por kg
    public void setCustoPorKg(double custoPorKg) {
        this.custoPorKg = custoPorKg;
    }
}
