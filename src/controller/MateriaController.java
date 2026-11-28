/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import enums.Estados;
import enums.Situacao;
import model.universidade.Curso;
import model.universidade.Materia;
import model.universidade.MateriaSemestre;
import model.universidade.Semestre;
import principal.AppContexto;

/**
 *
 * @author leals
 */
public class MateriaController {

    private AppContexto contexto;

    public MateriaController(AppContexto contexto) {
        this.contexto = contexto;
    }

    public void cadastrarMateria(String nome, String codigo, String descricao, int cargaHoraria, int semestreIdeal, Integer idPreRequisito, int[] idCursos) {
        contexto.getMateriaService().cadastrarMateria(nome, codigo, descricao, cargaHoraria, semestreIdeal, idPreRequisito, idCursos);
    }

    public Materia[] listarMateriasTodas() {
        return contexto.getMateriaService().listarTodas();
    }

    public Materia[] listarMateriasAtivas() {
        return contexto.getMateriaService().listar();
    }

    public Curso[] listarCursosDaMateria(int idMateria) {
        return contexto.getMateriaService().listarCursoDaMateria(idMateria);
    }

    public int quantidadeMateria() {
        return contexto.getMateriaService().quantidadeMateriaTotal();
    }

    public int quantidadeMateriaAtiva() {
        return contexto.getMateriaService().quantidadeMateriaAtivas();
    }

    public int quantidadeMateriaInativa() {
        return contexto.getMateriaService().quantidadeMateriaInativas();
    }

    public double porcentagemMateriaAtiva() {
        double valor = ((double) contexto.getMateriaService().quantidadeMateriaAtivas() * 100) / contexto.getMateriaService().quantidadeMateriaTotal();
        return Math.round((valor * 10) / 10);
    }

    public double porcentagemMateriaInativa() {
        double valor = ((double) contexto.getMateriaService().quantidadeMateriaInativas() * 100) / contexto.getMateriaService().quantidadeMateriaTotal();
        return Math.round((valor * 10) / 10);
    }

    public int quantidadeTotalDeTurmaHistoria() {
        return contexto.getMateriaService().quantidadeTotalDeTurmaHistoria();
    }

    public Materia buscar(int idMateria) {
        return contexto.getMateriaService().buscar(idMateria);
    }

    public void removerMateria(int idMateria) {
        contexto.getMateriaService().remover(idMateria);
    }

    public Curso[] listarCursos() {
        return contexto.getCursoService().listar();
    }

    public Materia buscarPreRequisitoMateria(Integer idPreRequisito) {
        return contexto.getMateriaService().buscarMateriaPreRequisito(idPreRequisito);
    }

    public MateriaSemestre[] listarTurmasMateria(int idMateria) {
        return contexto.getMateriaSemestreService().listarTurmaMateria(idMateria);
    }
    public MateriaSemestre[] listarTurmasMateriaTodos(int idMateria) {
        return contexto.getMateriaSemestreService().listarTurmaMateriaTodos(idMateria);
    }
    public boolean materiaPossuiEsseCurso(int idMateria, int idCurso) {
        Curso curso = contexto.getMateriaService().buscarCursoDaMateria(idMateria, idCurso);
        if (curso == null) {
            return false;
        } else {
            return true;
        }
    }
    
    public int cursoCargaHoraria(int idCurso){
        return contexto.getCursoService().totalCargaHorariaCurso(idCurso);
    }
    
    public void alterarMateria(int idMateria,String nome, String codigo, String descricao, int cargaHoraria, int semestreIdeal, Integer preRequisito, Estados estado, int[] idCursos){
        contexto.getMateriaService().alterarMateria(idMateria, nome, codigo, descricao, cargaHoraria, semestreIdeal, preRequisito, estado, idCursos);
    }
    public int quantidadeTurmaVinculadasMateria(int idMateria){
        return contexto.getMateriaService().quantidadeTurmaDasMaterias(idMateria);
    }
    public int quantidadeAlunosAprovadosMateria(int idMateria){
        return contexto.getMateriaService().quantidadeAlunosSituacao(idMateria, Situacao.APROVADO);
    }
    public int quantidadeAlunosReprovadosMateria(int idMateria){
        return contexto.getMateriaService().quantidadeAlunosSituacao(idMateria, Situacao.REPROVADO);
    }
    public double porcentagemDeAprovadosMateria(int idMateria){
        double valor = ((double) contexto.getMateriaService().quantidadeAlunosSituacao(idMateria, Situacao.APROVADO) * 100) / contexto.getMateriaService().quantidadeAlunosTotalMateria(idMateria);
        return Math.round((valor * 10) / 10);
    }
    
    public Semestre buscarSemestre(int idSemestre){
        return contexto.getSemestreService().buscar(idSemestre);
    }
}
