import model.Projeto;
import service.ProjetoService;

public class Main {
    public static void main(String[] args) {
        ProjetoService service = new ProjetoService();
        System.out.println("SISTEMA DE PROJETOS E PORTFÓLIO - AULA 03");
        service.adicionar(new Projeto(1, "Sistema Acadêmico", "Gestão acadêmica", "Software", "Em desenvolvimento"));
        service.adicionar(new Projeto(2, "Website Institucional", "Site da instituição", "Web", "Concluído"));
        service.adicionar(new Projeto(3, "Aplicativo Mobile", "Organização de atividades", "Mobile", "Planejado"));
        service.adicionar(new Projeto(4, "Portal de Eventos", "Divulgação de eventos", "Web", "Em desenvolvimento"));
        service.adicionar(new Projeto(5, "Sistema Financeiro", "Controle financeiro", "Software", "Concluído"));

        System.out.println("\nLISTAGEM INICIAL");
        for (Projeto p : service.listar()) p.exibirDados();
        System.out.println("Total: " + service.listar().size());

        System.out.println("\nBUSCA PELO ID 3");
        Projeto encontrado = service.buscarPorId(3);
        if (encontrado != null) encontrado.exibirDados();
        else System.out.println("Projeto não encontrado.");

        System.out.println("\nCATEGORIA WEB");
        for (Projeto p : service.buscarPorCategoria("Web")) p.exibirDados();

        System.out.println("\nSTATUS CONCLUÍDO");
        for (Projeto p : service.buscarPorStatus("Concluído")) p.exibirDados();

        System.out.println("\nBUSCA POR ID INEXISTENTE (99)");
        System.out.println(service.buscarPorId(99) == null ? "Projeto não encontrado." : "Projeto encontrado.");

        System.out.println("\nALTERAÇÃO DO STATUS DO ID 3");
        System.out.println("Alterado: " + service.alterarStatus(3, "Em desenvolvimento"));
        service.buscarPorId(3).exibirDados();

        System.out.println("\nREMOÇÃO DO ID 4");
        System.out.println("Removido: " + service.removerPorId(4));
        System.out.println("ID 4 ausente: " + (service.buscarPorId(4) == null));

        System.out.println("\nVALIDAÇÃO DE CADASTRO");
        System.out.println("ID duplicado recusado: " + !service.adicionar(
            new Projeto(1, "Duplicado", "Teste", "Software", "Planejado")));
        System.out.println("Nome vazio recusado: " + !service.adicionar(
            new Projeto(6, "  ", "Teste", "Software", "Planejado")));
        System.out.println("Total final: " + service.listar().size());
    }
}
