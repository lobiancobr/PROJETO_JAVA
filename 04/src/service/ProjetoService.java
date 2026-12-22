package service;

import dao.ProjetoCSV;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import model.Projeto;

public class ProjetoService {
    private final List<Projeto> projetos = new ArrayList<>();
    private final ProjetoCSV dao;
    public ProjetoService() { this(new ProjetoCSV()); }
    public ProjetoService(ProjetoCSV dao) { this.dao = dao; }

    public void carregar() throws IOException {
        List<Projeto> carregados = dao.listar();
        // Validar antes de substituir a lista existente.
        ProjetoService temporario = new ProjetoService(dao);
        for (Projeto p : carregados) {
            if (!temporario.adicionar(p)) throw new IOException("Projeto inválido ou ID repetido no CSV: " + p.getId());
        }
        projetos.clear();
        projetos.addAll(carregados);
    }
    public void salvar() throws IOException { dao.salvar(projetos); }
    public boolean adicionar(Projeto p) {
        if (p == null || p.getId() <= 0 || p.getNome() == null || p.getNome().isBlank() || buscarPorId(p.getId()) != null)
            return false;
        projetos.add(p); return true;
    }
    public List<Projeto> listar() { return new ArrayList<>(projetos); }
    public Projeto buscarPorId(int id) {
        for (Projeto p : projetos) if (p.getId() == id) return p;
        return null;
    }
    public List<Projeto> buscarPorCategoria(String categoria) {
        List<Projeto> r = new ArrayList<>();
        if (categoria == null) return r;
        for (Projeto p : projetos) if (categoria.equalsIgnoreCase(p.getCategoria())) r.add(p);
        return r;
    }
    public List<Projeto> buscarPorStatus(String status) {
        List<Projeto> r = new ArrayList<>();
        if (status == null) return r;
        for (Projeto p : projetos) if (status.equalsIgnoreCase(p.getStatus())) r.add(p);
        return r;
    }
    public boolean alterarStatus(int id, String status) {
        Projeto p = buscarPorId(id);
        if (p == null || status == null || status.isBlank()) return false;
        p.setStatus(status); return true;
    }
    public boolean removerPorId(int id) {
        Projeto p = buscarPorId(id);
        return p != null && projetos.remove(p);
    }
}
