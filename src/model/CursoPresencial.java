package model;

public class CursoPresencial extends Curso {
    private final String salaAula;

    public CursoPresencial(String nome, String codigo, int cargaHoraria, String salaAula) {
        super(nome, codigo, cargaHoraria);
        if (salaAula == null || salaAula.isBlank())
            throw new IllegalArgumentException("Sala de aula obrigatória.");
        this.salaAula = salaAula.trim();
    }

    @Override
    public String detalharCurso() {
        return super.detalharCurso() + " | Modalidade: Presencial | Sala: " + salaAula;
    }
}
