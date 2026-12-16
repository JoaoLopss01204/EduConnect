package ui;

import java.util.List;
import java.util.Scanner;
import model.*;
import service.SgeService;

public class Menu {
    private final Scanner sc = new Scanner(System.in);
    private final SgeService service = new SgeService();

    public void iniciar() {
        System.out.println("=== EDUCONNECT | SISTEMA DE GESTÃO EDUCACIONAL ===");
        System.out.println("Acesso inicial do administrador: login admin | senha admin123");
        while (true) {
            Usuario usuario = telaLogin();
            if (usuario == null) {
                System.out.println("Sistema encerrado.");
                return;
            }
            System.out.println("\nBem-vindo(a), " + usuario.getNome() + "!");
            if (usuario instanceof Administrador) menuAdministrador();
            else if (usuario instanceof Professor) menuProfessor((Professor) usuario);
            else if (usuario instanceof Aluno) menuAluno((Aluno) usuario);
        }
    }

    private Usuario telaLogin() {
        while (true) {
            System.out.println("\n=== LOGIN ===");
            String login = lerTexto("Login (ou 0 para sair): ");
            if ("0".equals(login)) return null;
            String senha = lerTexto("Senha: ");
            Usuario usuario = service.autenticar(login, senha);
            if (usuario != null) return usuario;
            System.out.println("Login ou senha incorretos. Tente novamente.");
        }
    }

