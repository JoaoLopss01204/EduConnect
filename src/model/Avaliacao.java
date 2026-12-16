package model;

public class Avaliacao {
    private double nota;
    private final String descricao;
    private boolean notaAtribuida;

    public Avaliacao(String descricao) {
        if (descricao == null || descricao.isBlank())
            throw new IllegalArgumentException("Descrição obrigatória.");
        this.descricao = descricao.trim();
        this.nota = 0;
        this.notaAtribuida = false;
    }

    public void atribuirNota(double valor) {
        if (!Double.isFinite(valor) || valor < 0 || valor > 10) {
            throw new IllegalArgumentException("A nota deve estar entre 0 e 10.");
        }
        this.nota = valor;
        this.notaAtribuida = true;
    }

    public double getNota() { return nota; }
    public String getDescricao() { return descricao; }
    public boolean isNotaAtribuida() { return notaAtribuida; }

    @Override
    public String toString() {
        return descricao + " | Nota: " + (notaAtribuida ? String.format("%.1f", nota) : "Pendente");
    }
}
