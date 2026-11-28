package service;

import enums.Estados;
import enums.Titulacao;
import java.time.LocalDate;
import java.util.Arrays;
import model.bidirecional.AlunoMateriaSemestre;
import model.bidirecional.ProfessorMateriaSemestre;

import model.entidades.Professor;
import model.universidade.Curso;
import model.universidade.Materia;
import model.universidade.MateriaSemestre;
import model.universidade.Semestre;
import repository.BancoDados;
import utils.RedimensionarArray;

public class ProfessorService extends EntidadeService<Professor> {

    public ProfessorService(BancoDados bancoDados) {
        super(bancoDados);
    }

    public void cadastroProfessor(String nome, String formacao, LocalDate dataContratacao){
        Professor professor = new Professor(bancoDados.gerarIdProfessor(), nome, formacao, dataContratacao);
        bancoDados.getTabelaProfessor().adicionar(professor);
    }
    
    public void cadastroProfessor(String nome, String email, String cpf, String telefone, String formacao,Titulacao titulacao, LocalDate dataNascimento, LocalDate dataAdmissao, String sobreProfessor){
        if(nome != null && nome.trim().isEmpty()){
            throw new IllegalArgumentException("É obrigatorio preencher o nome");
        }
        
        if(email != null && nome.trim().isEmpty()){
            throw new IllegalArgumentException("É obrigatorio preencher o email");
        }
        if(cpf != null && cpf.trim().isEmpty()){
            throw new IllegalArgumentException("É obrigatorio preencher o cpf");
        }
        if(telefone != null && telefone.trim().isEmpty()){
            throw new IllegalArgumentException("É obrigatorio preencher o telefone");
        }
        if(formacao != null && formacao.trim().isEmpty()){
            throw new IllegalArgumentException("É obrigatorio preencher o formação");
        }
        if(titulacao == null){
            throw new IllegalArgumentException("É obrigatorio selecionar uma titulação");
        }
        if(dataNascimento.isBefore(LocalDate.parse("1800-01-01"))){
            throw new IllegalArgumentException("Não pode ser tão velho né!!");
        }
        if(dataAdmissao.isBefore(LocalDate.parse("1970-01-01"))){
            throw new IllegalArgumentException("Não existia sequer essa instituição na epoca, mude a data de admissão (1970 em diante)");
        }
        Professor professor = new Professor(bancoDados.gerarIdProfessor(), nome, email, formacao, titulacao, cpf, telefone, dataNascimento, dataAdmissao);
        bancoDados.getTabelaProfessor().adicionar(professor);
        
        professor.setSobreMim(sobreProfessor);
        
    }

    @Override
    public Professor[] listar() {
        return bancoDados.getTabelaProfessor().listar();
    }

    public Professor[] listarTodos(){
        return bancoDados.getTabelaProfessor().listarTodos();
    }
    
    public Professor[] listarInativos(){
        return bancoDados.getTabelaProfessor().listarInativo();
    }
    @Override
    public Professor buscar(int id) {
        return bancoDados.getTabelaProfessor().buscarPorID(id);
    }

