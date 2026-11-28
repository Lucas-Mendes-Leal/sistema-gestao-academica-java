package repository;

import model.bidirecional.CursoMateria;

public class CursoMateriaRepository extends RelacionamentoRepository<CursoMateria> {

    protected CursoMateriaRepository() {
        super(CursoMateria.class);
    }

    /**
     * busca todas as materia com base no idCurso e com estados ativos, no final devolve os cursoMaterias correspondente
     * @param idCurso
     * @return CursoMateria[]
     */
    public CursoMateria[] buscarMateriasPeloCurso(int idCurso){
        return buscarID2_pelo_ID1(idCurso);
    }

    /**
     * busca todos os curso com base no id da materia e com estados ativos, no final devolve os cursoMaterias correspondente
     * @param idCurso
     * @return CursoMateria[]
     */
    public CursoMateria[] buscarCursosPelaMateria(int idMateria){
        return buscarID1_pelo_ID2(idMateria);
    }



}
