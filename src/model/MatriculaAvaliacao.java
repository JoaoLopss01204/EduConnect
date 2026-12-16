package model;

import java.util.ArrayList;
import java.util.List;

public class MatriculaAvaliacao {
    private final Aluno aluno;
    private final Turma turma;
    private final List<Avaliacao> avaliacoes = new ArrayList<>();

    public MatriculaAvaliacao(Aluno aluno, Turma turma) {
        if (aluno == null || turma == null)
            throw new IllegalArgumentException("Aluno e turma são obrigatórios.");
        this.aluno = aluno;
        this.turma = turma;
    }

    public void adicionarAvaliacao(Avaliacao avaliacao) {
        if (avaliacao == null) throw new IllegalArgumentException("Avaliação inválida.");
        avaliacoes.add(avaliacao);
    }

    public Aluno getAluno() { return aluno; }
    public Turma getTurma() { return turma; }
    public List<Avaliacao> getAvaliacoes() { return new ArrayList<>(avaliacoes); }
}