    @Override
    public void remover(int id) {
        Professor professorSelecionado = bancoDados.getTabelaProfessor().buscarPorID(id);
        
        ProfessorMateriaSemestre[] pms = bancoDados.getTabelaProfessorMateriaSemeste().buscarMateriaSemestrePeloProfessor(professorSelecionado.getID());
        for (ProfessorMateriaSemestre pm : pms) {
            if(pm == null){
                continue;
            }
            
            MateriaSemestre turmaAtribuidaProfessor = bancoDados.getTabelaMateriaSemestre().buscarPorID(pm.getIdMateriaSemestre());
            if(turmaAtribuidaProfessor == null){
                continue;
            }
            
            Semestre semestreDaTurma = bancoDados.getTabelaSemestre().buscarPorID(turmaAtribuidaProfessor.getIdSemestre());
            
            if(semestreDaTurma.isEncerrado()){
                continue;
            }
            
            bancoDados.getTabelaProfessorMateriaSemeste().removerDefinitivo(pm);
            
        }
        
        Curso[] cursosSistema = bancoDados.getTabelaCurso().listarTodos();
        
        for (Curso curso : cursosSistema) {
            if(curso == null){
                continue;
            }
            if(curso.getIdCoordenador() == null){
                continue;
            }
            if(curso.getIdCoordenador() != professorSelecionado.getID()){
                continue;
            } else{
                curso.setIdCoordenador(null);
            }
        }
        
        professorSelecionado.setDataDemissao(LocalDate.now());
        bancoDados.getTabelaProfessor().deletar(id);
    }
    public void alterarProfessor(int idProfessor, String nome, String email, String cpf, String telefone, String formacao,Titulacao titulacao, LocalDate dataNascimento, LocalDate dataAdmissao, String sobreProfessor, LocalDate dataDemissao, Estados estado){
        Professor professor = bancoDados.getTabelaProfessor().buscarPorID(idProfessor);
        if(nome != null && nome.trim().isEmpty()){
            throw new IllegalArgumentException("É obrigatorio preencher o nome");
        }
        
        if(email != null && nome.trim().isEmpty()){
            throw new IllegalArgumentException("É obrigatorio preencher o email");
        }
        if(cpf != null && cpf.trim().isEmpty()){
            throw new IllegalArgumentException("É obrigatorio preencher o cpf");
        }
        if(telefone != null && telefone.trim().isEmpty()){
            throw new IllegalArgumentException("É obrigatorio preencher o telefone");
        }
        if(formacao != null && formacao.trim().isEmpty()){
            throw new IllegalArgumentException("É obrigatorio preencher o formação");
        }
        if(titulacao == null){
            throw new IllegalArgumentException("É obrigatorio selecionar uma titulação");
        }
        if(dataNascimento.isBefore(LocalDate.parse("1800-01-01"))){
            throw new IllegalArgumentException("Não pode ser tão velho né!!");
        }
        if(dataAdmissao.isBefore(LocalDate.parse("1970-01-01"))){
            throw new IllegalArgumentException("Não existia sequer essa instituição na epoca, mude a data de admissão (1970 em diante)");
        }
        
        professor.setNome(nome);
        professor.setDataDemissao(dataDemissao);
        professor.setDataNascimento(dataNascimento);
        professor.setCpf(cpf);
        professor.setEmail(email);
        professor.setEstado(estado);
        professor.setFormacao(formacao);
        professor.setTitulacao(titulacao);
        professor.setSobreMim(sobreProfessor);
        professor.setTelefone(telefone);
        
        if(estado == Estados.ATIVO){
            professor.setEstado(estado);
            professor.setDataDemissao(null);
        } else{
            remover(idProfessor);
        }
    }
    public void alterarNome(int idProfessor, String novoNome){
        Professor professor = bancoDados.getTabelaProfessor().buscarPorID(idProfessor);
        professor.setNome(novoNome);
    }

    public void alterarFormacao(int idProfessor, String novaFormacao){
        Professor professor = bancoDados.getTabelaProfessor().buscarPorID(idProfessor);
        professor.setFormacao(novaFormacao);
    }

    public boolean existeProfessor(){
        if(bancoDados.getTabelaProfessor().listar().length > 0){
            return true;
        }
        return false;
    }
    
