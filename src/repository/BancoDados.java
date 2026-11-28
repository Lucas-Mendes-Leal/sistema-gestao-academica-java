package repository;

import java.io.InputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class BancoDados implements Serializable {
    private static final long serialVersionUID = 1L;

    private int proximoIdCurso;
    private int proximoIdMateria;
    private int proximoIdProfessor;
    private int proximoIdAluno;
    private int proximoIdSemestre;
    private int proximoIdMateriaSemestre;

    private int proximoIdCursoMateria;
    private int proximoIdProfessorMateriaSemestre;
    private int proximoIdAlunoMateriaSemestre;
    private int proximoIdAula;

    

    private CursoRepository tabelaCurso = new CursoRepository();
    private MateriaRepository tabelaMateria = new MateriaRepository();
    private CursoMateriaRepository tabelaCursoMateria = new CursoMateriaRepository();
    private AlunoRepository tabelaAluno = new AlunoRepository();
    private ProfessorRepository tabelaProfessor = new ProfessorRepository();
    private SemestreRepository tabelaSemestre = new SemestreRepository();
    private MateriaSemestreRepository tabelaMateriaSemestre = new MateriaSemestreRepository();
    private ProfessorMateriaSemesteRepository tabelaProfessorMateriaSemeste = new ProfessorMateriaSemesteRepository();
    private AlunoMateriaSemestreRepository tabelaAlunoMateriaSemestre = new AlunoMateriaSemestreRepository();
    private AulaRepository tabelaAula = new AulaRepository();

    public CursoRepository getTabelaCurso() {
        return tabelaCurso;
    }

    public MateriaRepository getTabelaMateria() {
        return tabelaMateria;
    }

private static File obterDiretorioBase() {
        try {
            File local = new File(
                    BancoDados.class.getProtectionDomain()
                            .getCodeSource()
                            .getLocation()
                            .toURI()
            );
            return local.isFile() ? local.getParentFile() : local;
        } catch (Exception e) {
            return new File(System.getProperty("user.dir"));
        }
    }
    private static File obterArquivoBanco() {
        File base = obterDiretorioBase();
        // 1. Procura src/dados/banco.dat subindo a partir de build/classes, dist/ ou bin/
        File atual = base;
        for (int i = 0; i < 4 && atual != null; i++) {
            File emSrcDados = new File(atual, "src" + File.separator + "dados" + File.separator + "banco.dat");
            if (emSrcDados.exists()) {
                return emSrcDados;
            }
            atual = atual.getParentFile();
        }
        // 2. Se ainda nao existir banco.dat mas estiver dentro do projeto (pasta src/), salva em src/dados/banco.dat
        atual = base;
        for (int i = 0; i < 4 && atual != null; i++) {
            File pastaSrc = new File(atual, "src");
            if (pastaSrc.isDirectory()) {
                return new File(pastaSrc, "dados" + File.separator + "banco.dat");
            }
            atual = atual.getParentFile();
        }
        // 3. Caso esteja rodando um .jar avulso fora do projeto, salva em dados/banco.dat ao lado do .jar
        return new File(base, "dados" + File.separator + "banco.dat");
    }
    /**
     * Salva todos os objetos em um arquivo chamado banco.dat, no caso todas as
     * classes que implementam Serializable
     */
    public void salvar() {
        try {
            File arquivo = obterArquivoBanco();
            File pasta = arquivo.getParentFile();
            if (pasta != null && !pasta.exists()) {
                pasta.mkdirs();
            }
            try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(arquivo))) {
                out.writeObject(this);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    /**
     * Carrega o arquivo e os objetos salvos no banco de dados
     */
    public static BancoDados carregar() {
        try {
            File arquivo = obterArquivoBanco();
            if (arquivo.exists()) {
                try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(arquivo))) {
                    return (BancoDados) in.readObject();
                }
            }
            // Fallback para .jar avulso: tenta carregar o banco inicial empacotado dentro do .jar
            try (InputStream recurso = BancoDados.class.getResourceAsStream("/dados/banco.dat")) {
                if (recurso != null) {
                    try (ObjectInputStream in = new ObjectInputStream(recurso)) {
                        return (BancoDados) in.readObject();
                    }
                }
            }
            return new BancoDados();
        } catch (Exception e) {
            e.printStackTrace();
            return new BancoDados();
        }
    }

    public int gerarIdCurso() {
        proximoIdCurso++;
        return proximoIdCurso;
    }

    public int gerarIdMateria() {
        proximoIdMateria++;
        return proximoIdMateria;
    }

    public int gerarIdProfessor() {
        proximoIdProfessor++;
        return proximoIdProfessor;
    }

    public int gerarIdAluno() {
        proximoIdAluno++;
        return proximoIdAluno;
    }

    public int gerarIdSemestre(){
        proximoIdSemestre++;
        return proximoIdSemestre;
    }

    public int gerarIdMateriaSemestre(){
        proximoIdMateriaSemestre++;
        return proximoIdMateriaSemestre;
    }

    public int gerarIdCursoMateria(){
        proximoIdCursoMateria++;
        return proximoIdCursoMateria;
    }

    public int gerarIdProfessorMateriaSemestre(){
        proximoIdProfessorMateriaSemestre++;
        return proximoIdProfessorMateriaSemestre;
    }

    public int gerarIdAlunoMateriaSemestre(){
        proximoIdAlunoMateriaSemestre++;
        return proximoIdAlunoMateriaSemestre;
    }

    public int gerarIdAula(){
        proximoIdAula++;
        return proximoIdAula;
    }


    public CursoMateriaRepository getTabelaCursoMateria() {
        return tabelaCursoMateria;
    }

    public AlunoRepository getTabelaAluno() {
        return tabelaAluno;
    }

    public ProfessorRepository getTabelaProfessor() {
        return tabelaProfessor;
    }

    public SemestreRepository getTabelaSemestre() {
        return tabelaSemestre;
    }

    public MateriaSemestreRepository getTabelaMateriaSemestre() {
        return tabelaMateriaSemestre;
    }

    public ProfessorMateriaSemesteRepository getTabelaProfessorMateriaSemeste() {
        return tabelaProfessorMateriaSemeste;
    }

    public AlunoMateriaSemestreRepository getTabelaAlunoMateriaSemestre() {
        return tabelaAlunoMateriaSemestre;
    }

    public AulaRepository getTabelaAula() {
        return tabelaAula;
    }
    
    
    

    
}
