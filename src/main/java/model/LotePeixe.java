package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class LotePeixe {

    private String idLote;
    private LocalDate dataPovoamento;
    private int quantidadeAlevinos;
    private String especie;
    private double pesoInicialAlevino;

    private List<Biometria> historicoBiometria;
    private List<Racao> historicoAlimentacao;

    public LotePeixe() {

    }

    public LotePeixe(String idLote, LocalDate dataPovoamento, int quantidadeAlevinos, String especie, double pesoInicialAlevino) {
        this.idLote = idLote;
        this.dataPovoamento = dataPovoamento;
        this.quantidadeAlevinos = quantidadeAlevinos;
        this.especie = especie;
        this.pesoInicialAlevino = pesoInicialAlevino;
        this.historicoBiometria = new ArrayList<>();
        this.historicoAlimentacao = new ArrayList<>();
    }

    public void adicionarBiometria(Biometria b){
        this.historicoBiometria.add(b);
    }

    public void adicionarAlimentacao(Racao r){
        this.historicoAlimentacao.add(r);
    }

    public double calcularTaxaConversaoAlimentar(){
        double totalRacaoConsumida = 0;
        for (Racao r : historicoAlimentacao){
            totalRacaoConsumida += r.getQunatidadeKg();
        }

        if (historicoBiometria.isEmpty() || totalRacaoConsumida == 0){
            return 0.0;
        }

        Biometria ultimaBiometria = historicoBiometria.get(historicoBiometria.size() - 1);

        double pesoTotalautal = (ultimaBiometria.getPesoMedio() * quantidadeAlevinos);
        double pesoTotalInicial = (pesoInicialAlevino * quantidadeAlevinos);
        double ganhoDePesoTotal = pesoTotalautal - pesoTotalInicial;

        if (ganhoDePesoTotal <= 0) return 0.0;

        //FCA = ração consumida / ganho de peso
        return totalRacaoConsumida / ganhoDePesoTotal;


    }

    public String getIdLote() {
        return idLote;
    }

    public void setIdLote(String idLote) {
        this.idLote = idLote;
    }

    public LocalDate getDataPovoamento() {
        return dataPovoamento;
    }

    public void setDataPovoamento(LocalDate dataPovoamento) {
        this.dataPovoamento = dataPovoamento;
    }

    public int getQuantidadeAlevinos() {
        return quantidadeAlevinos;
    }

    public void setQuantidadeAlevinos(int quantidadeAlevinos) {
        this.quantidadeAlevinos = quantidadeAlevinos;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public double getPesoInicialAlevino() {
        return pesoInicialAlevino;
    }

    public void setPesoInicialAlevino(double pesoInicialAlevino) {
        this.pesoInicialAlevino = pesoInicialAlevino;
    }

    public List<Biometria> getHistoricoBiometria() {
        return historicoBiometria;
    }

    public void setHistoricoBiometria(List<Biometria> historicoBiometria) {
        this.historicoBiometria = historicoBiometria;
    }

    public List<Racao> getHistoricoAlimentacao() {
        return historicoAlimentacao;
    }

    public void setHistoricoAlimentacao(List<Racao> historicoAlimentacao) {
        this.historicoAlimentacao = historicoAlimentacao;
    }
}
