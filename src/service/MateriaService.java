package service;

import enums.Estados;
import enums.Situacao;
import java.time.LocalDate;
import model.bidirecional.AlunoMateriaSemestre;
import model.bidirecional.CursoMateria;
import model.universidade.Curso;
import model.universidade.Materia;
import model.universidade.MateriaSemestre;
import repository.BancoDados;

public class MateriaService extends EntidadeService<Materia> {
    private CursoMateriaService cursoMateriaService;

    public MateriaService(BancoDados bancoDados) {
        super(bancoDados);
        this.cursoMateriaService = new CursoMateriaService(bancoDados);
    }

    public Materia cadastrarMateria(String nome){
        Materia novaMateria = new Materia(bancoDados.gerarIdMateria(), nome);
        bancoDados.getTabelaMateria().adicionar(novaMateria);
        return novaMateria;
    }
    
    public Materia cadastrarMateria(String nome, String codigo, String descricao, int cargaHoraria, int semestreIdeal, Integer idPreRequisito, int[] idCursos){
        if(nome != null && nome.trim().isEmpty()){
            throw new IllegalArgumentException("Preencher o nome é obrigatorio");
        }
        if(cargaHoraria <= 0){
            throw new IllegalArgumentException("A carga horária não pode ser 0");
        }
        if(semestreIdeal <= 0 ){
            throw new IllegalArgumentException("Semestre ideal não pode ser 0");
        }
        
        Materia novaMateria = new Materia(bancoDados.gerarIdMateria(), nome, cargaHoraria, semestreIdeal);
        bancoDados.getTabelaMateria().adicionar(novaMateria);
        novaMateria.setDescricao(descricao);
        novaMateria.setCodigo(codigo);
        if(idPreRequisito != null){
            novaMateria.setIdPreRequisitoMateria(idPreRequisito);
        }
        for (int idCurso : idCursos) {
            if(bancoDados.getTabelaMateria().buscarPorID(idCurso) == null){
                continue;
            }
            cursoMateriaService.associar(idCurso, novaMateria.getID());
        }
        
        novaMateria.setDataCriacao(LocalDate.now());
        return novaMateria;
    }

    @Override
    public Materia[] listar(){
        return bancoDados.getTabelaMateria().listar();
    }
    public Materia[] listarTodas(){
        return bancoDados.getTabelaMateria().listarTodos();
    }
    @Override
    public Materia buscar(int idMateria){
        return bancoDados.getTabelaMateria().buscarPorID(idMateria);
    }

    @Override
    public void remover(int idMateria){
        Materia materiaRemover = bancoDados.getTabelaMateria().buscarPorID(idMateria);

        if(materiaRemover == null){
            throw new IllegalArgumentException("Materia não existe");
        }
        MateriaSemestre[] turmaComMateria = bancoDados.getTabelaMateriaSemestre().listar();
        for (MateriaSemestre turma : turmaComMateria) {
            if(turma == null){
                continue;
            }
            if(turma.getEstado() == Estados.INATIVO){
                continue;
            }
            
            if(turma.getIdMateria() == materiaRemover.getID()){
                throw  new IllegalArgumentException("Não é possivel remover matéria, pois existe turma cadastrada com essa materia, remova ela ou finalize semestre");
            }
        }
        
        CursoMateria[] materiasRemover = bancoDados.getTabelaCursoMateria().buscarCursosPelaMateria(materiaRemover.getID());

        for (CursoMateria registro : materiasRemover) {
            if(registro == null){
                continue;
            }
            bancoDados.getTabelaCursoMateria().remover(registro);
        }
        
        Materia[] materiasAtuais = listar();
        
        for (Materia materiaAtual : materiasAtuais) {
            if(materiaAtual == null){
                continue;
            }
            if(materiaAtual.getIdPreRequisitoMateria() == null){
                continue;
            }
            if(materiaAtual.getIdPreRequisitoMateria() != materiaRemover.getID()){
                continue;
            }
            
            materiaAtual.setIdPreRequisitoMateria(null);
            
        }
        
        bancoDados.getTabelaMateria().deletar(idMateria);
    }

    public Curso[] listarCursoDaMateria(int idMateria){
        return cursoMateriaService.listarCursoDaMateria(idMateria);
    }

    public Curso[] listarCursoDaMateriaTodos(int idMateria){
        return cursoMateriaService.listarCursoDaMateriaTodos(idMateria);
    }

