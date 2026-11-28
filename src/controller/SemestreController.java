/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import enums.SemestrePeriodo;
import enums.Turno;
import model.universidade.MateriaSemestre;
import model.universidade.Semestre;
import principal.AppContexto;

/**
 *
 * @author leals
 */
public class SemestreController {

    AppContexto contexto;

    public SemestreController(AppContexto contexto) {
        this.contexto = contexto;
    }
    
    public void cadastrarSemestre(int ano, SemestrePeriodo periodo) {
        contexto.getSemestreService().cadastrarSemestre(ano, periodo);
    }
    public Semestre[] listarSemestresTodos(){
        return contexto.getSemestreService().listarTodos();
    }
    
    public MateriaSemestre[] listarTodasTurmasSemestre(int idSemestre){
        return contexto.getMateriaSemestreService().listarPeloSemestre(idSemestre);
    }
    public int quantidadeSemestreAtivos() {
        return contexto.getSemestreService().quantidadeSemestreAtivos();
    }

    public int quantidadeSemestreInativos() {
        return contexto.getSemestreService().quantidadeSemestreInativos();
    }

    public int quantidadeSemestreTodos() {
        return contexto.getSemestreService().quantidadeSemestreTotal();
    }
    public double porcentagemSemestreAtivos(){
        double valor = ((double) contexto.getSemestreService().quantidadeSemestreAtivos()* 100) / contexto.getSemestreService().quantidadeSemestreTotal();
        return Math.round((valor * 10) / 10);
    }
    
    public double porcentagemSemestreInativos(){
        double valor = ((double) contexto.getSemestreService().quantidadeSemestreInativos()* 100) / contexto.getSemestreService().quantidadeSemestreTotal();
        return Math.round((valor * 10) / 10);
    }
    public Semestre pegarSemestreAtual(){
        return contexto.getSemestreService().pegarSemestreAtivo();
    }
    
    public void definirSemestreAtual(int idSemestre){
       contexto.getSemestreService().alterarSemestreAtual(idSemestre);
    }
    public void gerarMateriasAutomaticamente(int idSemestre){
        contexto.getMateriaSemestreService().gerarMateriaSemestre2(idSemestre);
    }
    public Semestre buscarSemestre(int idSemestre){
        return contexto.getSemestreService().buscar(idSemestre);
    }
    public int quantidadeMateriaSemestrePeriodo(int idSemestre, Turno turno){
        return contexto.getSemestreService().quantidadeMateriaPeriodoSemestre(idSemestre, turno);
    }
    public int quantidadeAlunosSemestrePeriodo(int idSemestre, Turno turno){
        return contexto.getSemestreService().quantidadeAlunosPeriodoSemestre(idSemestre, turno);
    }
    public int quantidadeProfessoresSemestrePeriodo(int idSemestre, Turno turno){
        return contexto.getSemestreService().quantidadeProfessoresPeriodoSemestre(idSemestre, turno);
    }
    public int quantidadeTurmasSemestrePeriodo(int idSemestre, Turno turno){
        return contexto.getSemestreService().quantidadeTurmaPeriodoSemestre(idSemestre, turno);
    }
    
    public int quantidadeMateriaSemestre(int idSemestre){
        return contexto.getSemestreService().quantidadeMateriaPeriodoSemestre(idSemestre, Turno.NOTURNO) + contexto.getSemestreService().quantidadeMateriaPeriodoSemestre(idSemestre, Turno.MATUTUINO);
    }
    public int quantidadeAlunoSemestre(int idSemestre){
        return contexto.getSemestreService().quantidadeAlunosPeriodoSemestre(idSemestre, Turno.NOTURNO) + contexto.getSemestreService().quantidadeAlunosPeriodoSemestre(idSemestre, Turno.MATUTUINO);
    }
    public int quantidadeProfessorSemestre(int idSemestre){
        return contexto.getSemestreService().quantidadeProfessoresPeriodoSemestre(idSemestre, Turno.NOTURNO) + contexto.getSemestreService().quantidadeProfessoresPeriodoSemestre(idSemestre, Turno.MATUTUINO);
    }
    public int quantidadeTurmaSemestre(int idSemestre){
        return contexto.getSemestreService().quantidadeTurmaPeriodoSemestre(idSemestre, Turno.NOTURNO) + contexto.getSemestreService().quantidadeTurmaPeriodoSemestre(idSemestre, Turno.MATUTUINO);
    }
    
    
    
    
    public int quantidadeAlunosMateria(int idMateriaSemestre){
        return contexto.getMateriaSemestreService().quantidadeAlunosMateriaSemestre(idMateriaSemestre);
    }
    public int quantidadeProfessorMateria(int idMateriaSemestre){
        return contexto.getMateriaSemestreService().quantidadeProfessorMateriaSemestre(idMateriaSemestre);
    }
    
    public Semestre semestreAnteriorAoAtual(int idSemestre){
        return contexto.getSemestreService().anteriorSemestre(idSemestre);
    }
    
    public Semestre proximoSemestreAoAtual(int idSemestre){
        return contexto.getSemestreService().proximoSemestre(idSemestre);
    }
    
    public int quantidadeSemestrePlanejando(){
        return contexto.getSemestreService().quantidadeSemestrePlanejando();
    }
    
    public int quantidadeSemestreEncerrado(){
        return contexto.getSemestreService().quantidadeSemestreEncerrados();
    }
    public double porcentagemSemestrePlanejando(){
        double valor = ((double) contexto.getSemestreService().quantidadeSemestrePlanejando() * 100) / contexto.getSemestreService().quantidadeSemestreTotal();
        return Math.round((valor * 10) / 10);
    }
    public double porcentagemSemestreEncerrados(){
        double valor = ((double) contexto.getSemestreService().quantidadeSemestreEncerrados() * 100) / contexto.getSemestreService().quantidadeSemestreTotal();
        return Math.round((valor * 10) / 10);
    }
    public void finalizarSemestre(int idSemestre){
        contexto.getSemestreService().finalizarSemestre(idSemestre);
    }
}
