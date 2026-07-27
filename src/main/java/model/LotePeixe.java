package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// Representa um lote de peixes alocado em um criadouro.
// Mantém dados do povoamento, histórico de medições biométricas, consumo de ração e cálculo de FCA.
public class LotePeixe {

    // Identificador único do lote
    private String idLote;
    // Data de povoamento no criadouro
    private LocalDate dataPovoamento;
    // Quantidade inicial/atual de alevinos no lote
    private int quantidadeAlevinos;
    // Espécie de peixe cultivada
    private String especie;
    // Peso inicial médio do alevino em kg
    private double pesoInicialAlevino;

    // Histórico de biometrias do lote
    private List<Biometria> historicoBiometria;
    // Histórico de arraçoamento/alimentação do lote
    private List<Racao> historicoAlimentacao;

    // Construtor padrão
    public LotePeixe() {

    }

    // Construtor completo do lote
    public LotePeixe(String idLote, LocalDate dataPovoamento, int quantidadeAlevinos, String especie, double pesoInicialAlevino) {
        this.idLote = idLote;
        this.dataPovoamento = dataPovoamento;
        this.quantidadeAlevinos = quantidadeAlevinos;
        this.especie = especie;
        this.pesoInicialAlevino = pesoInicialAlevino;
        this.historicoBiometria = new ArrayList<>();
        this.historicoAlimentacao = new ArrayList<>();
    }

    // Adiciona um registro de biometria ao histórico do lote
    public void adicionarBiometria(Biometria b){
        this.historicoBiometria.add(b);
    }

    // Adiciona um registro de alimentação ao histórico do lote
    public void adicionarAlimentacao(Racao r){
        this.historicoAlimentacao.add(r);
    }

    // Calcula a Taxa de Conversão Alimentar (FCA) do lote
    // Fórmula: FCA = Total Ração Consumida (kg) / Ganho de Peso Total (kg)
    public double calcularTaxaConversaoAlimentar(){
        // Acumula o total de ração consumida pelo lote
        double totalRacaoConsumida = 0;
        for (Racao r : historicoAlimentacao){
            totalRacaoConsumida += r.getQunatidadeKg();
        }

        // Retorna 0.0 caso não haja biometrias registradas ou consumo de ração
        if (historicoBiometria.isEmpty() || totalRacaoConsumida == 0){
            return 0.0;
        }

        // Obtém a biometria mais recente
        Biometria ultimaBiometria = historicoBiometria.get(historicoBiometria.size() - 1);

        // Calcula o ganho de peso total da biomassa
        double pesoTotalautal = (ultimaBiometria.getPesoMedio() * quantidadeAlevinos);
        double pesoTotalInicial = (pesoInicialAlevino * quantidadeAlevinos);
        double ganhoDePesoTotal = pesoTotalautal - pesoTotalInicial;

        if (ganhoDePesoTotal <= 0) return 0.0;

        // Retorna a razão FCA
        return totalRacaoConsumida / ganhoDePesoTotal;
    }

    // Obtém o ID do lote
    public String getIdLote() {
        return idLote;
    }

    // Define o ID do lote
    public void setIdLote(String idLote) {
        this.idLote = idLote;
    }

    // Obtém a data de povoamento
    public LocalDate getDataPovoamento() {
        return dataPovoamento;
    }

    // Define a data de povoamento
    public void setDataPovoamento(LocalDate dataPovoamento) {
        this.dataPovoamento = dataPovoamento;
    }

    // Obtém a quantidade de alevinos
    public int getQuantidadeAlevinos() {
        return quantidadeAlevinos;
    }

    // Define a quantidade de alevinos
    public void setQuantidadeAlevinos(int quantidadeAlevinos) {
        this.quantidadeAlevinos = quantidadeAlevinos;
    }

    // Obtém a espécie do lote
    public String getEspecie() {
        return especie;
    }

    // Define a espécie do lote
    public void setEspecie(String especie) {
        this.especie = especie;
    }

    // Obtém o peso inicial médio do alevino em kg
    public double getPesoInicialAlevino() {
        return pesoInicialAlevino;
    }

    // Define o peso inicial médio do alevino em kg
    public void setPesoInicialAlevino(double pesoInicialAlevino) {
        this.pesoInicialAlevino = pesoInicialAlevino;
    }

    // Obtém o histórico de biometrias
    public List<Biometria> getHistoricoBiometria() {
        return historicoBiometria;
    }

    // Define o histórico de biometrias
    public void setHistoricoBiometria(List<Biometria> historicoBiometria) {
        this.historicoBiometria = historicoBiometria;
    }

    // Obtém o histórico de alimentações
    public List<Racao> getHistoricoAlimentacao() {
        return historicoAlimentacao;
    }

    // Define o histórico de alimentações
    public void setHistoricoAlimentacao(List<Racao> historicoAlimentacao) {
        this.historicoAlimentacao = historicoAlimentacao;
    }
}
