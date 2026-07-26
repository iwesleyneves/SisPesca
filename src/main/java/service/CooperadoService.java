package service;

import model.Cooperado;
import repository.SisPescaRepository;

import java.util.List;

public class CooperadoService {
    private final SisPescaRepository repository;

    public CooperadoService(SisPescaRepository repository) {
        this.repository = repository;
    }

    public boolean cadastrarCooperado(String nome, String cpf, String propriedade) {
        if (repository.buscarCooperadoPorCpf(cpf) != null) {
            return false;
        }
        Cooperado novo = new Cooperado(nome, cpf, propriedade);
        repository.salvarCooperado(novo);
        return true;
    }

    public Cooperado buscarPorCpf(String cpf) {
        return repository.buscarCooperadoPorCpf(cpf);
    }

    public List<Cooperado> listarTodos() {
        return repository.getCooperados();
    }
}
