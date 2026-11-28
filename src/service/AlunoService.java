package service;

import enums.Campus;
import enums.Estados;
import enums.Turno;
import java.time.LocalDate;
import java.util.Arrays;
import model.Entidade;
import model.bidirecional.AlunoMateriaSemestre;
import model.entidades.Aluno;
import model.universidade.Curso;
import model.universidade.MateriaSemestre;
import repository.BancoDados;
import utils.RedimensionarArray;

public class AlunoService  extends EntidadeService<Aluno>{
    private AlunoMateriaSemestreService alunoMateriaSemestreService;
    public AlunoService(BancoDados bancoDados) {
        super(bancoDados);
        this.alunoMateriaSemestreService =  new AlunoMateriaSemestreService(bancoDados);
    }
    public void cadastrarAluno(String nome, Campus campus, int idCurso){
        Aluno novoAluno = new Aluno(bancoDados.gerarIdAluno(), nome, campus, idCurso);
        bancoDados.getTabelaAluno().adicionar(novoAluno);
    }
    
    public void cadastrarAluno(String nome, String rg, String cpf, String telefone, String endereco, String sexo, LocalDate dataNascimento, int idCurso, Campus campus, Turno turnoPreferencial){
        if(nome != null && nome.trim().isEmpty()){
            throw new IllegalArgumentException("É obrigatorio preencher nome");
        }
        if(rg != null && rg.trim().isEmpty()){
            throw new IllegalArgumentException("É obrigatorio preencher RG");
        }
        if(cpf != null && cpf.trim().isEmpty()){
            throw new IllegalArgumentException("É obrigatorio preencher CPF");
        }
        if(telefone != null && telefone.trim().isEmpty()){
            throw new IllegalArgumentException("É obrigatorio preencher Telefone");
        }
        if(endereco != null && endereco.trim().isEmpty()){
            throw new IllegalArgumentException("É obrigatorio preencher Endereco");
        }
        if(sexo != null && sexo.trim().isEmpty()){
            throw new IllegalArgumentException("É obrigatorio preencher Sexo");
        }
        if(dataNascimento.isBefore(LocalDate.parse("1900-01-01"))){
            throw new IllegalArgumentException("Não pode ser tão velho");
        }
        if(campus == null){
            throw new IllegalArgumentException("É obrigatorio escolher um Campus");
        }
        if(campus == null){
            throw new IllegalArgumentException("É obrigatorio escolher um Turno de preferência");
        }
        
        Curso curso = bancoDados.getTabelaCurso().buscarPorID(idCurso);
        
        if(curso == null){
            throw new IllegalArgumentException("É obrigatorio escolher um um curso");
        }
        
        Aluno novoAluno = new Aluno(bancoDados.gerarIdAluno(), nome, rg, cpf, telefone, endereco, sexo, dataNascimento, idCurso, campus, turnoPreferencial);
        bancoDados.getTabelaAluno().adicionar(novoAluno);
        
    }
    @Override
    public Aluno[] listar() {
        return bancoDados.getTabelaAluno().listar();
    }
    
    public Aluno[] listarInativas(){
        return bancoDados.getTabelaAluno().listarInativo();
    }

    public Aluno[] listarTodas(){
        return bancoDados.getTabelaAluno().listarTodos();
    }
    
    @Override
    public Aluno buscar(int id) {
        return bancoDados.getTabelaAluno().buscarPorID(id);
    }

