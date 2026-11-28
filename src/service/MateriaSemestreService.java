package service;

import java.time.LocalDate;
import java.util.Arrays;

import enums.SemestrePeriodo;
import enums.Situacao;
import enums.Turno;
import model.bidirecional.AlunoMateriaSemestre;
import model.bidirecional.CursoMateria;
import model.bidirecional.ProfessorMateriaSemestre;
import model.entidades.Aluno;
import model.entidades.Professor;
import model.universidade.Curso;
import model.universidade.Materia;
import model.universidade.MateriaSemestre;
import model.universidade.Semestre;
import repository.BancoDados;
import utils.RedimensionarArray;

public class MateriaSemestreService extends EntidadeService<MateriaSemestre> {

    private ProfessorMateriaSemestreService professorMateriaSemestreService;
    private AlunoMateriaSemestreService alunoMateriaSemestreService;

    public MateriaSemestreService(BancoDados bancoDados) {
        super(bancoDados);
        this.professorMateriaSemestreService = new ProfessorMateriaSemestreService(bancoDados);
        this.alunoMateriaSemestreService = new AlunoMateriaSemestreService(bancoDados);
    }

    public void cadastrarMateriaSemestre(int idSemestre, int idMateria) {
        Materia materia = bancoDados.getTabelaMateria().buscarPorID(idMateria);
        int anoAtual = LocalDate.now().getYear();
        Semestre semestre = bancoDados.getTabelaSemestre().buscarPorID(idSemestre);

        String nome = materia.getNome() + " " + anoAtual + " " + semestre.getPeriodo().getNome();

        MateriaSemestre materiaSemestre = new MateriaSemestre(bancoDados.gerarIdMateriaSemestre(), idMateria, idSemestre, nome);
        bancoDados.getTabelaMateriaSemestre().adicionar(materiaSemestre);

    }

    @Override
    public MateriaSemestre[] listar() {
        return bancoDados.getTabelaMateriaSemestre().listar();
    }

    public MateriaSemestre[] listarPeloSemestre(int idSemestre) {
        MateriaSemestre[] ms = bancoDados.getTabelaMateriaSemestre().listarTodos();

        MateriaSemestre[] materiaAchadas = new MateriaSemestre[1];
        int achados = 0;
        for (int i = 0; i < ms.length; i++) {
            if(ms[i] == null){
                continue;
            }
            
            if (ms[i].getIdSemestre() == idSemestre) {
                if (achados >= materiaAchadas.length) {
                    materiaAchadas = RedimensionarArray.aumentarArray(materiaAchadas);
                }

                materiaAchadas[achados] = ms[i];
                achados++;
            }
        }

        materiaAchadas = Arrays.copyOf(materiaAchadas, achados);

        return materiaAchadas;
    }

    @Override
    public MateriaSemestre buscar(int id) {
        return bancoDados.getTabelaMateriaSemestre().buscarPorID(id);
    }

    @Override
    public void remover(int id) {
        MateriaSemestre materiaSemestre = bancoDados.getTabelaMateriaSemestre().buscarPorID(id);
        bancoDados.getTabelaMateriaSemestre().deletar(id);

    }

    public void removerDefinitivo(int id) {
        MateriaSemestre materiaSemestre = bancoDados.getTabelaMateriaSemestre().buscarPorID(id);
        bancoDados.getTabelaMateriaSemestre().deletarDefinitivo(id);
    }

    public void adicionarAluno(int idAluno, int idMateriaSemestre) {
        Aluno aluno = bancoDados.getTabelaAluno().buscarPorID(idAluno);
        MateriaSemestre materiaSemestre = bancoDados.getTabelaMateriaSemestre().buscarPorID(idMateriaSemestre);
        Materia materia = bancoDados.getTabelaMateria().buscarPorID(materiaSemestre.getIdMateria());
        CursoMateria[] cm = bancoDados.getTabelaCursoMateria().buscarCursosPelaMateria(materia.getID());

        for (CursoMateria cursoMateria : cm) {
            if (aluno.getIdCurso() == cursoMateria.getIdCurso()) {
                alunoMateriaSemestreService.associar(idAluno, idMateriaSemestre);
                return;
            }
        }
    }

