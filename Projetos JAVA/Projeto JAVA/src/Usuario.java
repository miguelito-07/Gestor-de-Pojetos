public class Usuario {

    int idUsuario;
    String nome;
    String descricao;
    String email;
    String senha;
    String dataNascimento;
    String status; // Ativo, Inativo, Bloqueado

    void login() {
        System.out.println(nome + " logado com sucesso!");
    }

    void logout() {
        System.out.println(nome + " saiu do sistema.");
    }
}