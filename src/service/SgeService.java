package service;

import java.util.ArrayList;
import java.util.List;
import model.*;
import repository.Repositorio;

public class SgeService {
    private final Repositorio<Aluno> alunos = new Repositorio<>();
    private final Repositorio<Professor> professores = new Repositorio<>();
    private final Repositorio<Curso> cursos = new Repositorio<>();
    private final Repositorio<Turma> turmas = new Repositorio<>();
    private final Repositorio<MatriculaAvaliacao> registros = new Repositorio<>();
    private final Administrador administradorPadrao =
            new Administrador("Administrador", "admin", "admin123");

    public Usuario autenticar(String login, String senha) {
        if (administradorPadrao.autenticar(login, senha)) return administradorPadrao;
        for (Aluno a : alunos.listar()) if (a.autenticar(login, senha)) return a;
        for (Professor p : professores.listar()) if (p.autenticar(login, senha)) return p;
        return null;
    }

    public Aluno cadastrarAluno(String nome, String matricula, Curso curso,
                                String login, String senha) {
        validarLoginDisponivel(login);
        for (Aluno a : alunos.listar()) {
            if (a.getMatricula().equalsIgnoreCase(matricula))
                throw new IllegalArgumentException("Já existe aluno com essa matrícula.");
        }
        Aluno aluno = new Aluno(nome, matricula, curso, login, senha);
        alunos.adicionar(aluno);
        return aluno;
    }

    public Professor cadastrarProfessor(String nome, String especialidade, String registro,
                                        String login, String senha) {
        validarLoginDisponivel(login);
        for (Professor p : professores.listar()) {
            if (p.getRegistro().equalsIgnoreCase(registro))
                throw new IllegalArgumentException("Já existe professor com esse registro.");
        }
        Professor professor = new Professor(nome, especialidade, registro, login, senha);
        professores.adicionar(professor);
        return professor;
    }

    private void validarLoginDisponivel(String login) {
        if (login == null || login.isBlank() || login.equalsIgnoreCase("admin"))
            throw new IllegalArgumentException("Login inválido ou reservado.");
        if (administradorPadrao.getLogin().equalsIgnoreCase(login))
            throw new IllegalArgumentException("Login já utilizado.");
        for (Aluno a : alunos.listar())
            if (a.getLogin().equalsIgnoreCase(login))
                throw new IllegalArgumentException("Esse login já está em uso.");
        for (Professor p : professores.listar())
            if (p.getLogin().equalsIgnoreCase(login))
                throw new IllegalArgumentException("Esse login já está em uso.");
    }

    public Curso cadastrarCurso(String nome, String codigo, int carga, String modalidade,
                                String detalhe) {
        for (Curso existente : cursos.listar())
            if (existente.getCodigo().equalsIgnoreCase(codigo))
                throw new IllegalArgumentException("Já existe curso com esse código.");
        Curso curso;
        if ("1".equals(modalidade))
            curso = new CursoPresencial(nome, codigo, carga, detalhe);
        else if ("2".equals(modalidade))
            curso = new CursoEAD(nome, codigo, carga, detalhe);
        else if ("3".equals(modalidade))
            curso = new Curso(nome, codigo, carga);
        else
            throw new IllegalArgumentException("Modalidade inválida.");
        cursos.adicionar(curso);
        return curso;
    }

    public Turma criarTurma(String codigo, int indiceProfessor, int indiceCurso) {
        for (Turma t : turmas.listar())
            if (t.getCodigo().equalsIgnoreCase(codigo))
                throw new IllegalArgumentException("Já existe turma com esse código.");
        Professor p = professores.buscar(indiceProfessor);
        Curso c = cursos.buscar(indiceCurso);
        if (p == null || c == null)
            throw new IllegalArgumentException("Professor ou curso inválido.");
        Turma turma = new Turma(codigo, p, c);
        turmas.adicionar(turma);
        return turma;
    }

    public void matricularAluno(int indiceTurma, int indiceAluno) {
        Turma turma = turmas.buscar(indiceTurma);
        Aluno aluno = alunos.buscar(indiceAluno);
        if (turma == null || aluno == null)
            throw new IllegalArgumentException("Turma ou aluno inválido.");
        if (!turma.adicionarAluno(aluno))
            throw new IllegalArgumentException("Aluno já está nessa turma.");
        registros.adicionar(new MatriculaAvaliacao(aluno, turma));
    }

    public void removerAlunoDaTurma(int indiceTurma, int indiceAluno) {
        Turma turma = turmas.buscar(indiceTurma);
        Aluno aluno = alunos.buscar(indiceAluno);
        if (turma == null || aluno == null)
            throw new IllegalArgumentException("Turma ou aluno inválido.");
        if (!turma.removerAluno(aluno.getMatricula()))
            throw new IllegalArgumentException("Aluno não está matriculado nessa turma.");
        registros.removerSe(r -> r.getAluno() == aluno && r.getTurma() == turma);
    }

    public void registrarAvaliacao(int indiceTurma, int indiceAluno,
                                   String descricao, double nota) {
        Turma turma = turmas.buscar(indiceTurma);
        Aluno aluno = alunos.buscar(indiceAluno);
        if (turma == null || aluno == null || !turma.getListaAlunos().contains(aluno))
            throw new IllegalArgumentException("O aluno não está matriculado nessa turma.");
        MatriculaAvaliacao registro = localizarRegistro(aluno, turma);
        if (registro == null) {
            registro = new MatriculaAvaliacao(aluno, turma);
            registros.adicionar(registro);
        }
        Avaliacao avaliacao = new Avaliacao(descricao);
        avaliacao.atribuirNota(nota);
        registro.adicionarAvaliacao(avaliacao);
    }

    private MatriculaAvaliacao localizarRegistro(Aluno aluno, Turma turma) {
        for (MatriculaAvaliacao r : registros.listar())
            if (r.getAluno() == aluno && r.getTurma() == turma) return r;
        return null;
    }

    public List<Aluno> listarAlunos() { return alunos.listar(); }
    public List<Professor> listarProfessores() { return professores.listar(); }
    public List<Curso> listarCursos() { return cursos.listar(); }
    public List<Turma> listarTurmas() { return turmas.listar(); }
    public List<MatriculaAvaliacao> listarRegistros() { return registros.listar(); }

    public Aluno buscarAluno(int indice) { return alunos.buscar(indice); }
    public Professor buscarProfessor(int indice) { return professores.buscar(indice); }
    public Curso buscarCurso(int indice) { return cursos.buscar(indice); }
    public Turma buscarTurma(int indice) { return turmas.buscar(indice); }

    public List<Turma> turmasDoProfessor(Professor professor) {
        List<Turma> resultado = new ArrayList<>();
        for (Turma t : turmas.listar()) if (t.getProfessor() == professor) resultado.add(t);
        return resultado;
    }

    public List<MatriculaAvaliacao> registrosDoAluno(Aluno aluno) {
        List<MatriculaAvaliacao> resultado = new ArrayList<>();
        for (MatriculaAvaliacao r : registros.listar())
            if (r.getAluno() == aluno) resultado.add(r);
        return resultado;
    }
}
