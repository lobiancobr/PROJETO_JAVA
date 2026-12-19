import model.Projeto;

public class Main {
    public static void main(String[] args) {
        System.out.println("SISTEMA DE PROJETOS E PORTFÓLIO - AULA 02");
        Projeto p1 = new Projeto(1, "Sistema Acadêmico", "Gestão acadêmica", "Software", "Em desenvolvimento");
        Projeto p2 = new Projeto(2, "Website Institucional", "Site da instituição", "Web", "Concluído");
        Projeto p3 = new Projeto(3, "Aplicativo Mobile", "Organização de atividades", "Mobile", "Planejado");
        System.out.println("PROJETOS INICIAIS");
        p1.exibirDados();
        p2.exibirDados();
        p3.exibirDados();
        System.out.println("ALTERANDO APENAS O PROJETO 3");
        p3.setNome("Aplicativo de Tarefas");
        p3.setCategoria("Produtividade");
        p3.setStatus("Em desenvolvimento");
        p3.exibirDados();
        System.out.println("OS OUTROS PROJETOS PERMANECEM IGUAIS");
        p1.exibirDados();
        p2.exibirDados();
    }
}
