package repository;

import model.bidirecional.AlunoMateriaSemestre;

public class AlunoMateriaSemestreRepository extends RelacionamentoRepository<AlunoMateriaSemestre> {

    protected AlunoMateriaSemestreRepository() {
        super(AlunoMateriaSemestre.class);
    }
    
    /**
     * busca todos os ID de turmas/materia semestre pelo id do aluno, se o registro estiver no estado ativo;
     * @param idAluno
     * @return
     */
    public AlunoMateriaSemestre[] buscarMateriaSemestrePeloAluno(int idAluno){
        return super.buscarID2_pelo_ID1(idAluno);
    }

    /**
     * busca todos os ID de turmas/materia semestre pelo id do aluno, indepedente do estado;
     * @param idAluno
     * @return
     */
    public AlunoMateriaSemestre[] buscarMateriaSemestrePeloAlunoTodos(int idAluno){
        return super.buscarID2_pelo_ID1_Todos(idAluno);
    }

    /**
     *busca todos os ID do alunos pelo id de turmas/materia semestre, se o registro estiver no estado ativo;
     * @param idMateriaSemestre
     * @return
     */
    public AlunoMateriaSemestre[] buscarAlunoPelaMateriaSemestre(int idMateriaSemestre){
        return super.buscarID1_pelo_ID2(idMateriaSemestre);
    }

    /**
     *busca todos os ID do alunos pelo id de turmas/materia semestre, indepedente do estado;
     * @param idMateriaSemestre
     * @return
     */
    public AlunoMateriaSemestre[] buscarAlunoPelaMateriaSemestreTodos(int idMateriaSemestre){
        return super.buscarID1_pelo_ID2_Todos(idMateriaSemestre);
    }
}
