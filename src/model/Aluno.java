package model;

public class Aluno extends Usuario {
    private final String matricula;
    private Curso curso;

    public Aluno(String nome, String matricula, Curso curso, String login, String senha) {
        super(nome, login, senha);
        if (matricula == null || matricula.isBlank()) {
            throw new IllegalArgumentException("Matrícula obrigatória.");
        }
        this.matricula = matricula.trim();
        this.curso = curso;
    }

    public String getMatricula() { return matricula; }
    public Curso getCurso() { return curso; }
    public void setCurso(Curso curso) { this.curso = curso; }

    @Override
    public boolean autenticar(String login, String senha) {
        return super.autenticar(login, senha);
    }

    @Override
    public String gerarRelatorio() {
        return "ALUNO: " + getNome() + " | Matrícula: " + matricula
                + " | Curso: " + (curso == null ? "Não definido" : curso.getNome());
    }

    @Override
    public String toString() { return getNome() + " (" + matricula + ")"; }
}
