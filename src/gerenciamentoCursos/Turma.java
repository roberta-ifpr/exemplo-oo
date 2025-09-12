package gerenciamentoCursos;

public class Turma {
    private String nome;
    private Turma semestre;

    public Turma() {
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Turma getSemestre() {
        return semestre;
    }

    public void setSemestre(Turma semestre) {
        this.semestre = semestre;
    }

}
