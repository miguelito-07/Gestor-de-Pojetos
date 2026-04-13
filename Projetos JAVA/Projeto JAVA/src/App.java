public class App {
    public static void main(String[] args) {

        // Criando usuário
        Usuario user = new Usuario();
        user.nome = "Miguel";
        user.email = "miguel@email.com";

        // Criando projeto
        Projeto projeto = new Projeto();
        projeto.nome = "Sistema de Tarefas";
        projeto.responsavel = user.nome;

        // Criando tarefa
        Tarefa tarefa = new Tarefa();
        tarefa.titulo = "Criar backend";
        tarefa.status = "Pendente";

        // Relacionando tudo
        projeto.adicionarParticipante(user);
        projeto.adicionarTarefa(tarefa);

        // Testando métodos
        user.login();
        tarefa.atualizarStatus("Fazendo");

        System.out.println("Projeto: " + projeto.nome);
    }
}