    public void removerAluno(int idAluno, int idMateriaSemestre) {
        AlunoMateriaSemestre historico = bancoDados.getTabelaAlunoMateriaSemestre().buscar(idAluno, idMateriaSemestre);

        if (historico == null) {
            return;
        }

        if (historico.getA1() > 0 || historico.getA2() > 0 || historico.getA3() > 0) {
            throw new IllegalArgumentException("Não é possível remover o aluno do id: " + idAluno + ", pois já possui notas lançadas.");
        }

        alunoMateriaSemestreService.desassociar(idAluno, idMateriaSemestre);
    }

    public void adicionarProfessor(int idProfessor, int idMateriaSemestre) {
        professorMateriaSemestreService.associar(idProfessor, idMateriaSemestre);
    }

    public void removerProfessor(int idProfessor, int idMateriaSemestre) {
        professorMateriaSemestreService.desassociar(idProfessor, idMateriaSemestre);
    }

    public Aluno[] listarAlunosDaMateriaSemestre(int idMateriaSemestre) {
        return alunoMateriaSemestreService.listarAlunoPelaMateriaTodos(idMateriaSemestre);

    }

    public Professor[] listarProfessorDaMateriaSemestre(int idMateriaSemestre) {
        return professorMateriaSemestreService.listarPrefessoresPelaMateriaSemestre(idMateriaSemestre);
    }

    private boolean jaConcluiuMateria(int idAluno, int idMateriaSemestre) {
        AlunoMateriaSemestre ams = bancoDados.getTabelaAlunoMateriaSemestre().buscar(idAluno, idMateriaSemestre);
        if (ams != null) {
            if (ams.getSituacao() == Situacao.APROVADO) {
                return true;
            } else {
                return false;
            }

        } else {
            return false;
        }

    }

    private boolean alunoEstaCursandoMateria(int idAluno, int idMateriaSemestre) {
        AlunoMateriaSemestre ams = bancoDados.getTabelaAlunoMateriaSemestre().buscar(idAluno, idMateriaSemestre);
        if (ams != null) {
            if (ams.getSituacao() == Situacao.CURSANDO) {
                return true;
            } else {
                return false;
            }

        } else {
            return false;
        }
    }

    private boolean podeCursar(int idAluno, int idPreRequisito) {
        AlunoMateriaSemestre ams = bancoDados.getTabelaAlunoMateriaSemestre().buscar(idAluno, idPreRequisito);
        if (ams != null) {
            if (ams.getSituacao() == Situacao.APROVADO) {
                return true;
            } else {
                return false;
            }

        } else {
            return false;
        }
    }