    private void menuAdministrador() {
        int opcao;
        do {
            System.out.println("\n=== MENU DO ADMINISTRADOR ===");
            System.out.println("1 - Cadastrar curso");
            System.out.println("2 - Cadastrar professor");
            System.out.println("3 - Cadastrar aluno");
            System.out.println("4 - Criar turma");
            System.out.println("5 - Matricular aluno");
            System.out.println("6 - Remover aluno de turma");
            System.out.println("7 - Registrar avaliação");
            System.out.println("8 - Relatórios gerais");
            System.out.println("9 - Sair da conta");
            opcao = lerInt("Escolha: ");
            try {
                switch (opcao) {
                    case 1 -> cadastrarCurso();
                    case 2 -> cadastrarProfessor();
                    case 3 -> cadastrarAluno();
                    case 4 -> criarTurma();
                    case 5 -> matricularAluno();
                    case 6 -> removerAluno();
                    case 7 -> registrarAvaliacao();
                    case 8 -> relatoriosGerais();
                    case 9 -> System.out.println("Saindo da conta administrativa...");
                    default -> System.out.println("Opção inválida.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Não foi possível concluir: " + e.getMessage());
            }
        } while (opcao != 9);
    }

    private void menuProfessor(Professor professor) {
        int opcao;
        do {
            System.out.println("\n=== MENU DO PROFESSOR ===");
            System.out.println("1 - Consultar minhas turmas");
            System.out.println("2 - Consultar alunos das minhas turmas");
            System.out.println("3 - Sair da conta");
            opcao = lerInt("Escolha: ");
            switch (opcao) {
                case 1 -> {
                    List<Turma> turmas = service.turmasDoProfessor(professor);
                    if (turmas.isEmpty()) System.out.println("Você ainda não possui turmas.");
                    for (Turma t : turmas) System.out.println(t.resumo());
                }
                case 2 -> {
                    List<Turma> turmas = service.turmasDoProfessor(professor);
                    for (Turma t : turmas) {
                        System.out.println("\n" + t.resumo());
                        for (Aluno a : t.getListaAlunos()) System.out.println(" - " + a);
                    }
                    if (turmas.isEmpty()) System.out.println("Você ainda não possui turmas.");
                }
                case 3 -> System.out.println("Saindo da conta...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 3);
    }

    private void menuAluno(Aluno aluno) {
        int opcao;
        do {
            System.out.println("\n=== MENU DO ALUNO ===");
            System.out.println("1 - Consultar meus dados");
            System.out.println("2 - Consultar minhas avaliações");
            System.out.println("3 - Sair da conta");
            opcao = lerInt("Escolha: ");
            switch (opcao) {
                case 1 -> System.out.println(aluno.gerarRelatorio());
                case 2 -> {
                    List<MatriculaAvaliacao> registros = service.registrosDoAluno(aluno);
                    if (registros.isEmpty()) System.out.println("Nenhuma avaliação registrada.");
                    for (MatriculaAvaliacao r : registros) {
                        System.out.println("Turma: " + r.getTurma().getCodigo());
                        for (Avaliacao a : r.getAvaliacoes()) System.out.println(" - " + a);
                    }
                }
                case 3 -> System.out.println("Saindo da conta...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 3);
    }

    private void cadastrarCurso() {
        String nome = lerTexto("Nome do curso: ");
        String codigo = lerTexto("Código: ");
        int carga = lerInt("Carga horária: ");
        System.out.println("1-Presencial | 2-EAD | 3-Outro");
        String modalidade = lerTexto("Modalidade: ");
        String detalhe = "";
        if ("1".equals(modalidade)) detalhe = lerTexto("Sala de aula: ");
        if ("2".equals(modalidade)) detalhe = lerTexto("Plataforma virtual: ");
        Curso c = service.cadastrarCurso(nome, codigo, carga, modalidade, detalhe);
        System.out.println("Cadastrado: " + c.detalharCurso());
    }

    private void cadastrarProfessor() {
        Professor p = service.cadastrarProfessor(
                lerTexto("Nome: "), lerTexto("Especialidade: "), lerTexto("Registro: "),
                lerTexto("Login para acesso: "), lerTexto("Senha: "));
        System.out.println("Professor cadastrado: " + p);
    }

    private void cadastrarAluno() {
        listarCursos();
        int curso = lerInt("Índice do curso (-1 para não definir): ");
        Curso c = curso == -1 ? null : service.buscarCurso(curso);
        if (curso != -1 && c == null) throw new IllegalArgumentException("Índice de curso inválido.");
        Aluno a = service.cadastrarAluno(lerTexto("Nome: "), lerTexto("Matrícula: "),
                c, lerTexto("Login para acesso: "), lerTexto("Senha: "));
        System.out.println("Aluno cadastrado: " + a);
    }

    private void criarTurma() {
        listarProfessores();
        int p = lerInt("Índice do professor: ");
        listarCursos();
        int c = lerInt("Índice do curso: ");
        Turma t = service.criarTurma(lerTexto("Código da turma: "), p, c);
        System.out.println("Turma criada: " + t.resumo());
    }

    private void matricularAluno() {
        listarTurmas();
        int t = lerInt("Índice da turma: ");
        listarAlunos();
        int a = lerInt("Índice do aluno: ");
        service.matricularAluno(t, a);
        System.out.println("Aluno matriculado com sucesso.");
    }

    private void removerAluno() {
        listarTurmas();
        int t = lerInt("Índice da turma: ");
        listarAlunos();
        int a = lerInt("Índice do aluno: ");
        service.removerAlunoDaTurma(t, a);
        System.out.println("Aluno removido da turma e avaliações vinculadas excluídas.");
    }

    private void registrarAvaliacao() {
        listarTurmas();
        int t = lerInt("Índice da turma: ");
        listarAlunos();
        int a = lerInt("Índice do aluno: ");
        String descricao = lerTexto("Descrição da avaliação: ");
        double nota = lerDouble("Nota (0 a 10): ");
        service.registrarAvaliacao(t, a, descricao, nota);
        System.out.println("Avaliação registrada.");
    }

    private void relatoriosGerais() {
        System.out.println("\n--- CURSOS ---");
        for (Curso c : service.listarCursos()) System.out.println(c.gerarRelatorio());
        System.out.println("\n--- PROFESSORES ---");
        for (Professor p : service.listarProfessores()) System.out.println(p.gerarRelatorio());
        System.out.println("\n--- ALUNOS ---");
        for (Aluno a : service.listarAlunos()) System.out.println(a.gerarRelatorio());
        System.out.println("\n--- TURMAS ---");
        for (Turma t : service.listarTurmas()) System.out.println(t.resumo());
        System.out.println("\n--- AVALIAÇÕES ---");
        for (MatriculaAvaliacao r : service.listarRegistros()) {
            System.out.println(r.getAluno() + " | Turma: " + r.getTurma().getCodigo());
            for (Avaliacao a : r.getAvaliacoes()) System.out.println("  " + a);
        }
    }

    private void listarCursos() {
        List<Curso> cursos = service.listarCursos();
        if (cursos.isEmpty()) System.out.println("Nenhum curso cadastrado.");
        for (int i = 0; i < cursos.size(); i++)
            System.out.println(i + " - " + cursos.get(i).detalharCurso());
    }
    private void listarProfessores() {
        List<Professor> professores = service.listarProfessores();
        if (professores.isEmpty()) System.out.println("Nenhum professor cadastrado.");
        for (int i = 0; i < professores.size(); i++)
            System.out.println(i + " - " + professores.get(i));
    }
    private void listarAlunos() {
        List<Aluno> alunos = service.listarAlunos();
        if (alunos.isEmpty()) System.out.println("Nenhum aluno cadastrado.");
        for (int i = 0; i < alunos.size(); i++)
            System.out.println(i + " - " + alunos.get(i));
    }
    private void listarTurmas() {
        List<Turma> turmas = service.listarTurmas();
        if (turmas.isEmpty()) System.out.println("Nenhuma turma cadastrada.");
        for (int i = 0; i < turmas.size(); i++)
            System.out.println(i + " - " + turmas.get(i).resumo());
    }

    private String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return sc.nextLine().trim();
    }
    private int lerInt(String mensagem) {
        while (true) {
            try { return Integer.parseInt(lerTexto(mensagem)); }
            catch (NumberFormatException e) { System.out.println("Digite um número inteiro."); }
        }
    }
    private double lerDouble(String mensagem) {
        while (true) {
            try { return Double.parseDouble(lerTexto(mensagem).replace(",", ".")); }
            catch (NumberFormatException e) { System.out.println("Digite um número válido."); }
        }
    }
}