    public void alterarMateria(int idMateria, String nome, String codigo, String descricao, int cargaHoraria, int semestreIdeal, Integer preRequisito, Estados estado, int[] idCursos){
        Materia materia = bancoDados.getTabelaMateria().buscarPorID(idMateria);
        
       if(nome != null && nome.trim().isEmpty()){
            throw new IllegalArgumentException("Preencher o nome é obrigatorio");
        }
        if(cargaHoraria <= 0){
            throw new IllegalArgumentException("A carga horária não pode ser 0");
        }
        if(semestreIdeal <= 0 ){
            throw new IllegalArgumentException("Semestre ideal não pode ser 0");
        }
        
        materia.setNome(nome);
        materia.setCodigo(codigo);
        materia.setDescricao(descricao);
        materia.setCargaHoraria(cargaHoraria);
        materia.setSemestreIdeal(semestreIdeal);
        materia.setIdPreRequisitoMateria(preRequisito);
        materia.setDateAlteracao(LocalDate.now());
        
        Curso[] cursoAntigos = listarCursoDaMateria(idMateria);
        for (int idCursoNovo : idCursos) {
            boolean existe = false;
            
            for (Curso cursoAntigo : cursoAntigos) {
                if(cursoAntigo.getID() == idCursoNovo){
                    existe = true;
                    break;
                }
            }
            
            if(!existe){
                cursoMateriaService.associar(idCursoNovo, idMateria);
            }
        }
        
        for (Curso cursoAntigo : cursoAntigos) {
            boolean aindaExiste = false;
            for (int idCursoNovo : idCursos) {
                if(cursoAntigo.getID() == idCursoNovo){
                    aindaExiste = true;
                    break;
                }
            }
            
            if(!aindaExiste){
                cursoMateriaService.desassociar(cursoAntigo.getID(), idMateria);
            }
        }
        if(estado == Estados.ATIVO){
            materia.setEstado(estado);
        } else{
            remover(materia.getID());
        }
    }
    public void alterarMateriaCurso(int idMateria, int idCursoAntigo, int idCursoNovo){
        CursoMateria cursoMateriaRemovido = bancoDados.getTabelaCursoMateria().buscar(idCursoAntigo, idMateria);
        bancoDados.getTabelaCursoMateria().remover(cursoMateriaRemovido);

        bancoDados.getTabelaCursoMateria().adicionar(new CursoMateria(bancoDados.gerarIdCursoMateria(), idCursoNovo, idMateria));
    }



    public void alterarNome(int idMateria, String nome){
        Materia materia = bancoDados.getTabelaMateria().buscarPorID(idMateria);


        materia.setNome(nome);
    }


    public boolean existeMateria(){
        if(bancoDados.getTabelaMateria().listar().length > 0){
            return true;
        } else{
            return false;
        }
    }
    
    public int quantidadeMateriaAtivas(){
        return bancoDados.getTabelaMateria().quantidadeAtivos();
    }
    public int quantidadeMateriaInativas(){
        return bancoDados.getTabelaMateria().quantidadeInativos();
    }
    
    public int quantidadeMateriaTotal(){
        return bancoDados.getTabelaMateria().quantidadeTotal();
    }
    public int quantidadeTotalDeTurmaHistoria(){
        return bancoDados.getTabelaMateriaSemestre().listar().length;
    }
    public int quantidadeTurmaDasMaterias(int idMateria){
        MateriaSemestre[] turmas = bancoDados.getTabelaMateriaSemestre().listarTodos();
        int quantidade = 0;
        for (MateriaSemestre turma : turmas) {
            if(turma == null){
                continue;
            }
            if(turma.getIdMateria() == idMateria){
                quantidade++;
            }
        }
        return quantidade;
    }
    
    public int quantidadeAlunosSituacao(int idMateria, Situacao situacao){
        MateriaSemestre[] turmas = bancoDados.getTabelaMateriaSemestre().listarTodos();
        int quantidade = 0;
        for (MateriaSemestre turma : turmas) {
            if(turma == null){
                continue;
            }
            if(turma.getIdMateria() != idMateria){
                continue;
            }
            AlunoMateriaSemestre[] historicosAlunos = bancoDados.getTabelaAlunoMateriaSemestre().buscarAlunoPelaMateriaSemestreTodos(turma.getID());
            for (AlunoMateriaSemestre historicoAluno : historicosAlunos) {
                if(historicoAluno == null){
                    continue;
                }
                if(historicoAluno.getSituacao() == situacao){
                    quantidade++;
                }
            }
        }
        return quantidade;
    }
    public int quantidadeAlunosTotalMateria(int idMateria){
        MateriaSemestre[] turmas = bancoDados.getTabelaMateriaSemestre().listarTodos();
        int quantidade = 0;
        for (MateriaSemestre turma : turmas) {
            if(turma == null){
                continue;
            }
            AlunoMateriaSemestre[] historicosAlunos = bancoDados.getTabelaAlunoMateriaSemestre().buscarAlunoPelaMateriaSemestreTodos(turma.getID());
            for (AlunoMateriaSemestre historicoAluno : historicosAlunos) {
                if(historicoAluno == null){
                    continue;
                }
                quantidade++;
            }
        }
        return quantidade;
    }
    public Materia buscarMateriaPreRequisito(Integer idPreRequisito){
        if(idPreRequisito != null){
            return bancoDados.getTabelaMateria().buscarPorID(idPreRequisito);
        } else{
            return null;
        }
    }
    
    public Curso buscarCursoDaMateria(int idMateria, int idCurso){
         CursoMateria cursoMateria = cursoMateriaService.buscar(idCurso, idMateria);
        if (cursoMateria == null) {
            return null;
        } else {
            return bancoDados.getTabelaCurso().buscarPorID(cursoMateria.getIdCurso());

        }
    }
    
}