    public void gerarMateriaSemestre2(int idSemestre) {

        Semestre semestreAtual
                = bancoDados.getTabelaSemestre()
                        .buscarPorID(idSemestre);

        if (semestreAtual == null) {
            throw new RuntimeException("Semestre não encontrado");
        }

        if (semestreAtual.isEncerrado()) {
            throw new RuntimeException(
                    "Não é possivel gerar materias para um semestre encerrado");
        }

        /*
        ============================================================
        CRIAR TURMAS
        ============================================================
         */
        for (Curso curso : bancoDados.getTabelaCurso().listar()) {

            if (curso == null) {
                continue;
            }

            CursoMateria[] materiasCurso
                    = bancoDados.getTabelaCursoMateria()
                            .buscarMateriasPeloCurso(curso.getID());

            for (CursoMateria cm : materiasCurso) {

                if (cm == null) {
                    continue;
                }

                Materia materia
                        = bancoDados.getTabelaMateria()
                                .buscarPorID(cm.getIdMateria());

                if (materia == null) {
                    continue;
                }

                boolean existeMatutino = false;
                boolean existeNoturno = false;

                for (MateriaSemestre ms
                        : bancoDados.getTabelaMateriaSemestre()
                                .listarTodos()) {

                    if (ms == null) {
                        continue;
                    }

                    if (ms.getIdSemestre() != idSemestre) {
                        continue;
                    }

                    if (ms.getIdMateria() != materia.getID()) {
                        continue;
                    }

                    if (ms.getTurno() == Turno.MATUTUINO) {
                        existeMatutino = true;
                    }

                    if (ms.getTurno() == Turno.NOTURNO) {
                        existeNoturno = true;
                    }
                }

                if (!existeMatutino) {

                    MateriaSemestre ms
                            = new MateriaSemestre(
                                    bancoDados.gerarIdMateriaSemestre(),
                                    materia.getID(),
                                    idSemestre,
                                    materia.getNome() + " MATUTINO");

                    ms.setTurno(Turno.MATUTUINO);

                    bancoDados.getTabelaMateriaSemestre()
                            .adicionar(ms);
                }

                if (!existeNoturno) {

                    MateriaSemestre ms
                            = new MateriaSemestre(
                                    bancoDados.gerarIdMateriaSemestre(),
                                    materia.getID(),
                                    idSemestre,
                                    materia.getNome() + " NOTURNO");

                    ms.setTurno(Turno.NOTURNO);

                    bancoDados.getTabelaMateriaSemestre()
                            .adicionar(ms);
                }
            }
        }

        /*
        ============================================================
        MATRICULAR ALUNOS
        ============================================================
         */
        for (Aluno aluno : bancoDados.getTabelaAluno().listar()) {

            if (aluno == null) {
                continue;
            }
            if(aluno.isFormado()){
                continue;
            }

            Curso curso
                    = bancoDados.getTabelaCurso()
                            .buscarPorID(aluno.getIdCurso());

            if (curso == null) {
                continue;
            }

            CursoMateria[] materiasCurso
                    = bancoDados.getTabelaCursoMateria()
                            .buscarMateriasPeloCurso(curso.getID());

            /*
            Ordena pelo semestre ideal
             */
            for (int i = 0; i < materiasCurso.length - 1; i++) {

                if (materiasCurso[i] == null) {
                    continue;
                }

                for (int j = i + 1; j < materiasCurso.length; j++) {

                    if (materiasCurso[j] == null) {
                        continue;
                    }

                    Materia m1 =
                            bancoDados.getTabelaMateria()
                            .buscarPorID(
                                    materiasCurso[i].getIdMateria());

                    Materia m2 =
                            bancoDados.getTabelaMateria()
                            .buscarPorID(
                                    materiasCurso[j].getIdMateria());

                    if (m1 == null || m2 == null) {
                        continue;
                    }

                    if (m1.getSemestreIdeal()
                            > m2.getSemestreIdeal()) {

                        CursoMateria aux = materiasCurso[i];
                        materiasCurso[i] = materiasCurso[j];
                        materiasCurso[j] = aux;
                    }
                }
            }

            int quantidadeCursando = 0;

            for (AlunoMateriaSemestre ams
                    : bancoDados.getTabelaAlunoMateriaSemestre()
                            .buscarMateriaSemestrePeloAluno(
                                    aluno.getID())) {

                if (ams != null
                        && ams.getSituacao() == Situacao.CURSANDO) {

                    quantidadeCursando++;
                }
            }

            for (CursoMateria cm : materiasCurso) {

                if (cm == null) {
                    continue;
                }

                if (quantidadeCursando >= 2) {
                    break;
                }

                Materia materia
                        = bancoDados.getTabelaMateria()
                                .buscarPorID(cm.getIdMateria());

                if (materia == null) {
                    continue;
                }

                /*
                JA APROVOU?
                 */
                boolean aprovado = false;

                for (AlunoMateriaSemestre ams
                        : bancoDados.getTabelaAlunoMateriaSemestre()
                                .buscarMateriaSemestrePeloAlunoTodos(
                                        aluno.getID())) {

                    if (ams == null) {
                        continue;
                    }

                    MateriaSemestre ms
                            = bancoDados.getTabelaMateriaSemestre()
                                    .buscarPorID(
                                            ams.getIdMateriaSemestre());

                    if (ms == null) {
                        continue;
                    }

                    if (ms.getIdMateria()
                            == materia.getID()
                            && ams.getSituacao()
                            == Situacao.APROVADO) {

                        aprovado = true;
                        break;
                    }
                }

                if (aprovado) {
                    continue;
                }

                /*
                PRE REQUISITO
                 */
                Integer idPre
                        = materia.getIdPreRequisitoMateria();

                if (idPre != null) {

                    boolean fezPre = false;

                    for (AlunoMateriaSemestre ams
                            : bancoDados.getTabelaAlunoMateriaSemestre()
                                    .buscarMateriaSemestrePeloAlunoTodos(
                                            aluno.getID())) {

                        if (ams == null) {
                            continue;
                        }

                        MateriaSemestre ms
                                = bancoDados.getTabelaMateriaSemestre()
                                        .buscarPorID(
                                                ams.getIdMateriaSemestre());

                        if (ms == null) {
                            continue;
                        }

                        if (ms.getIdMateria() == idPre
                                && ams.getSituacao()
                                == Situacao.APROVADO) {

                            fezPre = true;
                            break;
                        }
                    }

                    if (!fezPre) {
                        continue;
                    }
                }

                /*
                JA ESTA CURSANDO?
                 */
                boolean cursando = false;

                for (AlunoMateriaSemestre ams
                        : bancoDados.getTabelaAlunoMateriaSemestre()
                                .buscarMateriaSemestrePeloAluno(
                                        aluno.getID())) {

                    if (ams == null) {
                        continue;
                    }

                    if (ams.getSituacao() != Situacao.CURSANDO) {
                        continue;
                    }

                    MateriaSemestre ms
                            = bancoDados.getTabelaMateriaSemestre()
                                    .buscarPorID(
                                            ams.getIdMateriaSemestre());

                    if (ms == null) {
                        continue;
                    }

                    if (ms.getIdMateria()
                            == materia.getID()) {

                        cursando = true;
                        break;
                    }
                }

                if (cursando) {
                    continue;
                }

                /*
                ACHAR TURMA DO TURNO
                 */
                MateriaSemestre turmaEscolhida = null;

                for (MateriaSemestre ms
                        : bancoDados.getTabelaMateriaSemestre()
                                .listar()) {

                    if (ms == null) {
                        continue;
                    }

                    if (ms.getIdSemestre() != idSemestre) {
                        continue;
                    }

                    if (ms.getIdMateria() != materia.getID()) {
                        continue;
                    }

                    if (ms.getTurno()
                            == aluno.getTurnoPreferencia()) {

                        turmaEscolhida = ms;
                        break;
                    }
                }

                if (turmaEscolhida == null) {
                    continue;
                }

                AlunoMateriaSemestre novaTurmaAtribuida = bancoDados.getTabelaAlunoMateriaSemestre().adicionar(new AlunoMateriaSemestre( bancoDados.gerarIdAlunoMateriaSemestre(),aluno.getID(),turmaEscolhida.getID()));
                
                novaTurmaAtribuida.setSituacao(Situacao.CURSANDO);
                quantidadeCursando++;
                if(aluno.getSemestreAtual() == 0){
                    aluno.setSemestreAtual(aluno.getSemestreAtual()+1);
                }
            }
        }
    }
    // public Curso[] listarCursoDaMateria(int idSemestre){
    //     MateriaSemestre[] materiasSemestres = bancoDados.getTabelaMateriaSemestre().listar();

