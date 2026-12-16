package model;

import java.util.ArrayList;
import java.util.List;

public class Turma {
    private final String codigo;
    private final Professor professor;
    private final Curso curso;
    private final List<Aluno> listaAlunos = new ArrayList<>();

    public Turma(String codigo, Professor professor, Curso curso) {
        if (codigo == null || codigo.isBlank() || professor == null || curso == null)
            throw new IllegalArgumentException("Código, professor e curso são obrigatórios.");
        this.codigo = codigo.trim();
        this.professor = professor;
        this.curso = curso;
    }

    public String getCodigo() { return codigo; }
    public Professor getProfessor() { return professor; }
    public Curso getCurso() { return curso; }
    public List<Aluno> getListaAlunos() { return new ArrayList<>(listaAlunos); }

    public boolean adicionarAluno(Aluno aluno) {
        if (aluno == null || listaAlunos.contains(aluno)) return false;
        listaAlunos.add(aluno);
        return true;
    }

    public boolean removerAluno(String matricula) {
        if (matricula == null) return false;
        return listaAlunos.removeIf(a -> a.getMatricula().equalsIgnoreCase(matricula.trim()));
    }

    public String resumo() {
        return "TURMA " + codigo + " | Professor: " + professor.getNome()
                + " | Curso: " + curso.getNome()
                + " | Alunos matriculados: " + listaAlunos.size();
    }
}
