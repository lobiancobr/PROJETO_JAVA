import model.Projeto;
import service.ProjetoService;

public class Main {
    public static void main(String[] args) throws Exception {
        ProjetoService service = new ProjetoService();
        service.carregar();
        System.out.println("Projetos recuperados do CSV: " + service.listar().size());
        for (Projeto p : service.listar()) p.exibirDados();

        // Cadastra apenas uma vez: reexecutar não duplica nem apaga registros.
        if (service.buscarPorId(4) == null) {
            boolean cadastrado = service.adicionar(new Projeto(4, "Portal de Eventos",
                "Sistema para gerenciamento de eventos", "Web", "Planejado"));
            if (cadastrado) {
                service.salvar();
                System.out.println("Projeto 4 cadastrado e salvo no CSV.");
            }
        } else {
            System.out.println("Projeto 4 já estava salvo. Nenhum cadastro duplicado.");
        }

        System.out.println("Busca pelo ID 999:");
        Projeto inexistente = service.buscarPorId(999);
        System.out.println(inexistente == null ? "Projeto não encontrado." : inexistente.getNome());
        System.out.println("Total atual: " + service.listar().size());
        System.out.println("Execute novamente para verificar a persistência.");
        // Alteração e remoção com service.salvar() serão exploradas no CRUD da aula 05.
    }
}
