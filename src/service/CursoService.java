package service;

import enums.Estados;
import java.time.LocalDate;
import model.bidirecional.CursoMateria;
import model.entidades.Aluno;
import model.entidades.Professor;
import model.universidade.Curso;
import model.universidade.Materia;
import repository.BancoDados;

public class CursoService extends EntidadeService<Curso> {

    private CursoMateriaService cursoMateriaService;

    public CursoService(BancoDados bancoDados) {
        super(bancoDados);
        this.cursoMateriaService = new CursoMateriaService(bancoDados);
    }

    public Curso cadastrarCurso(String nome, int quantidadeSemestres, double mensalidade) {
        Curso novoCurso = new Curso(bancoDados.gerarIdCurso(), nome, quantidadeSemestres, mensalidade);
        bancoDados.getTabelaCurso().adicionar(novoCurso);

        return novoCurso;
    }

    public Curso cadastrarCurso(String nome, int quantidadeSemestres, double mensalidade, String codigo, String descricao, int[] idMaterias) {
        if (nome != null && nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome obrigatorio");
        }
        if (mensalidade <= 0) {
            throw new IllegalArgumentException("Mensalidade inválida");
        }
        if (quantidadeSemestres <= 0) {
            throw new IllegalArgumentException("Quantidade de semestres inválida");
        }

        Curso novoCurso = new Curso(bancoDados.gerarIdCurso(), nome, quantidadeSemestres, mensalidade, codigo, descricao);
        bancoDados.getTabelaCurso().adicionar(novoCurso);

        for (int idMateria : idMaterias) {
            if (bancoDados.getTabelaMateria().buscarPorID(idMateria) == null) {
                continue;
            }

            adicionarMateria(novoCurso.getID(), idMateria);
        }
        novoCurso.setDataCriacao(LocalDate.now());
        return novoCurso;
    }

    @Override
    public Curso buscar(int idCurso) {
        return bancoDados.getTabelaCurso().buscarPorID(idCurso);
    }

    public Materia buscarMateriaDoCurso(int idCurso, int idMateria) {
        CursoMateria cursoMateria = cursoMateriaService.buscar(idCurso, idMateria);
        if (cursoMateria == null) {
            return null;
        } else {
            return bancoDados.getTabelaMateria().buscarPorID(cursoMateria.getIdMateria());

        }
    }

    @Override
    public Curso[] listar() {
        return bancoDados.getTabelaCurso().listar();
    }

    public Curso[] listarTodos() {
        return bancoDados.getTabelaCurso().listarTodos();
    }

    @Override
    public void remover(int idCurso) {
        Curso cursoRemover = bancoDados.getTabelaCurso().buscarPorID(idCurso);
        Aluno[] alunosDoCurso = bancoDados.getTabelaAluno().listar();
        for (Aluno aluno : alunosDoCurso) {
            if(aluno == null){
                continue;
            }
            if(aluno.getIdCurso() != cursoRemover.getID()){
                continue;
            }
            if(aluno.isFormado()){
                continue;
            }
            if(aluno.getEstado() == Estados.INATIVO){
                continue;
            } else{
                throw new IllegalArgumentException("Não é possivel remover um curso com um aluno ativo ainda cursando, aluno ID: "+aluno.getID()+" | Nome: "+aluno.getNome());
            }
                
        }
        
        CursoMateria[] materiasRemover = bancoDados.getTabelaCursoMateria().buscarMateriasPeloCurso(cursoRemover.getID());
        for (CursoMateria registro : materiasRemover) {
            if (registro == null) {
                continue;
            }
            bancoDados.getTabelaCursoMateria().remover(registro);
        }
        
        bancoDados.getTabelaCurso().deletar(idCurso);
    }

    public CursoMateria adicionarMateria(int idCurso, int idMateria) {
        return cursoMateriaService.associar(idCurso, idMateria);

    }

    public void removerMateria(int idCurso, int idMateria) {
        cursoMateriaService.desassociar(idCurso, idMateria);
    }

    public Materia[] listarMateriasDoCurso(int idCurso) {
        return cursoMateriaService.listarMateriasDoCurso(idCurso);
    }

    public void alterarCurso(int idCurso, String nome, String codigo, String descricao, double mensalidade, int quantidadeSemestre, Estados estado, Integer idCoordenador, int[] idMaterias) {
        Curso curso = bancoDados.getTabelaCurso().buscarPorID(idCurso);

        if (curso == null) {
            throw new IllegalArgumentException("Curso não encontrado");
        }
        if (nome != null && nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome é obrigatorio preencher");
        }
        if (mensalidade <= 0) {
            throw new IllegalArgumentException("Mensalidade invalida");
        }
        if (estado == null) {
            throw new IllegalArgumentException("Estado invalido");
        }

        curso.setNome(nome);
        curso.setCodigo(codigo);
        curso.setDataAlteracao(LocalDate.now());
        curso.setDescricao(descricao);
        curso.setMensalidade(mensalidade);
        curso.setQuantidadeSemestres(quantidadeSemestre);
        curso.setEstado(estado);
        if (idCoordenador != null) {
            curso.setIdCoordenador(idCoordenador);
        }
        if(estado == Estados.ATIVO){
            curso.setEstado(estado);
        } else{
            remover(curso.getID());
        }

        Materia[] materiasAntigas = listarMateriasDoCurso(idCurso);
        for (int idMateriaNova : idMaterias) {

            boolean existe = false;

            for (Materia materiaAntiga : materiasAntigas) {

                if (materiaAntiga.getID() == idMateriaNova) {
                    existe = true;
                    break;
                }
            }

            if (!existe) {
                adicionarMateria(idCurso, idMateriaNova);
            }
        }
        for (Materia materiaAntiga : materiasAntigas) {

            boolean aindaExiste = false;

            for (int idMateriaNova : idMaterias) {

                if (materiaAntiga.getID() == idMateriaNova) {
                    aindaExiste = true;
                    break;
                }
            }

            if (!aindaExiste) {
                removerMateria(idCurso, materiaAntiga.getID());
            }
        }
    }

