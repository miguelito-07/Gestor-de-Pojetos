import java.util.ArrayList;
import java.util.List;

public class Projeto {

    int idProjeto;
    String nome;
    String descricao;
    String dataInicio;
    String dataConclusao;
    String status; // Ativo, Concluído, Cancelado
    String responsavel;

    List<Tarefa> tarefas = new ArrayList<>();
    List<Usuario> participantes = new ArrayList<>();

    void adicionarTarefa(Tarefa tarefa) {
        tarefas.add(tarefa);
        System.out.println("Tarefa adicionada: " + tarefa.titulo);
    }

    void removerTarefa(Tarefa tarefa) {
        tarefas.remove(tarefa);
        System.out.println("Tarefa removida: " + tarefa.titulo);
    }

    void adicionarParticipante(Usuario usuario) {
        participantes.add(usuario);
        System.out.println("Participante adicionado: " + usuario.nome);
    }
}