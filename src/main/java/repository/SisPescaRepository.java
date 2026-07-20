package repository;

import model.Cooperado;
import model.Criadouro;

import java.util.ArrayList;
import java.util.List;

public class SisPescaRepository {

    private List<Cooperado> cooperados = new ArrayList<>();
    private List<Criadouro> criadouros = new ArrayList<>();

    public void salvarCooperado(Cooperado cooperado) {
        cooperados.add(cooperado);
    }

    public Cooperado buscarCooperadoPorCpf(String cpf){
        for (Cooperado c : cooperados){
            if (c.getCpf().equals(cpf)) return c;
        }
        return null;
    }

    public void salvarCriadouro(Criadouro criadouro){
        criadouros.add(criadouro);
    }

    public Criadouro buscarCriadouroPorCodigo(String codigo){
        for (Criadouro c : criadouros){
            if (c.getCodigo().equals(codigo)) return c;
        }
        return null;
    }

    public List<Criadouro> getCriadouros() {
        return criadouros;
    }

    public List<Cooperado> getCooperados() {
        return cooperados;
    }
}
