/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import enums.Estados;
import enums.Titulacao;
import java.time.LocalDate;
import model.entidades.Professor;
import model.universidade.Materia;
import model.universidade.MateriaSemestre;
import model.universidade.Semestre;
import principal.AppContexto;

/**
 *
 * @author leals
 */
public class ProfessorController {
    AppContexto contexto;

    public ProfessorController(AppContexto contexto) {
        this.contexto = contexto;
    }
    public void cadastrarProfessor(String nome, String email, String cpf, String telefone, String formacao,Titulacao titulacao, LocalDate dataNascimento, LocalDate dataAdmissao, String sobreProfessor){
        contexto.getProfessorService().cadastroProfessor(nome, email, cpf, telefone, formacao, titulacao, dataNascimento, dataAdmissao, sobreProfessor);
    }
    public void alterarProfessor(int idProfessor, String nome, String email, String cpf, String telefone, String formacao,Titulacao titulacao, LocalDate dataNascimento, LocalDate dataAdmissao, String sobreProfessor, LocalDate dataDemissao, Estados estado){
        contexto.getProfessorService().alterarProfessor(idProfessor, nome, email, cpf, telefone, formacao, titulacao, dataNascimento, dataAdmissao, sobreProfessor, dataDemissao, estado);
    }
    public Professor buscarProfessor(int idProfessor){
        return contexto.getProfessorService().buscar(idProfessor);
    }
    public Professor[] listarProfessoresTodos(){
        return contexto.getProfessorService().listarTodos();
    }
    public int quantidadeProfessorTotal(){
        return contexto.getProfessorService().quantidadeProfessorTotal();
    }
    public int quantidadeProfessorAtivo(){
        return contexto.getProfessorService().quantidadeProfessorAtivos();
    }
    public int quantiadeProfessorInativo(){
        return contexto.getProfessorService().quantidadeProfessorInativos();
    }
    public double porcentagemProfessorAtivo(){
        double valor = ((double) contexto.getProfessorService().quantidadeProfessorAtivos() * 100) / contexto.getProfessorService().quantidadeProfessorTotal();
        return Math.round((valor * 10) / 10);
    }
    public double porcentagemProfssorInativo(){
        double valor = ((double) contexto.getProfessorService().quantidadeProfessorInativos()* 100) / contexto.getProfessorService().quantidadeProfessorTotal();
        return Math.round((valor * 10) / 10);
    }
    
    public void removerProfessor(int idProfessor){
        contexto.getProfessorService().remover(idProfessor);
    }
    public int professorDisciplinaAtribuidas(int idProfessor){
        return contexto.getProfessorService().quantidadeMateriaProfessor(idProfessor);
    }
    public int professorTurmasAtribuidas(int idProfessor){
        return contexto.getProfessorService().quantidadeTurmaProfessor(idProfessor);
    }
    public int professorAlunosAtribuidos(int idProfessor){
        return contexto.getProfessorService().quantidadeAlunosProfessor(idProfessor);
    }
    
    public MateriaSemestre[] listarTurmaDoProfessorAtuais(int idProfessor){
        return contexto.getProfessorService().listarTurmaDoProfessorAtuais(idProfessor);
    }
    
    public Materia buscarMateria(int idMateria){
        return contexto.getMateriaService().buscar(idMateria);
    }
    public Semestre buscarSemestre(int idSemestre){
        return contexto.getSemestreService().buscar(idSemestre);
    }
    
    public int quantidadeAlunoTurma(int idTurma){
        return contexto.getMateriaSemestreService().quantidadeAlunosMateriaSemestre(idTurma);
    }
    public int quantidadeTurmaMinistradas(){
        return contexto.getProfessorService().quantidadeTurmaMinistradas();
    }
}
