package service;

import model.bidirecional.CursoMateria;
import model.universidade.Curso;
import model.universidade.Materia;
import repository.BancoDados;


public class CursoMateriaService extends RelacionamentoService<CursoMateria, Curso, Materia> {
    public BancoDados bancoDados;


    public CursoMateriaService(BancoDados bancoDados) {
        super(bancoDados.getTabelaCursoMateria(), bancoDados.getTabelaCurso(), bancoDados.getTabelaMateria(), Curso.class, Materia.class);
        this.bancoDados = bancoDados;
        
    }

    @Override
    public CursoMateria associar(int id1, int id2) {
        CursoMateria m = bancoDados.getTabelaCursoMateria().adicionar(new CursoMateria(bancoDados.gerarIdCursoMateria(), id1, id2));
        return m;
    }

    public CursoMateria buscar(int idCurso, int idMateria){
        return super.buscar(idCurso, idMateria);
    }
    public Materia[] listarMateriasDoCurso(int idCurso){
        return super.buscarE2PelaE1(idCurso);
    }

    public Materia[] listarMateriasDoCursoTodos(int idCurso){
        return super.buscarE2PelaE1Todos(idCurso);
    }
    public Curso[] listarCursoDaMateria(int idMateria){
        return super.buscarE1PelaE2(idMateria);
    }
    public Curso[] listarCursoDaMateriaTodos(int idCurso){
        return super.buscarE1PelaE2Todos(idCurso);
    }
}
