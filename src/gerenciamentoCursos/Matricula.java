package gerenciamentoCursos;

public class Matricula {
    private Academico academico;
    private Turma turma;

    public Academico getAcademico() {
        return academico;
    }

    public void setAcademico(Academico academico) {
        this.academico = academico;
    }

    public Turma getTurma() {
        return turma;
    }

    public void setTurma(Turma turma) {
        this.turma = turma;
    }

    public Matricula() {
    }

}