    @Override
    public void remover(int id) {
        Aluno alunoSelecionado = bancoDados.getTabelaAluno().buscarPorID(id);
        
        if(alunoSelecionado == null){
            throw new IllegalArgumentException("Aluno não existe");
        }
        AlunoMateriaSemestre[] historicoAluno = bancoDados.getTabelaAlunoMateriaSemestre().buscarMateriaSemestrePeloAluno(alunoSelecionado.getID());
        
        for (AlunoMateriaSemestre ams : historicoAluno) {
            if(ams == null){
                continue;
            }
            MateriaSemestre turma = bancoDados.getTabelaMateriaSemestre().buscarPorID(ams.getIdMateriaSemestre());
            
            if(turma.getEstado() ==  Estados.INATIVO){
                continue;
            } 
            
            bancoDados.getTabelaAlunoMateriaSemestre().removerDefinitivo(ams);
            
        }
        bancoDados.getTabelaAluno().deletar(id);
    }
    public void alterar(int idAluno, String nome, String rg, String cpf, String telefone, String endereco, String sexo, LocalDate dataNascimento, Campus campus, Turno turnoPreferencial, Estados estado){
        Aluno aluno = bancoDados.getTabelaAluno().buscarPorID(idAluno);
        if(nome != null && nome.trim().isEmpty()){
            throw new IllegalArgumentException("É obrigatorio preencher nome");
        }
        if(rg != null && rg.trim().isEmpty()){
            throw new IllegalArgumentException("É obrigatorio preencher RG");
        }
        if(cpf != null && cpf.trim().isEmpty()){
            throw new IllegalArgumentException("É obrigatorio preencher CPF");
        }
        if(telefone != null && telefone.trim().isEmpty()){
            throw new IllegalArgumentException("É obrigatorio preencher Telefone");
        }
        if(endereco != null && endereco.trim().isEmpty()){
            throw new IllegalArgumentException("É obrigatorio preencher Endereco");
        }
        if(sexo != null && sexo.trim().isEmpty()){
            throw new IllegalArgumentException("É obrigatorio preencher Sexo");
        }
        if(dataNascimento.isBefore(LocalDate.parse("1900-01-01"))){
            throw new IllegalArgumentException("Não pode ser tão velho");
        }
        if(campus == null){
            throw new IllegalArgumentException("É obrigatorio escolher um Campus");
        }
        if(campus == null){
            throw new IllegalArgumentException("É obrigatorio escolher um Turno de preferência");
        }
        
        aluno.setNome(nome);
        aluno.setCpf(cpf);
        aluno.setDataNascimento(dataNascimento);
        aluno.setRg(rg);
        aluno.setEndereco(endereco);
        aluno.setTelefone(telefone);
        aluno.setSexo(sexo);
        aluno.setCampus(campus);
        aluno.setTurnoPreferencia(turnoPreferencial);
        if(estado == Estados.ATIVO){
            aluno.setEstado(estado);
        } else{
            remover(idAluno);
        }
        
        
    }
    public void alterarNome(int idAluno, String novoNome){
        Aluno aluno = bancoDados.getTabelaAluno().buscarPorID(idAluno);

        if(aluno != null){
            aluno.setNome(novoNome);
        }
    }

    public void alterarCampus(int idAluno, int idCampus){
        Aluno aluno = bancoDados.getTabelaAluno().buscarPorID(idAluno);
        Campus campus = Campus.buscarID(idCampus);
        if(aluno != null && campus != null){
            aluno.setCampus(campus);
        }

    }

    public void alterarCurso(int idAluno, int idNovoCurso){
        Aluno aluno = bancoDados.getTabelaAluno().buscarPorID(idAluno);
        Curso curso = bancoDados.getTabelaCurso().buscarPorID(idNovoCurso);

        if(curso != null && aluno != null){
            aluno.setIdCurso(curso.getID());
        }

    }
    public boolean existeAluno(){
        if(bancoDados.getTabelaAluno().listar().length > 0){
            return true;
        } else{
            return false;
        }
    }
    public int quantidadeAlunosAtivos(){
        return bancoDados.getTabelaAluno().quantidadeAtivos();
    }
    public int quantidadeAlunosInativos(){
        return bancoDados.getTabelaAluno().quantidadeInativos();
    }
    public int quantidadeAlunosTodos(){
        return bancoDados.getTabelaAluno().quantidadeTotal();
    }
    
    public int quantidadeAlunosFormados(){
        int quantidade = 0;
        for (Aluno aluno : bancoDados.getTabelaAluno().listarTodos()) {
            if(aluno.isFormado() == true){
                quantidade++;
            }
        }
        return quantidade;
    }

    public AlunoMateriaSemestre[] listarHistoricosAluno(int idAluno){
        return bancoDados.getTabelaAlunoMateriaSemestre().buscarMateriaSemestrePeloAlunoTodos(idAluno);
    }
    
    public AlunoMateriaSemestre buscarHitoricoMateriaAluno(int idAluno, int idMateriaSemestre) {
        return bancoDados.getTabelaAlunoMateriaSemestre().buscarTodos(idAluno, idMateriaSemestre);
    }
    
    public AlunoMateriaSemestre[] buscarHistoricoSemestreAluno(int idAluno, int idSemestre){
        AlunoMateriaSemestre[] historicoAluno = new AlunoMateriaSemestre[1];
        int quantidade = 0;
        for (AlunoMateriaSemestre ams : bancoDados.getTabelaAlunoMateriaSemestre().buscarMateriaSemestrePeloAluno(idAluno)) {
            if(ams == null){
                continue;
            }
            MateriaSemestre ms = bancoDados.getTabelaMateriaSemestre().buscarPorID(ams.getIdMateriaSemestre());
            if(ms.getIdSemestre() != idSemestre){
                continue;
            }
            
            if(quantidade  >= historicoAluno.length){
                historicoAluno = RedimensionarArray.aumentarArray(historicoAluno);
            }
            
            historicoAluno[quantidade] = ams;
            quantidade++;
        }
        return Arrays.copyOf(historicoAluno, quantidade);
    }
    public float notaMediaHistorico(int idAluno){
        float notas = 0;
        int quantidade = 0;
        for (AlunoMateriaSemestre ams : bancoDados.getTabelaAlunoMateriaSemestre().buscarMateriaSemestrePeloAluno(idAluno)) {
            if(ams == null){
                continue;
            }
            notas += ams.notaFinal();
            quantidade++;
        }
        if(notas > 0){
            return notas/quantidade;
        } else{
            return 0;
        }
    }
}
