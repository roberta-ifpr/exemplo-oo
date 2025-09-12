package gerenciamentoCursos;

import java.util.List;

public class Semestre {
    private List<Disciplina> disciplinas;

    public Semestre() {
    }

    public List<Disciplina> getDisciplinas() {
        return disciplinas;
    }

    public void setDisciplinas(List<Disciplina> disciplinas) {
        this.disciplinas = disciplinas;
    }

}
