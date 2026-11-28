package service;

import enums.Estados;
import enums.SemestrePeriodo;
import enums.Situacao;
import enums.Turno;
import model.bidirecional.AlunoMateriaSemestre;
import model.bidirecional.ProfessorMateriaSemestre;
import model.entidades.Aluno;
import model.entidades.Professor;
import model.universidade.Curso;
import model.universidade.Materia;
import model.universidade.MateriaSemestre;
import model.universidade.Semestre;
import repository.BancoDados;
import utils.RedimensionarArray;

public class SemestreService extends EntidadeService<Semestre> {

    public SemestreService(BancoDados bancoDados) {
        super(bancoDados);
    }

    public void cadastrarSemestre(int ano, SemestrePeriodo periodo) {
        Semestre semestreNovo = new Semestre(bancoDados.gerarIdSemestre(), ano, periodo);
        for (Semestre semestre : bancoDados.getTabelaSemestre().listarTodos()) {
            if(semestre.getAno() == semestreNovo.getAno() && semestre.getPeriodo() == semestreNovo.getPeriodo()){
                throw new IllegalArgumentException("Não é possivel cadastrar dois semestre do mesmo ano e periodo");
            }
        }
        if (existeSemestreAtivo()) {
            semestreNovo.setEstado(Estados.INATIVO);
        } else {
            semestreNovo.setEstado(Estados.ATIVO);
        }
        bancoDados.getTabelaSemestre().adicionar(semestreNovo);
    }

    public void alterarSemestreAtual(int novoSemestreAtual) {
        Semestre semestreEncontrado = bancoDados.getTabelaSemestre().buscarPorID(novoSemestreAtual);

        if (semestreEncontrado == null) {
            throw new IllegalArgumentException("Semestre não encontrado");
        }

        for (Semestre semestre : bancoDados.getTabelaSemestre().listar()) {
            semestre.setEstado(Estados.INATIVO);
        }

        for (MateriaSemestre materiaSemestre : bancoDados.getTabelaMateriaSemestre().listar()) {
            if (materiaSemestre.getIdSemestre() == semestreEncontrado.getID()) {
                materiaSemestre.setEstado(Estados.ATIVO);
            } else {
                materiaSemestre.setEstado(Estados.INATIVO);
            }
        }

        semestreEncontrado.setEstado(Estados.ATIVO);

    }

    public boolean existeSemestreAtivo() {
        if (listar().length > 0) {
            return true;
        } else {
            return false;
        }
    }

    public Semestre pegarSemestreAtivo() {
        Semestre ativo = null;
        for (Semestre semestre : listar()) {
            ativo = semestre;
        }
        return ativo;
    }

    @Override
    public Semestre[] listar() {
        return bancoDados.getTabelaSemestre().listar();
    }

    public Semestre[] listarInativos() {
        return bancoDados.getTabelaSemestre().listarInativo();
    }

    public Semestre[] listarTodos() {
        return bancoDados.getTabelaSemestre().listarTodos();
    }

    @Override
    public Semestre buscar(int id) {
        return bancoDados.getTabelaSemestre().buscarPorID(id);
    }

    @Override
    public void remover(int id) {
        bancoDados.getTabelaSemestre().deletar(id);
    }

    public int quantidadeSemestreCadastrados() {
        return bancoDados.getTabelaSemestre().quantidadeTotal();
    }

    public int quantidadeSemestreAtivos() {
        return bancoDados.getTabelaSemestre().quantidadeAtivos();
    }

    public int quantidadeSemestreInativos() {
        return bancoDados.getTabelaSemestre().quantidadeInativos();
    }

    public int quantidadeSemestreTotal() {
        return bancoDados.getTabelaSemestre().quantidadeTotal();
    }

    public int quantidadeTurmaPeriodoSemestre(int idSemestre, Turno turno) {
        int quantidade = 0;
        for (MateriaSemestre ms : bancoDados.getTabelaMateriaSemestre().listarTodos()) {
            if (ms == null) {
                continue;
            }
            if (ms.getIdSemestre() == idSemestre && ms.getTurno() == turno) {
                quantidade++;
            }
        }
        return quantidade;
    }

