
package controller;

import principal.AppContexto;


public class DashboardController {
    private AppContexto contexto;

    public DashboardController(AppContexto contexto) {
        this.contexto = contexto;
    }
    
    public int totalAlunos(){
        return contexto.getAlunoService().quantidadeAlunosAtivos();
    }
    
    public int totalProfessor() {
        return contexto.getProfessorService().quantidadeProfessorAtivos();
    }
    
    public int totalCursos(){
        return contexto.getCursoService().quantidadeCursosAtivos();
    }
    
    public int totalMateria(){
        return contexto.getMateriaService().quantidadeMateriaAtivas();
    }
    
    public int totalSemestre(){
        return contexto.getSemestreService().quantidadeSemestreCadastrados();
    }
}
