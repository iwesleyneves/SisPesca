package service;

import model.Cooperado;
import model.Criadouro;
import repository.SisPescaRepository;
import util.RelatorioProdutividade;

import java.util.List;

// Serviço responsável pela busca e emissão dos relatórios de produtividade.
public class RelatorioService {

    // Repositório de dados injetado
    private final SisPescaRepository repository;

    // Construtor com injeção do repositório.
    public RelatorioService(SisPescaRepository repository) {
        this.repository = repository;
    }

    // Gera os relatórios de produtividade para todos os criadouros cadastrados.
    public boolean gerarRelatorioTodosCriadouros() {
        List<Criadouro> criadouros = repository.getCriadouros();
        // Retorna falso se não houver nenhum criadouro cadastrado
        if (criadouros.isEmpty()) {
            return false;
        }
        // Gera o relatório para cada criadouro
        for (Criadouro c : criadouros) {
            RelatorioProdutividade.gerarRelatorioCriadouro(c);
        }
        return true;
    }

    // Gera o relatório consolidado de produtividade para um cooperado específico.
    public boolean gerarRelatorioCooperado(String cpf) {
        Cooperado coop = repository.buscarCooperadoPorCpf(cpf);
        // Retorna falso se o cooperado não for encontrado pelo CPF
        if (coop == null) {
            return false;
        }
        // Emite o relatório formatado filtrando a lista total de criadouros
        RelatorioProdutividade.gerarRelatorioCooperado(coop, repository.getCriadouros());
        return true;
    }
}