    public int quantidadeMateriaPeriodoSemestre(int idSemestre, Turno turno) {
        int quantidade = 0;
        Materia[] materiasAchadas = new Materia[1];
        for (MateriaSemestre ms : bancoDados.getTabelaMateriaSemestre().listarTodos()) {
            boolean achouMateria = false;
            if (ms == null) {
                continue;
            }
            if (ms.getIdSemestre() != idSemestre) {
                continue;
            }
            if (ms.getTurno() != turno) {
                continue;
            }
            //for para ver se já achou uma turma com essa matéria
            for (Materia materiasAchada : materiasAchadas) {
                if(materiasAchada == null){
                    continue;
                }
                if (ms.getIdMateria() == materiasAchada.getID()) {
                    achouMateria = true;
                    break;
                }
            }

            //verifca se achou a materia, se não achou quer dizer que ainda não foi contabilizado
            if (achouMateria == false) {
                if (quantidade >= materiasAchadas.length) {
                    materiasAchadas = RedimensionarArray.aumentarArray(materiasAchadas);
                }
                materiasAchadas[quantidade] = bancoDados.getTabelaMateria().buscarPorID(ms.getIdMateria());
                quantidade++;
            }

        }
        return quantidade;
    }

    public int quantidadeProfessoresPeriodoSemestre(int idSemestre, Turno turno) {
        int quantidade = 0;
        Professor[] professoresAchados = new Professor[1];
        for (MateriaSemestre ms : bancoDados.getTabelaMateriaSemestre().listarTodos()) {
            if (ms == null) {
                continue;
            }
            if (ms.getIdSemestre() != idSemestre) {
                continue;
            }
            if (ms.getTurno() != turno) {
                continue;
            }
            //for para ver se já achou uma turma com essa matéria
            ProfessorMateriaSemestre[] professorMateria = bancoDados.getTabelaProfessorMateriaSemeste().buscarID1_pelo_ID2_Todos(ms.getID());
            for (ProfessorMateriaSemestre pms : professorMateria) {
                if (pms == null) {
                    continue;
                }
                int idProfessor = pms.getIdProfessor();
                boolean achouProfessor = false;

                for (int i = 0; i < quantidade; i++) {
                    if (professoresAchados[i].getID() == idProfessor) {
                        achouProfessor = true;
                        break;
                    }
                }

                if (!achouProfessor) {
                    if (quantidade >= professoresAchados.length) {
                        professoresAchados = RedimensionarArray.aumentarArray(professoresAchados);
                    }

                    professoresAchados[quantidade] = bancoDados.getTabelaProfessor().buscarPorID(idProfessor);
                    quantidade++;
                }

            }

        }
        return quantidade;
    }
    public int quantidadeAlunosPeriodoSemestre(int idSemestre, Turno turno) {
        int quantidade = 0;
        Aluno[] alunosAchados = new Aluno[1];
        for (MateriaSemestre ms : bancoDados.getTabelaMateriaSemestre().listarTodos()) {
            if (ms == null) {
                continue;
            }
            if (ms.getIdSemestre() != idSemestre) {
                continue;
            }
            if (ms.getTurno() != turno) {
                continue;
            }
            //busca todos os alunos vinculados a materia
            AlunoMateriaSemestre[] alunoMateria = bancoDados.getTabelaAlunoMateriaSemestre().buscarID1_pelo_ID2_Todos(ms.getID());
            
            //percorre os alunos vinculados a materia
            for (AlunoMateriaSemestre ams : alunoMateria) {
                if (ams == null) {
                    continue;
                }
                int idAluno = ams.getIdAluno();
                boolean achouAluno = false;

                //compara o aluno com os alunos já contabilizados
                for (int i = 0; i < quantidade; i++) {
                    if (alunosAchados[i].getID() == idAluno) {
                        achouAluno = true;
                        break;
                    }
                }

                if (!achouAluno) {
                    if (quantidade >= alunosAchados.length) {
                        alunosAchados = RedimensionarArray.aumentarArray(alunosAchados);
                    }

                    alunosAchados[quantidade] = bancoDados.getTabelaAluno().buscarPorID(idAluno);
                    quantidade++;
                }

            }

        }
        return quantidade;
    }
    private int valorSemestre(Semestre semestre){
        return semestre.getAno() * 2 + (semestre.getPeriodo() == SemestrePeriodo.INICIO_MEIO ? 0 : 1);
    }
    public Semestre proximoSemestre(int idSemestre){
       Semestre semestreAtual = buscar(idSemestre);
       
       if(semestreAtual == null){
           return null;
       }
       int valorAtual = valorSemestre(semestreAtual);
       
       Semestre proximo = null;
       int menorDiferenca = Integer.MAX_VALUE;
       
        for (Semestre semestre : bancoDados.getTabelaSemestre().listarTodos()) {
            if(semestre == null){
                continue;
            }
            
            int valorSemestre = valorSemestre(semestre);
            
            if(valorSemestre > valorAtual){
                int diferenca = valorSemestre - valorAtual;
                
                if(diferenca < menorDiferenca){
                    menorDiferenca = diferenca;
                    proximo = semestre;
                }
            }
            
        }
        
        return proximo;
    }
    