    //     Curso[] cursosAchados = null;
    //     for (MateriaSemestre materiaSemestre : materiasSemestres) {
    //         if(materiaSemestre.getIdSemestre() != idSemestre){
    //             continue;
    //         }
    //         int idMateria = materiaSemestre.getIdMateria();
    //         CursoMateria[] cursosMaterias = bancoDados.getTabelaCursoMateria().buscarCursosPelaMateria(idMateria);
    //         cursosAchados = new Curso[cursosMaterias.length];
    //         for (int i = 0; i < cursosAchados.length; i++) {
    //             cursosAchados[i] = bancoDados.getTabelaCurso().buscarPorID(cursosMaterias[i].getIdCurso());
    //         }
    //     }
    //     return cursosAchados;
    // }
    public boolean existeMateriaNoSemestre(int idSemestre, int idMateria) {
        for (MateriaSemestre materiaSemestre : bancoDados.getTabelaMateriaSemestre().listarTodos()) {
            if (materiaSemestre.getIdSemestre() == idSemestre && materiaSemestre.getIdMateria() == idMateria) {
                return true;
            }
        }
        return false;
    }

    public MateriaSemestre[] listarTurmaMateria(int idMateria) {
        MateriaSemestre[] turmasMateria = new MateriaSemestre[1];
        int achados = 0;
        for (MateriaSemestre ms : bancoDados.getTabelaMateriaSemestre().listar()) {
            if (ms.getIdMateria() == idMateria) {
                if (achados >= turmasMateria.length) {
                    turmasMateria = RedimensionarArray.aumentarArray(turmasMateria);
                }
                turmasMateria[achados] = ms;
                achados++;

            }
        }
        return Arrays.copyOf(turmasMateria, achados);

    }
    public MateriaSemestre[] listarTurmaMateriaTodos(int idMateria) {
        MateriaSemestre[] turmasMateria = new MateriaSemestre[1];
        int achados = 0;
        for (MateriaSemestre ms : bancoDados.getTabelaMateriaSemestre().listarTodos()) {
            if (ms.getIdMateria() == idMateria) {
                if (achados >= turmasMateria.length) {
                    turmasMateria = RedimensionarArray.aumentarArray(turmasMateria);
                }
                turmasMateria[achados] = ms;
                achados++;

            }
        }
        return Arrays.copyOf(turmasMateria, achados);

    }
    public int quantidadeAlunosMateriaSemestre(int idMateriaSemestre) {
        return bancoDados.getTabelaAlunoMateriaSemestre().buscarAlunoPelaMateriaSemestreTodos(idMateriaSemestre).length;
    }

