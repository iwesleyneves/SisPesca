package service;

import model.Biometria;
import model.Criadouro;
import model.LotePeixe;
import model.Racao;
import repository.SisPescaRepository;

import java.time.LocalDate;

public class ManejoService {
    private final SisPescaRepository repository;

    public ManejoService(SisPescaRepository repository) {
        this.repository = repository;
    }

    public boolean povoarCriadouro(String codigoCriadouro, String idLote, int qtdAlevinos, double pesoInicial) {
        Criadouro c = repository.buscarCriadouroPorCodigo(codigoCriadouro);
        if (c == null || c.estaOcupado()) {
            return false;
        }
        LotePeixe novoLote = new LotePeixe(idLote, LocalDate.now(), qtdAlevinos, c.getEspecieSuportada(), pesoInicial);
        c.alocarLote(novoLote);
        return true;
    }

    public boolean registrarBiometria(String codigoCriadouro, double pesoMedio, double comprimentoMedio) {
        Criadouro c = repository.buscarCriadouroPorCodigo(codigoCriadouro);
        if (c == null || !c.estaOcupado()) {
            return false;
        }
        Biometria b = new Biometria(LocalDate.now(), pesoMedio, comprimentoMedio);
        c.getLoteAtual().adicionarBiometria(b);
        return true;
    }

    public boolean registrarAlimentacao(String codigoCriadouro, String tipoRacao, double quantidadeKg, double custoPorKg) {
        Criadouro c = repository.buscarCriadouroPorCodigo(codigoCriadouro);
        if (c == null || !c.estaOcupado()) {
            return false;
        }
        Racao r = new Racao(tipoRacao, quantidadeKg, custoPorKg);
        c.getLoteAtual().adicionarAlimentacao(r);
        return true;
    }
}
