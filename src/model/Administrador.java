package model;

public class Administrador extends Usuario {
    public Administrador(String nome, String login, String senha) {
        super(nome, login, senha);
    }

    @Override
    public boolean autenticar(String login, String senha) {
        return super.autenticar(login, senha);
    }

    @Override
    public String gerarRelatorio() {
        return "ADMINISTRADOR: " + getNome();
    }
}
