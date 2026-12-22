package dao;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import model.Projeto;

/** Persistência didática: cinco campos separados por ponto e vírgula. */
public class ProjetoCSV {
    private static final String CABECALHO = "id;nome;descricao;categoria;status";
    private final Path caminho;

    public ProjetoCSV() { this(Path.of("dados", "projetos.csv")); }
    public ProjetoCSV(Path caminho) { this.caminho = caminho; }

    public void salvar(List<Projeto> projetos) throws IOException {
        List<String> linhas = new ArrayList<>();
        linhas.add(CABECALHO);
        for (Projeto p : projetos) {
            String[] campos = {p.getNome(), p.getDescricao(), p.getCategoria(), p.getStatus()};
            for (String campo : campos) {
                if (campo == null || campo.contains(";") || campo.contains("\n") || campo.contains("\r")) {
                    throw new IllegalArgumentException("Campo CSV inválido no projeto " + p.getId());
                }
            }
            linhas.add(p.getId()+";"+String.join(";", campos));
        }
        if (caminho.getParent() != null) Files.createDirectories(caminho.getParent());
        Files.write(caminho, linhas, StandardCharsets.UTF_8);
    }

    public List<Projeto> listar() throws IOException {
        List<Projeto> projetos = new ArrayList<>();
        if (!Files.exists(caminho)) return projetos;
        List<String> linhas = Files.readAllLines(caminho, StandardCharsets.UTF_8);
        if (linhas.isEmpty() || !CABECALHO.equals(linhas.get(0)))
            throw new IOException("Cabeçalho CSV inválido: " + caminho);
        for (int i = 1; i < linhas.size(); i++) {
            String linha = linhas.get(i);
            if (linha.isBlank()) continue;
            String[] campos = linha.split(";", -1);
            if (campos.length != 5) throw new IOException("Linha CSV inválida: " + (i+1));
            try {
                projetos.add(new Projeto(Integer.parseInt(campos[0]), campos[1], campos[2], campos[3], campos[4]));
            } catch (NumberFormatException e) {
                throw new IOException("ID inválido na linha " + (i+1), e);
            }
        }
        return projetos;
    }
}
