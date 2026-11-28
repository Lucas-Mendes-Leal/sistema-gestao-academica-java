/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package principal;


import repository.BancoDados;
import service.AlunoService;
import service.AulaService;
import service.CursoService;
import service.MateriaSemestreService;
import service.MateriaService;
import service.ProfessorService;
import service.SemestreService;

/**
 *
 * @author leals
 */
public class AppContexto {

    private BancoDados bancoDados;
    private CursoService cursoService;
    private MateriaService materiaService;
    private AlunoService alunoService;
    private ProfessorService professorService;
    private SemestreService semestreService;
    private MateriaSemestreService materiaSemestreService;
    private AulaService aulaService;

    public AppContexto(BancoDados bancoDados) {
        this.cursoService = new CursoService(bancoDados);
        this.materiaService = new MateriaService(bancoDados);
        this.alunoService = new AlunoService(bancoDados);
        this.professorService = new ProfessorService(bancoDados);
        this.semestreService = new SemestreService(bancoDados);
        this.materiaSemestreService = new MateriaSemestreService(bancoDados);
        this.aulaService = new AulaService(bancoDados);
        this.bancoDados = bancoDados;
    }

    public CursoService getCursoService() {
        return cursoService;
    }

    public MateriaService getMateriaService() {
        return materiaService;
    }

    public AlunoService getAlunoService() {
        return alunoService;
    }

    public ProfessorService getProfessorService() {
        return professorService;
    }

    public SemestreService getSemestreService() {
        return semestreService;
    }

    public MateriaSemestreService getMateriaSemestreService() {
        return materiaSemestreService;
    }

    public AulaService getAulaService() {
        return aulaService;
    }

    public BancoDados getBancoDados() {
        return bancoDados;
    }
    

}
