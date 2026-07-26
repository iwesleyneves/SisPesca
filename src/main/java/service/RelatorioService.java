package service;

import model.Cooperado;
import model.Criadouro;
import repository.SisPescaRepository;
import util.RelatorioProdutividade;

import java.util.List;

public class RelatorioService {
    private final SisPescaRepository repository;

    public RelatorioService(SisPescaRepository repository) {
        this.repository = repository;
    }

    public boolean gerarRelatorioTodosCriadouros() {
        List<Criadouro> criadouros = repository.getCriadouros();
        if (criadouros.isEmpty()) {
            return false;
        }
        for (Criadouro c : criadouros) {
            RelatorioProdutividade.gerarRelatorioCriadouro(c);
        }
        return true;
    }

    public boolean gerarRelatorioCooperado(String cpf) {
        Cooperado coop = repository.buscarCooperadoPorCpf(cpf);
        if (coop == null) {
            return false;
        }
        RelatorioProdutividade.gerarRelatorioCooperado(coop, repository.getCriadouros());
        return true;
    }
}