    public int quantidadeProfessorMateriaSemestre(int idMateriaSemestre) {
        return bancoDados.getTabelaProfessorMateriaSemeste().buscarProfessorPelaMateriaSemestreTodos(idMateriaSemestre).length;
    }

    public int quantidadeAlunosAprovadosTurma(int idTurma) {
        int quantidade = 0;
        for (Aluno aluno : listarAlunosDaMateriaSemestre(idTurma)) {
            if(aluno == null){
                continue;
            }
            AlunoMateriaSemestre historico = bancoDados.getTabelaAlunoMateriaSemestre().buscar(aluno.getID(), idTurma);
            if(historico == null){
                continue;
            }
            if (historico.getSituacao() == Situacao.APROVADO) {
                quantidade++;
            }

        }
        return quantidade;
    }

    public int quantidadeAlunosReprovadosTurma(int idTurma) {
        int quantidade = 0;
        for (Aluno aluno : listarAlunosDaMateriaSemestre(idTurma)) {
            if(aluno == null){
                continue;
            }
            AlunoMateriaSemestre historico = bancoDados.getTabelaAlunoMateriaSemestre().buscar(aluno.getID(), idTurma);

            if(historico == null){
                continue;
            }
            if (historico.getSituacao() == Situacao.REPROVADO) {
                quantidade++;
            }

        }
        return quantidade;
    }

    public int medirMediaTurma(int idTurma) {
        int quantidade = 0;
        int media = 0;
        for (Aluno aluno : listarAlunosDaMateriaSemestre(idTurma)) {
            if(aluno == null){
                continue;
            }
            AlunoMateriaSemestre historico = bancoDados.getTabelaAlunoMateriaSemestre().buscar(aluno.getID(), idTurma);

            if(historico == null){
                continue;
            }
            media += historico.notaFinal();
            quantidade++;
        }

        if (media == 0) {
            return 0;
        } else {
            int resultado = media / quantidade;
            return resultado;
        }
    }

    public AlunoMateriaSemestre alunoPossuiEssaTurma(int idAluno, int idTurma) {
        return bancoDados.getTabelaAlunoMateriaSemestre().buscar(idAluno, idTurma);
    }

    public ProfessorMateriaSemestre professorPossuiEssaTurma(int idProfessor, int idTurma) {
        return bancoDados.getTabelaProfessorMateriaSemeste().buscar(idProfessor, idTurma);
    }