    public void alterarCursoNome(int idCurso, String novoNome) {
        Curso curso = bancoDados.getTabelaCurso().buscarPorID(idCurso);

        curso.setNome(novoNome);
    }

    public void alterarCursoMensalidade(int idCurso, double novaMensalidade) {
        Curso curso = bancoDados.getTabelaCurso().buscarPorID(idCurso);

        curso.setMensalidade(novaMensalidade);
    }

    public void alterarQuantidadeSemestre(int idCurso, int quantidadeSemestre) {
        Curso curso = bancoDados.getTabelaCurso().buscarPorID(idCurso);
        if (curso.getQuantidadeSemestres() > quantidadeSemestre) {
            Materia[] materiaAchadas = listarMateriasDoCurso(idCurso);
            int materiasRemovidas = 0;
            for (Materia materia : materiaAchadas) {
                if (curso.getQuantidadeSemestres() - materiasRemovidas <= quantidadeSemestre) {
                    break;
                }

                CursoMateria cursoMateria = bancoDados.getTabelaCursoMateria().buscar(idCurso, materia.getID());
                bancoDados.getTabelaCursoMateria().remover(cursoMateria);
                materiasRemovidas++;
            }
        }
        curso.setQuantidadeSemestres(quantidadeSemestre);
    }

    public void alterarQuantidadeSemestre(int idCurso, int quantidadeSemestre, Materia[] materiasMantem) {
        Curso curso = bancoDados.getTabelaCurso().buscarPorID(idCurso);
        if (curso.getQuantidadeSemestres() > quantidadeSemestre) {
            CursoMateria[] materiasRemover = bancoDados.getTabelaCursoMateria().buscarMateriasPeloCurso(curso.getID());
            bancoDados.getTabelaCursoMateria().remover(materiasRemover);
            for (Materia materia : materiasMantem) {
                bancoDados.getTabelaCursoMateria().adicionar(new CursoMateria(bancoDados.gerarIdCursoMateria(), idCurso, materia.getID()));

            }
        }

    }

    public void alterarMaterias(int idCurso, int idMateriaAntiga, int idMateriaNova) {
        CursoMateria cursoMateriaRemovido = bancoDados.getTabelaCursoMateria().buscar(idCurso, idMateriaAntiga);
        bancoDados.getTabelaCursoMateria().remover(cursoMateriaRemovido);

        bancoDados.getTabelaCursoMateria().adicionar(new CursoMateria(bancoDados.gerarIdCursoMateria(), idCurso, idMateriaNova));
    }

    public boolean existeCurso() {
        if (bancoDados.getTabelaCurso().listar().length > 0) {
            return true;
        }
        return false;
    }

    public int quantidadeCursosAtivos() {
        return bancoDados.getTabelaCurso().quantidadeAtivos();
    }

    public int quantidadeCursosInativos() {
        return bancoDados.getTabelaCurso().quantidadeInativos();
    }

    public int quantidadeCursos() {
        return bancoDados.getTabelaCurso().quantidadeTotal();
    }

    public int quantidadeAlunoMatriculadosCursoAtivo() {
        int quantidade = 0;
        for (Aluno aluno : bancoDados.getTabelaAluno().listar()) {
            if (aluno == null) {
                continue;
            }

            if (buscar(aluno.getIdCurso()).getEstado() == Estados.ATIVO) {
                quantidade++;
            }

        }
        return quantidade;
    }

    public int quantidadeAlunoMatriculadoCurso(int idCurso) {
        int quantidade = 0;
        for (Aluno aluno : bancoDados.getTabelaAluno().listarTodos()) {
            if (aluno == null) {
                continue;
            }

            if (aluno.getIdCurso() == idCurso) {
                quantidade++;
            }
        }
        return quantidade;
    }

    public int quantidadeAlunoFormadosCurso(int idCurso) {
        int quantidade = 0;
        for (Aluno aluno : bancoDados.getTabelaAluno().listarTodos()) {
            if (aluno == null) {
                continue;
            }

            if (aluno.getIdCurso() == idCurso && aluno.isFormado() == true) {
                quantidade++;
            }
        }
        return quantidade;
    }

    public Professor pegarCoodernadorCurso(int idCurso) {
        Integer idProfessor = bancoDados.getTabelaCurso().buscarPorID(idCurso).getIdCoordenador();
        if (idProfessor == null) {
            return null;
        } else {
            return bancoDados.getTabelaProfessor().buscarPorID(idProfessor);
        }
    }

    public int totalCargaHorariaCurso(int idCurso) {
        int cargaHoraria = 0;
        for (Materia materia : cursoMateriaService.listarMateriasDoCurso(idCurso)) {
            cargaHoraria += materia.getCargaHoraria();
        }
        return cargaHoraria;
    }

}
