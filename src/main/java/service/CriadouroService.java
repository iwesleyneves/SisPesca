package service;

import model.Cooperado;
import model.Criadouro;
import model.TanqueRede;
import model.Viveiro;
import repository.SisPescaRepository;

import java.util.List;

public class CriadouroService {
    private final SisPescaRepository repository;

    public CriadouroService(SisPescaRepository repository) {
        this.repository = repository;
    }

    public Criadouro buscarPorCodigo(String codigo) {
        return repository.buscarCriadouroPorCodigo(codigo);
    }

    public boolean cadastrarCriadouro(String codigo, int tipo, double capacidade, String especie, Cooperado dono) {
        if (repository.buscarCriadouroPorCodigo(codigo) != null) {
            return false;
        }
        Criadouro criadouro = (tipo == 2)
                ? new Viveiro(codigo, capacidade, especie, dono)
                : new TanqueRede(codigo, capacidade, especie, dono);
        repository.salvarCriadouro(criadouro);
        return true;
    }

    public List<Criadouro> listarTodos() {
        return repository.getCriadouros();
    }
}