    public void alterarTurma(int idTurma, int[] idProfessores, int[] idAlunos) {
        MateriaSemestre turma = bancoDados.getTabelaMateriaSemestre().buscarPorID(idTurma);
        Semestre semestreTurma = bancoDados.getTabelaSemestre().buscarPorID(turma.getIdSemestre());
        
        if(semestreTurma.isEncerrado()){
            throw new IllegalArgumentException("Não é possivel alterar turma de um semestre encerrado");
        }
        if (turma == null) {
            throw new IllegalArgumentException("Turma não encontrada");
        }

        Professor[] professoresAntigos = listarProfessorDaMateriaSemestre(idTurma);

        for (int idProfessorNovo : idProfessores) {

            boolean existe = false;

            for (Professor professorAntigo : professoresAntigos) {

                if (professorAntigo.getID() == idProfessorNovo) {

                    existe = true;
                    break;

                }

            }

            if (!existe) {

                adicionarProfessor(idProfessorNovo, idTurma);

            }

        }

        for (Professor professorAntigo : professoresAntigos) {

            boolean aindaExiste = false;

            for (int idProfessorNovo : idProfessores) {

                if (professorAntigo.getID()
                        == idProfessorNovo) {

                    aindaExiste = true;
                    break;

                }

            }

            if (!aindaExiste) {

                removerProfessor(professorAntigo.getID(), idTurma);

            }

        }

        Aluno[] alunosAntigos = listarAlunosDaMateriaSemestre(idTurma);

        // adiciona os novos
        for (int idAlunoNovo : idAlunos) {

            boolean existe = false;

            for (Aluno alunoAntigo : alunosAntigos) {

                if (alunoAntigo.getID() == idAlunoNovo) {

                    existe = true;
                    break;

                }

            }

            if (!existe) {

                adicionarAluno(idAlunoNovo, idTurma);

            }

        }

        // remove os antigos
        for (Aluno alunoAntigo : alunosAntigos) {

            boolean aindaExiste = false;

            for (int idAlunoNovo : idAlunos) {

                if (alunoAntigo.getID()
                        == idAlunoNovo) {

                    aindaExiste = true;
                    break;

                }

            }

            if (!aindaExiste) {
                removerAluno(alunoAntigo.getID(), idTurma);

            }

        }
    } 
    
    public void removerTurma(int idTurma){
        MateriaSemestre turma = bancoDados.getTabelaMateriaSemestre().buscarPorID(idTurma);
        Semestre semestreTurma = bancoDados.getTabelaSemestre().buscarPorID(turma.getIdSemestre());
        
        if(turma == null){
            throw new IllegalArgumentException("Turma não existe");
        }
        if(semestreTurma.isEncerrado()){
            throw new IllegalArgumentException("Não é possivel remover turma de um semestre encerrado");
        }
        
        Aluno[] alunosTurma = listarAlunosDaMateriaSemestre(turma.getID());
        for (Aluno aluno : alunosTurma) {
            AlunoMateriaSemestre[] historicoAluno = bancoDados.getTabelaAlunoMateriaSemestre().buscarMateriaSemestrePeloAluno(aluno.getID());

            
            for (AlunoMateriaSemestre historico : historicoAluno) {
                if(historico == null){
                    continue;
                }
                
                if(historico.getIdMateriaSemestre() != turma.getID()){
                    continue;
                }
                
                if(historico.notaFinal() > 0){
                    throw new IllegalArgumentException("Não é possivel remover turma, se notas já foram atribuidas");
                } else{
                    bancoDados.getTabelaAlunoMateriaSemestre().removerDefinitivo(historico);
                }
                
            }
            
        }
        
        
        Professor[] professorTurma = listarProfessorDaMateriaSemestre(turma.getID());
        for (Professor professor : professorTurma) {
            ProfessorMateriaSemestre[] historicoProfessor = bancoDados.getTabelaProfessorMateriaSemeste().buscarProfessorPelaMateriaSemestre(turma.getID());
            for (ProfessorMateriaSemestre historico : historicoProfessor) {
                if(historico == null){
                    continue;
                }
                
                if(historico.getIdMateriaSemestre() != turma.getID()){
                    continue;
                }

                bancoDados.getTabelaProfessorMateriaSemeste().removerDefinitivo(historico);
                
            }
        }
        
        bancoDados.getTabelaMateriaSemestre().deletarDefinitivo(turma.getID());
    }

}