    public int quantidadeProfessorAtivos(){
        return bancoDados.getTabelaProfessor().quantidadeAtivos();
    }
    public int quantidadeProfessorInativos(){
        return bancoDados.getTabelaProfessor().quantidadeInativos();
    }
    public int quantidadeProfessorTotal(){
        return bancoDados.getTabelaProfessor().quantidadeTotal();
    }
    public int quantidadeMateriaProfessor(int idProfessor){

        int quantidade = 0;

        int[] idsMaterias = new int[1];

        ProfessorMateriaSemestre[] turmaProfessor =
                bancoDados
                .getTabelaProfessorMateriaSemeste()
                .buscarMateriaSemestrePeloProfessor(idProfessor);


        for(ProfessorMateriaSemestre pms : turmaProfessor){
            if(pms == null){
                continue;
            }
            MateriaSemestre turma =
                    bancoDados
                    .getTabelaMateriaSemestre()
                    .buscarPorID(
                            pms.getIdMateriaSemestre());

            if(turma == null){
                continue;
            }
            if(turma.getEstado() == Estados.INATIVO){
                continue;
            }
            int idMateria = turma.getIdMateria();

            boolean achou = false;

            for(int i=0;i<quantidade;i++){

                if(idsMaterias[i] == idMateria){

                    achou = true;
                    break;

                }

            }


            if(!achou){

                if(quantidade >= idsMaterias.length){

                    idsMaterias = RedimensionarArray.aumentarArrayInt(idsMaterias);

                }

                idsMaterias[quantidade] = idMateria;

                quantidade++;

            }

        }

        return quantidade;

    }
    
    public int quantidadeTurmaProfessor(int idProfessor){
        int quantidade = 0;
        ProfessorMateriaSemestre[] pms = bancoDados.getTabelaProfessorMateriaSemeste().buscarMateriaSemestrePeloProfessor(idProfessor);
        for (ProfessorMateriaSemestre pm : pms) {
            if(pm == null){
                continue;
            }
            if(pm.getEstado() == Estados.INATIVO){
                continue;
            }
            quantidade++;
        }
        return quantidade;
    }
    public int quantidadeAlunosProfessor(int idProfessor){
        int quantidade = 0;
        ProfessorMateriaSemestre[] pms = bancoDados.getTabelaProfessorMateriaSemeste().buscarMateriaSemestrePeloProfessor(idProfessor);
        for (ProfessorMateriaSemestre pm : pms) {
            if(pm == null){
                continue;
            }
            if(pm.getEstado() == Estados.INATIVO){
                continue;
            }
            
            AlunoMateriaSemestre[] ams = bancoDados.getTabelaAlunoMateriaSemestre().buscarAlunoPelaMateriaSemestre(pm.getIdMateriaSemestre());
            for (AlunoMateriaSemestre am : ams) {
                if(am == null){
                    continue;
                }
                if(am.getEstado() == Estados.INATIVO){
                    continue;
                }
                quantidade++;
            }
        }
        return quantidade;
    }
    
    public MateriaSemestre[] listarTurmaDoProfessorAtuais(int idProfessor){
        ProfessorMateriaSemestre[] turmaProfessor = bancoDados.getTabelaProfessorMateriaSemeste().buscarMateriaSemestrePeloProfessor(idProfessor);
        MateriaSemestre[] turmasAtuais = new MateriaSemestre[1];
        int tamanho = 0;
        for (ProfessorMateriaSemestre pms : turmaProfessor) {
            if(pms == null){
                continue;
            }
            MateriaSemestre turma = bancoDados.getTabelaMateriaSemestre().buscarPorID(pms.getIdMateriaSemestre());
            if(turma.getEstado() == Estados.INATIVO){
                continue;
            }
            if(tamanho >= turmasAtuais.length){
                turmasAtuais = RedimensionarArray.aumentarArray(turmasAtuais);
            }
            
            turmasAtuais[tamanho] = turma;
            tamanho++;
        }
        
        return Arrays.copyOf(turmasAtuais, tamanho);
    }
    
    public int quantidadeTurmaMinistradas(){
        int quantidade = 0;
        Semestre[] semestreAtual = bancoDados.getTabelaSemestre().listar();
        for (Semestre semestre : semestreAtual) {
            if(semestre == null){
                continue;
            }
            MateriaSemestre[] ms = bancoDados.getTabelaMateriaSemestre().listar();
            for (MateriaSemestre m : ms) {
                if(m == null){
                    continue;
                }
                
                ProfessorMateriaSemestre[] pms = bancoDados.getTabelaProfessorMateriaSemeste().buscarProfessorPelaMateriaSemestre(m.getIdMateria());
                for (ProfessorMateriaSemestre pm : pms) {
                    quantidade++;
                }
            }
            
        }
        return quantidade;
    }
    
}
