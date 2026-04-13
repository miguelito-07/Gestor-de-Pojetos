public class Tarefa {

    int idTarefa;
    String titulo;
    String descricao;
    String dataCriacao;
    String dataConclusao;
    String prioridade; // Baixa, Média, Alta
    String status; // Pendente, Fazendo, Feito

    void atualizarStatus(String novoStatus) {
        this.status = novoStatus;
        System.out.println("Status atualizado para: " + status);
    }

    void definirPrazo(String data) {
        this.dataConclusao = data;
        System.out.println("Prazo definido para: " + dataConclusao);
    }
}