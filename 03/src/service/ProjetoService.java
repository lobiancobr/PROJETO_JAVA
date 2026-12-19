package service;

import java.util.ArrayList;
import java.util.List;
import model.Projeto;

public class ProjetoService {
    private final List<Projeto> projetos = new ArrayList<>();

    public boolean adicionar(Projeto projeto) {
        if (projeto == null || projeto.getId() <= 0 ||
            projeto.getNome() == null || projeto.getNome().isBlank() ||
            buscarPorId(projeto.getId()) != null) {
            return false;
        }
        projetos.add(projeto);
        return true;
    }

    public List<Projeto> listar() {
        return new ArrayList<>(projetos);
    }

    public Projeto buscarPorId(int id) {
        for (Projeto projeto : projetos) {
            if (projeto.getId() == id) return projeto;
        }
        return null;
    }

    public List<Projeto> buscarPorCategoria(String categoria) {
        List<Projeto> resultado = new ArrayList<>();
        if (categoria == null) return resultado;
        for (Projeto projeto : projetos) {
            if (categoria.equalsIgnoreCase(projeto.getCategoria())) resultado.add(projeto);
        }
        return resultado;
    }

    public List<Projeto> buscarPorStatus(String status) {
        List<Projeto> resultado = new ArrayList<>();
        if (status == null) return resultado;
        for (Projeto projeto : projetos) {
            if (status.equalsIgnoreCase(projeto.getStatus())) resultado.add(projeto);
        }
        return resultado;
    }

    public boolean removerPorId(int id) {
        Projeto projeto = buscarPorId(id);
        return projeto != null && projetos.remove(projeto);
    }

    public boolean alterarStatus(int id, String novoStatus) {
        Projeto projeto = buscarPorId(id);
        if (projeto == null || novoStatus == null || novoStatus.isBlank()) return false;
        projeto.setStatus(novoStatus);
        return true;
    }
}
