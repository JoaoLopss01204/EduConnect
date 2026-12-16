package model;

public class Curso {
    private final String nome;
    private final String codigo;
    private final int cargaHoraria;

    public Curso(String nome, String codigo, int cargaHoraria) {
        if (nome == null || nome.isBlank() || codigo == null || codigo.isBlank()
                || cargaHoraria <= 0) {
            throw new IllegalArgumentException("Dados do curso inválidos.");
        }
        this.nome = nome.trim();
        this.codigo = codigo.trim();
        this.cargaHoraria = cargaHoraria;
    }

    public String getNome() { return nome; }
    public String getCodigo() { return codigo; }
    public int getCargaHoraria() { return cargaHoraria; }

    public String detalharCurso() {
        return nome + " | Código: " + codigo + " | Carga horária: " + cargaHoraria + "h";
    }

    public String gerarRelatorio() { return "CURSO: " + detalharCurso(); }

    @Override
    public String toString() { return nome + " (" + codigo + ")"; }
}
