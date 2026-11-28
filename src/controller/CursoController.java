
package controller;

import enums.Estados;
import model.entidades.Professor;
import model.universidade.Curso;
import model.universidade.Materia;
import principal.AppContexto;


public class CursoController {
    private AppContexto contexto;

    public CursoController(AppContexto contexto) {
        this.contexto = contexto;
    }
    
    public void cadastrarCurso(String nome, String codigo, double mensalidade, int quantidadeSemestre, String descricao, int[] idMaterias){
        contexto.getCursoService().cadastrarCurso(nome, quantidadeSemestre, mensalidade, codigo, descricao, idMaterias);
    }
    
    public Curso[] listarCursosTodos(){
       return contexto.getCursoService().listarTodos();
    }
    public Materia[] listarMateriasDoCurso(int idCurso){
        return contexto.getCursoService().listarMateriasDoCurso(idCurso);
    }
    public Materia[] listarMaterias(){
        return contexto.getMateriaService().listar();
    }
    public Professor[] listarProfessores(){
        return contexto.getProfessorService().listar();
    }
    public Professor buscarCoodernadorCurso(int idCurso){
        return contexto.getCursoService().pegarCoodernadorCurso(idCurso);
    }
    public int cargaHorarioCurso(int idCurso){
        return contexto.getCursoService().totalCargaHorariaCurso(idCurso);
    }
    public double porcengatemCursoAtivo(){
        double valor = ((double) contexto.getCursoService().quantidadeCursosAtivos()*100) / contexto.getCursoService().quantidadeCursos();
        return Math.round((valor * 10)/10);
    }
    
    public double porcentagemCursoInativo(){
        double valor =((double) contexto.getCursoService().quantidadeCursosInativos()*100) / contexto.getCursoService().quantidadeCursos();

        return Math.round((valor * 10)/10); 
    }
    
    public int quantidadeCurso(){
        return contexto.getCursoService().quantidadeCursos();
    }
    
    public int quantidadeCursoAtivo(){
        return contexto.getCursoService().quantidadeCursosAtivos();
    }
    public int quantidadeDeAlunosMatriculadosCurso(int idCurso){
        return contexto.getCursoService().quantidadeAlunoMatriculadoCurso(idCurso);
    }
    public int quantidadeDeAlunosFormadosCurso(int idCurso) {
        return contexto.getCursoService().quantidadeAlunoFormadosCurso(idCurso);
    }
    public int quantidadeCursoInativo(){
        return contexto.getCursoService().quantidadeCursosInativos();
    }
    
    public int quantidadeAlunoCursoAtivo() {
        return contexto.getCursoService().quantidadeAlunoMatriculadosCursoAtivo();
    }
    
    public Curso buscar(int idCurso){
        return contexto.getCursoService().buscar(idCurso);
    }
    public void alterarCurso(int idCurso, String nome, String codigo, String descricao, double mensalidade, int quantidadeSemestre, Estados estado, Integer idCoordenador, int[] idMaterias){
        contexto.getCursoService().alterarCurso(idCurso, nome, codigo, descricao, mensalidade, quantidadeSemestre, estado, idCoordenador, idMaterias);
    }
    public boolean cursoPossuiEssaMateria(int idCurso, int idMateria){
        Materia materia = contexto.getCursoService().buscarMateriaDoCurso(idCurso, idMateria);
        if(materia == null){
            return false;
        } else{
            return true;
        }
    }
    public void removerCurso(int idCurso){
        contexto.getCursoService().remover(idCurso);
    }
}
