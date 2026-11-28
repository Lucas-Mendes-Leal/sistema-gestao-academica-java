package service;

import model.bidirecional.AlunoMateriaSemestre;
import model.entidades.Aluno;
import model.universidade.MateriaSemestre;
import repository.BancoDados;
import repository.EntidadeRepository;
import repository.RelacionamentoRepository;

public class AlunoMateriaSemestreService extends RelacionamentoService<AlunoMateriaSemestre, Aluno, MateriaSemestre> {
    public BancoDados bancoDados;

    public AlunoMateriaSemestreService(BancoDados bancoDados) {
        super(bancoDados.getTabelaAlunoMateriaSemestre(), bancoDados.getTabelaAluno(), bancoDados.getTabelaMateriaSemestre(), Aluno.class, MateriaSemestre.class);
        this.bancoDados = bancoDados;
    }

    @Override
    public AlunoMateriaSemestre associar(int id1, int id2) {
        AlunoMateriaSemestre a = bancoDados.getTabelaAlunoMateriaSemestre().adicionar(new AlunoMateriaSemestre(bancoDados.gerarIdAlunoMateriaSemestre(), id1, id2));
        return a;
    }

    public AlunoMateriaSemestre buscar(int idAluno, int idMateriaSemestre){
        return super.buscar(idAluno, idMateriaSemestre);
    }
    public AlunoMateriaSemestre buscarTodos(int idAluno, int idMateriaSemestre){
        return super.buscarTodos(idAluno, idMateriaSemestre);
    }
    
    public MateriaSemestre[] listarMateriaPeloAluno(int idAluno){
        return super.buscarE2PelaE1(idAluno);
    }
    public MateriaSemestre[] listarMateriaPeloAlunoTodos(int idAluno){
        return super.buscarE2PelaE1Todos(idAluno);
    }

    public Aluno[] listarAlunoPelaMateria(int idMateria){
        return super.buscarE1PelaE2(idMateria);
    }
    public Aluno[] listarAlunoPelaMateriaTodos(int idMateria){
        return super.buscarE1PelaE2Todos(idMateria);
    }

    
}
