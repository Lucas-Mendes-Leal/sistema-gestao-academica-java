package repository;

import model.bidirecional.ProfessorMateriaSemestre;

public class ProfessorMateriaSemesteRepository extends RelacionamentoRepository<ProfessorMateriaSemestre> {

    protected ProfessorMateriaSemesteRepository() {
        super(ProfessorMateriaSemestre.class);
    }

    /**
     *busca todos os ID de turmas/materia semestre pelo id do professor, se o registro estiver no estado ativo;
     * @param idProfessor
     * @return
     */
    public ProfessorMateriaSemestre[] buscarMateriaSemestrePeloProfessor(int idProfessor){
        return super.buscarID2_pelo_ID1(idProfessor);
    }

    /**
     * busca todos os ID de turmas/materia semestre pelo id do professor, independente do estado;
     * @param idProfessor
     * @return
     */
    public ProfessorMateriaSemestre[] buscarMateriaSemestrePeloProfessorTodos(int idProfessor){
        return super.buscarID2_pelo_ID1_Todos(idProfessor);
    }

    /**
     * busca todos os ID do professores pelo id de turma/materia semestre, se o registro estiver no estado ativo;
     * @param idMateriaSemestre
     * @return
     */
    public ProfessorMateriaSemestre[] buscarProfessorPelaMateriaSemestre(int idMateriaSemestre){
        return super.buscarID1_pelo_ID2(idMateriaSemestre);
    }

    /**
     * busca todos os ID do professores pelo id de turma/materia semestre, independente do estado;
     * @param idMateriaSemestre
     * @return
     */
    public ProfessorMateriaSemestre[] buscarProfessorPelaMateriaSemestreTodos(int idMateriaSemestre){
        return super.buscarID1_pelo_ID2_Todos(idMateriaSemestre);
    }
}
