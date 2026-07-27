package service;

import model.Cooperado;
import repository.SisPescaRepository;

import java.util.List;

// Serviço responsável por gerenciar as regras de negócio de cooperados.
public class CooperadoService {
    
    // Repositório de dados injetado
    private final SisPescaRepository repository;

    // Construtor com injeção do repositório.
    public CooperadoService(SisPescaRepository repository) {
        this.repository = repository;
    }

    // Cadastra um novo cooperado se o CPF não estiver em uso.
    public boolean cadastrarCooperado(String nome, String cpf, String propriedade) {
        // Valida se já existe cooperado com o mesmo CPF
        if (repository.buscarCooperadoPorCpf(cpf) != null) {
            return false;
        }
        // Cria e salva o novo cooperado
        Cooperado novo = new Cooperado(nome, cpf, propriedade);
        repository.salvarCooperado(novo);
        return true;
    }

    // Busca um cooperado pelo seu CPF.
    public Cooperado buscarPorCpf(String cpf) {
        return repository.buscarCooperadoPorCpf(cpf);
    }

    // Retorna a lista de todos os cooperados cadastrados.
    public List<Cooperado> listarTodos() {
        return repository.getCooperados();
    }
}
