package repository;

import model.Cooperado;
import model.Criadouro;

import java.util.ArrayList;
import java.util.List;

// Repositório em memória para persistência de dados do sistema SisPesca.
// Armazena as coleções de cooperados e criadouros cadastrados.
public class SisPescaRepository {

    // Lista de armazenamentos em memória para cooperados
    private List<Cooperado> cooperados = new ArrayList<>();
    // Lista de armazenamentos em memória para criadouros
    private List<Criadouro> criadouros = new ArrayList<>();

    // Adiciona e salva um novo cooperado no repositório.
    public void salvarCooperado(Cooperado cooperado) {
        cooperados.add(cooperado);
    }

    // Busca um cooperado pelo seu CPF.
    public Cooperado buscarCooperadoPorCpf(String cpf){
        for (Cooperado c : cooperados){
            if (c.getCpf().equals(cpf)) return c;
        }
        return null;
    }

    // Adiciona e salva um novo criadouro no repositório.
    public void salvarCriadouro(Criadouro criadouro){
        criadouros.add(criadouro);
    }

    // Busca um criadouro pelo seu código identificador único.
    public Criadouro buscarCriadouroPorCodigo(String codigo){
        for (Criadouro c : criadouros){
            if (c.getCodigo().equals(codigo)) return c;
        }
        return null;
    }

    // Retorna a lista de todos os criadouros cadastrados.
    public List<Criadouro> getCriadouros() {
        return criadouros;
    }

    // Retorna a lista de todos os cooperados cadastrados.
    public List<Cooperado> getCooperados() {
        return cooperados;
    }
}
