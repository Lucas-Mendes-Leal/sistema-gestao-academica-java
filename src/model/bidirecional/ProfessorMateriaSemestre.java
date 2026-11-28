package model.bidirecional;

public class ProfessorMateriaSemestre extends Relacionamento {

    public ProfessorMateriaSemestre(int id, int id1, int id2) {
        super(id, id1, id2);
    }
    public int getIdProfessor() {
        return getId1();
    }

    public int getIdMateriaSemestre() {
        return getId2();
    }
    
}
