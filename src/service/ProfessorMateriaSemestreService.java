package service;

import model.bidirecional.ProfessorMateriaSemestre;
import model.bidirecional.Relacionamento;
import model.entidades.Professor;
import model.universidade.MateriaSemestre;
import repository.BancoDados;
import repository.EntidadeRepository;
import repository.RelacionamentoRepository;

public class ProfessorMateriaSemestreService extends RelacionamentoService<ProfessorMateriaSemestre, Professor, MateriaSemestre> {
    public BancoDados bancoDados;
    

    public ProfessorMateriaSemestreService(BancoDados bancoDados) {
        super(bancoDados.getTabelaProfessorMateriaSemeste(),
        bancoDados.getTabelaProfessor(),
        bancoDados.getTabelaMateriaSemestre(),
        Professor.class, 
        MateriaSemestre.class);
        this.bancoDados = bancoDados;
    }


    @Override
    public ProfessorMateriaSemestre associar(int id1, int id2) {
        ProfessorMateriaSemestre pms = bancoDados.getTabelaProfessorMateriaSemeste().adicionar(new ProfessorMateriaSemestre(bancoDados.gerarIdProfessorMateriaSemestre(), id1, id2));
        return pms;
    }

    public MateriaSemestre[] listarMateriaSemestrePeloProfessor(int idProfessor){
        return super.buscarE2PelaE1(idProfessor);
    }

    public Professor[] listarPrefessoresPelaMateriaSemestre(int idMateriaSemestre){
        return super.buscarE1PelaE2(idMateriaSemestre);
    }   

    
}
