package model;

public abstract class Usuario implements Autenticacao {
    private final String nome;
    private final String login;
    private final String senha;

    public Usuario(String nome, String login, String senha) {
        if (nome == null || nome.isBlank() || login == null || login.isBlank()
                || senha == null || senha.isBlank()) {
            throw new IllegalArgumentException("Nome, login e senha são obrigatórios.");
        }
        this.nome = nome.trim();
        this.login = login.trim();
        this.senha = senha;
    }

    public String getNome() { return nome; }
    public String getLogin() { return login; }

    @Override
    public boolean autenticar(String login, String senha) {
        return login != null && senha != null
                && this.login.equals(login.trim()) && this.senha.equals(senha);
    }

    public abstract String gerarRelatorio();
}
