package model.bidirecional;

public class CursoMateria extends Relacionamento {

    
    public CursoMateria(int id, int idCurso, int idMateria) {
        super(id, idCurso, idMateria);
    }


    public int getIdCurso() {
        return getId1();
    }

    public int getIdMateria() {
        return getId2();
    }
    
}
