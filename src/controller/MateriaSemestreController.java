/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import enums.Turno;
import model.bidirecional.AlunoMateriaSemestre;
import model.bidirecional.ProfessorMateriaSemestre;
import model.entidades.Aluno;
import model.entidades.Professor;
import model.universidade.Materia;
import model.universidade.MateriaSemestre;
import model.universidade.Semestre;
import principal.AppContexto;
import repository.BancoDados;


/**
 *
 * @author leals
 */
public class MateriaSemestreController {
    AppContexto contexto;

    public MateriaSemestreController(AppContexto contexto) {
        this.contexto = contexto;
    }
    
    public Semestre buscarSemestre(int idSemestre){
        return contexto.getSemestreService().buscar(idSemestre);
    }
    public Materia buscarMateriaDaTurma(int idMateriaSemestre){
        MateriaSemestre ms = contexto.getMateriaSemestreService().buscar(idMateriaSemestre);
        return contexto.getMateriaService().buscar(ms.getID());
    }
    public MateriaSemestre buscarTurma(int idMateriaSemestre){
        return contexto.getMateriaSemestreService().buscar(idMateriaSemestre);
    }
    public Materia buscarMateria(int idMateria){
        return contexto.getMateriaService().buscar(idMateria);
    }
    public MateriaSemestre[] listarTurmaDoSemestre(int idSemestre){
        return contexto.getMateriaSemestreService().listarPeloSemestre(idSemestre);
    }
    public int quantidadeMateriaSemestre(int idSemestre){
        return contexto.getSemestreService().quantidadeMateriaPeriodoSemestre(idSemestre, Turno.NOTURNO) + contexto.getSemestreService().quantidadeMateriaPeriodoSemestre(idSemestre, Turno.MATUTUINO);
    }
    public int quantidadeAlunosSemestre(int idSemestre){
        return contexto.getSemestreService().quantidadeAlunosPeriodoSemestre(idSemestre, Turno.NOTURNO) + contexto.getSemestreService().quantidadeAlunosPeriodoSemestre(idSemestre, Turno.MATUTUINO);
    }
    public int quantidadeProfessoresSemestre(int idSemestre){
        return contexto.getSemestreService().quantidadeProfessoresPeriodoSemestre(idSemestre, Turno.NOTURNO) + contexto.getSemestreService().quantidadeProfessoresPeriodoSemestre(idSemestre, Turno.MATUTUINO);
    }
    public int quantidadeTurmasSemestre(int idSemestre){
        return contexto.getSemestreService().quantidadeTurmaPeriodoSemestre(idSemestre, Turno.MATUTUINO) + contexto.getSemestreService().quantidadeTurmaPeriodoSemestre(idSemestre, Turno.NOTURNO);
    }

    public int quantidadeAlunosTurma(int idMateriaSemestre){
        return contexto.getMateriaSemestreService().quantidadeAlunosMateriaSemestre(idMateriaSemestre);
    }
    public int quantidadeProfessoresTurma(int idMateriaSemestre){
        return contexto.getMateriaSemestreService().quantidadeProfessorMateriaSemestre(idMateriaSemestre);
    }
    public Aluno[] listarAlunosDaTurma(int idMateriaSemestre){
        return contexto.getMateriaSemestreService().listarAlunosDaMateriaSemestre(idMateriaSemestre);
    }
    public AlunoMateriaSemestre buscaHisotricoAluno(int idAluno, int idTurma){
        return contexto.getAlunoService().buscarHitoricoMateriaAluno(idAluno, idTurma);
    }
    
    public int quantidadeAlunosAprovadosTurma(int idTurma){
        return contexto.getMateriaSemestreService().quantidadeAlunosAprovadosTurma(idTurma);
    }
    public int quantidadeAlunosReprovadosTurma(int idTurma){
        return contexto.getMateriaSemestreService().quantidadeAlunosReprovadosTurma(idTurma);
    }
    public int mediaDaTurma(int idTurma){
        return contexto.getMateriaSemestreService().medirMediaTurma(idTurma);
    }
    
    public Professor[] listarProfessoresDaTurma(int idMateriaSemestre){
        return contexto.getMateriaSemestreService().listarProfessorDaMateriaSemestre(idMateriaSemestre);
    }
    
    public boolean alunoPossuiEssaTurma(int aluno, int idTurma){
        AlunoMateriaSemestre ams = contexto.getMateriaSemestreService().alunoPossuiEssaTurma(aluno, idTurma);
        if(ams == null){
            return false;
        } else{
            return true;
        }
    }
    public boolean professorPossuiEssaTurma(int idProfessor, int idTurma){
        ProfessorMateriaSemestre pms = contexto.getMateriaSemestreService().professorPossuiEssaTurma(idProfessor, idTurma);
        if(pms == null){
            return false;
        } else{
            return true;
        }
    }
    public Aluno[] listarAlunos(){
        return contexto.getAlunoService().listar();
    }
    public Professor[] listarProfessores(){
        return contexto.getProfessorService().listar();
    }
    public void alterarTurma(int idTurma, int[] idProfessores, int[] idAlunos){
        contexto.getMateriaSemestreService().alterarTurma(idTurma, idProfessores, idAlunos);
    }
    
    public void removerTurma(int idTurma){
        contexto.getMateriaSemestreService().removerTurma(idTurma);
    }

}
