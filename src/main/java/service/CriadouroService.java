package service;

import model.Cooperado;
import model.Criadouro;
import model.TanqueRede;
import model.Viveiro;
import repository.SisPescaRepository;

import java.util.List;

// Serviço responsável por gerenciar regras de negócio de criadouros (Tanques-Rede e Viveiros).
public class CriadouroService {
    
    // Repositório de dados injetado
    private final SisPescaRepository repository;

    // Construtor com injeção do repositório.
    public CriadouroService(SisPescaRepository repository) {
        this.repository = repository;
    }

    // Busca um criadouro pelo código identificador.
    public Criadouro buscarPorCodigo(String codigo) {
        return repository.buscarCriadouroPorCodigo(codigo);
    }

    // Cadastra um novo criadouro (Viveiro se tipo == 2, senão Tanque-Rede).
    public boolean cadastrarCriadouro(String codigo, int tipo, double capacidade, String especie, Cooperado dono) {
        // Valida se o código do criadouro já existe
        if (repository.buscarCriadouroPorCodigo(codigo) != null) {
            return false;
        }
        // Instancia a estrutura apropriada conforme o tipo
        Criadouro criadouro = (tipo == 2)
                ? new Viveiro(codigo, capacidade, especie, dono)
                : new TanqueRede(codigo, capacidade, especie, dono);
        repository.salvarCriadouro(criadouro);
        return true;
    }

    // Retorna a lista de todos os criadouros cadastrados.
    public List<Criadouro> listarTodos() {
        return repository.getCriadouros();
    }
}
