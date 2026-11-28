/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import enums.Campus;
import enums.Estados;
import enums.Turno;
import java.time.LocalDate;
import model.bidirecional.AlunoMateriaSemestre;
import model.entidades.Aluno;
import model.universidade.Curso;
import model.universidade.Materia;
import model.universidade.MateriaSemestre;
import model.universidade.Semestre;
import principal.AppContexto;

/**
 *
 * @author leals
 */
public class AlunoController {
    AppContexto contexto;

    public AlunoController(AppContexto contexto) {
        this.contexto = contexto;
    }
    
    public void cadastrarAluno(String nome, String rg, String cpf, String telefone, String endereco, String sexo, LocalDate dataNascimento, int idCurso, Campus campus, Turno turnoPreferencial){
        contexto.getAlunoService().cadastrarAluno(nome, rg, cpf, telefone, endereco, sexo, dataNascimento, idCurso, campus, turnoPreferencial);
    }
    public void alterarAluno(int idAluno,String nome, String rg, String cpf, String telefone, String endereco, String sexo, LocalDate dataNascimento, Campus campus, Turno turnoPreferencial, Estados estado){
        contexto.getAlunoService().alterar(idAluno, nome, rg, cpf, telefone, endereco, sexo, dataNascimento, campus, turnoPreferencial, estado);
    }
    public Aluno[] listarTodosAlunos(){
        return contexto.getAlunoService().listarTodas();
    }
    
    public int quantidadeAlunosAtivos(){
        return contexto.getAlunoService().quantidadeAlunosAtivos();
    }
    public int quantidadeAlunosInativos(){
        return contexto.getAlunoService().quantidadeAlunosInativos();
    }
    
    public int quantidadeAlunosTodos(){
        return contexto.getAlunoService().quantidadeAlunosTodos();
    }
    
    public double porcentagemAlunosAtivos(){
        double valor = ((double) contexto.getAlunoService().quantidadeAlunosAtivos()*100) / contexto.getAlunoService().quantidadeAlunosTodos();

        return Math.round((valor * 10) / 10);
    }
    public double porcentagemAlunosInativos(){
        double valor = ((double) contexto.getAlunoService().quantidadeAlunosInativos()*100) / contexto.getAlunoService().quantidadeAlunosTodos();

        return Math.round((valor * 10) / 10);
    }
    public int quantidadeAlunosConcluentes(){
        return contexto.getAlunoService().quantidadeAlunosFormados();
    }
    public double porcentagemAlunosConcluentes(){
        double valor = ((double) contexto.getAlunoService().quantidadeAlunosFormados() * 100) / contexto.getAlunoService().quantidadeAlunosTodos();
        return Math.round((valor * 10) / 10);
    }
    public int quantidadeMateriaAlunoSemestre(int idAluno){
        Semestre semestreAtual = contexto.getSemestreService().pegarSemestreAtivo();
        return contexto.getAlunoService().buscarHistoricoSemestreAluno(idAluno, semestreAtual.getID()).length;
    }
    public int quantidadeMateriasCursadosAluno(int idAluno){
       
        return contexto.getAlunoService().listarHistoricosAluno(idAluno).length;
    }
    public int alunoCargaHorariaAtual(int idAluno){
        Semestre semestreAtual = contexto.getSemestreService().pegarSemestreAtivo();
        AlunoMateriaSemestre[] ams = contexto.getAlunoService().buscarHistoricoSemestreAluno(idAluno, semestreAtual.getID());
        int cargaHorariaTotal = 0;
        for (AlunoMateriaSemestre am : ams) {
            if(am == null){
                continue;
            }
            MateriaSemestre ms = contexto.getMateriaSemestreService().buscar(am.getIdMateriaSemestre());
            if(ms == null){
                continue;
            }
            Materia materia = contexto.getMateriaService().buscar(ms.getIdMateria());
            if(materia == null){
                continue;
            }
            cargaHorariaTotal += materia.getCargaHoraria();
        }
        return cargaHorariaTotal;
    }
    
    
    public Curso buscarCursoAluno(int idCurso) {
        return contexto.getCursoService().buscar(idCurso);
    }
    public Aluno buscarAluno(int idAluno){
        return contexto.getAlunoService().buscar(idAluno);
    }            
    public void removerAluno(int idAluno){
        contexto.getAlunoService().remover(idAluno);
    }
    public Curso[] listarCursos(){
        return contexto.getCursoService().listar();
    }
    public AlunoMateriaSemestre[] listarHistoricoAluno(int idAluno){
        return contexto.getAlunoService().listarHistoricosAluno(idAluno);
    }
    
    public MateriaSemestre buscarTurma(int idTurma){
        return contexto.getMateriaSemestreService().buscar(idTurma);
    }
    public Materia buscarMateria(int idMateria){
        return contexto.getMateriaService().buscar(idMateria);
    }
    public Semestre buscarSemestre(int idSemestre){
        return contexto.getSemestreService().buscar(idSemestre);
    }
    public float notaMedia(int idAluno){
        return contexto.getAlunoService().notaMediaHistorico(idAluno);
    }
}