    public Semestre anteriorSemestre(int idSemestre){
        Semestre semestreAtual = buscar(idSemestre);
        
        if(semestreAtual == null){
            return null;
        }
        
        int valorAtual = valorSemestre(semestreAtual);
        
        Semestre anterior = null;
        int menorDiferenca = Integer.MAX_VALUE;
        
        for (Semestre semestre : bancoDados.getTabelaSemestre().listarTodos()) {
            if(semestre == null){
                continue;
            }
            
            int valorSemestre = valorSemestre(semestre);
            if(valorSemestre < valorAtual){
                int diferenca = valorAtual - valorSemestre;
                
                if(diferenca < menorDiferenca){
                    menorDiferenca = diferenca;
                    anterior = semestre;
                }
            }
            
        }
        return anterior;
    }
    
    public int quantidadeSemestrePlanejando(){
        int quantidade = 0;
        for (Semestre semestre : bancoDados.getTabelaSemestre().listarTodos()) {
            if(!semestre.isEncerrado() && semestre.getEstado() != Estados.ATIVO){
                quantidade++;
            }
        }
        return quantidade;
    }
    public int quantidadeSemestreEncerrados(){
        int quantidade = 0;
        for (Semestre semestre : bancoDados.getTabelaSemestre().listarTodos()) {
            if(semestre.isEncerrado()){
                quantidade++;
            }
        }
        return quantidade;
    }
    public void finalizarSemestre(int idSemestre){
        Semestre semestreEscolhido = bancoDados.getTabelaSemestre().buscarPorID(idSemestre);
        
        if(semestreEscolhido == null){
            throw new IllegalArgumentException("Esse semestre não existe");
        }
        if(semestreEscolhido.isEncerrado()){
            throw new IllegalArgumentException("Esse semestre já foi encerrado");
        }
        
        MateriaSemestre[] turmasHisotorico = bancoDados.getTabelaMateriaSemestre().listarTodos();
        
        for (MateriaSemestre turma : turmasHisotorico) {
            if(turma == null){
                continue;
            }
            if(turma.getIdSemestre() != semestreEscolhido.getID()){
                continue;
            }
            turma.setEstado(Estados.INATIVO);
            
            
            AlunoMateriaSemestre[] historicoAlunos = bancoDados.getTabelaAlunoMateriaSemestre().buscarAlunoPelaMateriaSemestre(turma.getID());
            for (AlunoMateriaSemestre historicoAluno : historicoAlunos) {
                if(historicoAluno == null){
                    continue;
                }
                if(historicoAluno.notaFinal() >= 7){
                    historicoAluno.setSituacao(Situacao.APROVADO);
                    Aluno aluno = bancoDados.getTabelaAluno().buscarPorID(historicoAluno.getIdAluno());
                    Curso cursoAluno = bancoDados.getTabelaCurso().buscarPorID(aluno.getIdCurso());
                    boolean passouSemestre = false;
                    if(aluno.getSemestreAtual() >= cursoAluno.getQuantidadeSemestres()){
                        aluno.setFormado(true);
                        aluno.setEstado(Estados.INATIVO);
                    } else{
                        aluno.setSemestreAtual(aluno.getSemestreAtual() + 1);
                    }
                    
                } else{
                    historicoAluno.setSituacao(Situacao.REPROVADO);
                }
                historicoAluno.setEstado(Estados.INATIVO);
            }
            
            ProfessorMateriaSemestre[] historicoProfessores = bancoDados.getTabelaProfessorMateriaSemeste().buscarProfessorPelaMateriaSemestre(turma.getID());
            for (ProfessorMateriaSemestre historicoProfessor : historicoProfessores) {
                if(historicoProfessor == null){
                    continue;
                }
                historicoProfessor.setEstado(Estados.INATIVO);
            }
            
            turma.setEstado(Estados.INATIVO);
        }
        
        semestreEscolhido.setEncerrado(true);
    }
    
}
