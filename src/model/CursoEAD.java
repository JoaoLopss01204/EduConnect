package model;

public class CursoEAD extends Curso {
    private final String plataformaVirtual;

    public CursoEAD(String nome, String codigo, int cargaHoraria, String plataformaVirtual) {
        super(nome, codigo, cargaHoraria);
        if (plataformaVirtual == null || plataformaVirtual.isBlank())
            throw new IllegalArgumentException("Plataforma virtual obrigatória.");
        this.plataformaVirtual = plataformaVirtual.trim();
    }

    @Override
    public String detalharCurso() {
        return super.detalharCurso() + " | Modalidade: EAD | Plataforma: " + plataformaVirtual;
    }
}
