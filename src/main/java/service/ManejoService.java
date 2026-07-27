package service;

import model.Biometria;
import model.Criadouro;
import model.LotePeixe;
import model.Racao;
import repository.SisPescaRepository;

import java.time.LocalDate;

// Serviço responsável pelo manejo dos lotes de peixes (povoamento, biometrias e alimentação).
public class ManejoService {

    // Repositório de dados injetado
    private final SisPescaRepository repository;

    // Construtor com injeção do repositório.
    public ManejoService(SisPescaRepository repository) {
        this.repository = repository;
    }

    // Registra o povoamento de um novo lote em um criadouro disponível.
    public boolean povoarCriadouro(String codigoCriadouro, String idLote, int qtdAlevinos, double pesoInicial) {
        Criadouro c = repository.buscarCriadouroPorCodigo(codigoCriadouro);
        // Valida se o criadouro existe e se não está ocupado
        if (c == null || c.estaOcupado()) {
            return false;
        }
        // Cria o lote e aloca no criadouro
        LotePeixe novoLote = new LotePeixe(idLote, LocalDate.now(), qtdAlevinos, c.getEspecieSuportada(), pesoInicial);
        c.alocarLote(novoLote);
        return true;
    }

    // Registra uma amostragem biométrica no lote ativo do criadouro.
    public boolean registrarBiometria(String codigoCriadouro, double pesoMedio, double comprimentoMedio) {
        Criadouro c = repository.buscarCriadouroPorCodigo(codigoCriadouro);
        // Valida se o criadouro existe e possui um lote ativo
        if (c == null || !c.estaOcupado()) {
            return false;
        }
        // Cria a biometria com a data atual e adiciona ao lote
        Biometria b = new Biometria(LocalDate.now(), pesoMedio, comprimentoMedio);
        c.getLoteAtual().adicionarBiometria(b);
        return true;
    }

    // Registra o consumo de ração no lote ativo do criadouro.
    public boolean registrarAlimentacao(String codigoCriadouro, String tipoRacao, double quantidadeKg, double custoPorKg) {
        Criadouro c = repository.buscarCriadouroPorCodigo(codigoCriadouro);
        // Valida se o criadouro existe e possui um lote ativo
        if (c == null || !c.estaOcupado()) {
            return false;
        }
        // Cria a ração fornecida e adiciona ao lote
        Racao r = new Racao(tipoRacao, quantidadeKg, custoPorKg);
        c.getLoteAtual().adicionarAlimentacao(r);
        return true;
    }
}
