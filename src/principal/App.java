package principal;



import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Scanner;

import enums.Campus;
import enums.DiaSemana;
import enums.SemestrePeriodo;
import model.bidirecional.CursoMateria;
import model.entidades.Aluno;
import model.entidades.Professor;
import model.universidade.Curso;
import model.universidade.Materia;
import model.universidade.MateriaSemestre;
import model.universidade.Semestre;
import model.universidade.aulas.Aula;
import model.universidade.aulas.AulaEad;
import model.universidade.aulas.AulaPresencial;
import repository.BancoDados;
import repository.CursoRepository;
import repository.MateriaRepository;
import service.AlunoService;
import service.AulaService;
import service.CursoService;
import service.MateriaSemestreService;
import service.MateriaService;
import service.ProfessorService;
import service.SemestreService;
import utils.Ler;
import utils.Lista;
import view.frame.TelaPrincipal;

public class App {
//    static BancoDados bancoDados = BancoDados.carregar();
//    static CursoService cursoService = new CursoService(bancoDados);
//    static MateriaService materiaService = new MateriaService(bancoDados);
//    static AlunoService alunoService = new AlunoService(bancoDados);
//    static ProfessorService professorService = new ProfessorService(bancoDados);
//    static SemestreService semestreService = new SemestreService(bancoDados);
//    static MateriaSemestreService materiaSemestreService = new MateriaSemestreService(bancoDados);
//    static AulaService aulaService = new AulaService(bancoDados);

    public static void main(String[] args) throws Exception {
        BancoDados bancoDados = BancoDados.carregar();
        
        AppContexto contexto = new AppContexto(bancoDados);
        TelaPrincipal telaPrincipal = new TelaPrincipal(contexto);
        
        telaPrincipal.setVisible(true);
        
//        menuPrincipal();
    }

//    public static void menuPrincipal() {
//        boolean continuarMenuPrincipal = true;
//        do {
//
//            System.out.println("--------- MENU PRINCIPAL -----------");
//            System.out.println("(0) - Semestre");
//            System.out.println("(1) - Aluno");
//            System.out.println("(2) - Professor");
//            System.out.println("(3) - Curso");
//            System.out.println("(4) - Materia");
//            System.out.println("(5) - Sair");
//            int escolhaMenuPrincipal = Ler.lerInt();
//
//            switch (escolhaMenuPrincipal) {
//                case 0:
//                    menuSemestre();
//                    break;
//                case 1:
//                    menuAluno();
//                    break;
//                case 2:
//                    menuProfessor();
//                    break;
//                case 3:
//                    menuCurso();
//                    break;
//                case 4:
//                    menuMateria();
//                    break;
//                case 5:
//                    bancoDados.salvar();
//                    continuarMenuPrincipal = false;
//                default:
//                    break;
//            }
//
//        } while (continuarMenuPrincipal);
//    }
//
//    
//
//
//
//
//
//
//
//    
//    public static void menuSemestre(){
//        boolean continuarMenuSemestre = true;
//        do {
//            System.out.println("---------------- MENU SEMESTRE ----------------");
//            System.out.println("(1) - Cadastrar novo semestre");
//            System.out.println("(2) - Definir semestre atual");
//            System.out.println("(3) - Ver semestre atual");
//            System.out.println("(4) - Listar todos os semestres");
//            System.out.println("(5) - Gerar automaticamente as Materias do semestre atual");
//            System.out.println("(6) - listar os cursos e materias do semestre atual");
//            System.out.println("(7) - Gerenciar Materias do semestre");
//            System.out.println("(8) - Encerrar Semestre atual");
//            System.out.println("(9) - Sair menu semestre");
//            int escolhaMenuCurso = Ler.lerInt();
//
//            switch (escolhaMenuCurso) {
//                case 1:
//                    menuSemestreCadastrar();
//                    break;
//                case 2:
//                    menuSemestreDefinirAtual();
//                    break;
//                case 3:
//                    menuSemestreVerAtual();
//                    break;
//                case 4:
//                    menuSemestreListarTodos();
//                    break;
//                case 5:
//                    menuSemestreInciarMaterias();
//                    break;
//                case 6:
//                    menuSemestreListarMaterias();
//                    break;
//                case 7:
//                    menuSemestreGerenciarMateria();
//                    break;
//                case 8:
//                    continuarMenuSemestre = false;
//                    break;
//                default:
//                    break;
//            }
//        } while (continuarMenuSemestre);
//    }
//
//    public static void menuSemestreCadastrar(){
//        System.out.println("Digite o Ano do semestre");
//        int anoSemestre = Ler.lerInt();
//        System.out.println("Escolha o perido do semestre pelo ID");
//        for (SemestrePeriodo periodo : SemestrePeriodo.values()) {
//            System.out.println("ID: "+periodo.getId()+" | Periodo: "+periodo.getNome());
//            System.out.println("\t Data de inicio: "+periodo.getDataInicio()+" |  Data de encerramento: "+periodo.getDataFim());
//        }
//        int periodoSemestre = Ler.lerInt();
//        System.out.println();
//
//        semestreService.cadastrarSemestre(anoSemestre, SemestrePeriodo.buscarPorID(periodoSemestre));
//    }
//
//    public static void menuSemestreDefinirAtual(){
//        System.out.println("Digite o ID do semestre que você quer definir como atual");
//        System.out.println("\nSemestre atual ativo: ");
//        for (Semestre semestre : semestreService.listar()) {
//            System.out.println("ID: "+semestre.getID()+ " | Ano: "+semestre.getAno()+ " | Periodo: "+semestre.getPeriodo().name() + " | Estado Atual: "+semestre.getEstado());
//        }
//        System.out.println("\n Semestres inativos: ");
//        for (Semestre semestre : semestreService.listarInativos()) {
//            System.out.println("ID: "+semestre.getID()+ " | Ano: "+semestre.getAno()+ " | Periodo: "+semestre.getPeriodo().name() + " | Estado Atual: "+semestre.getEstado());
//        }
//        int semestreAtual = Ler.lerInt();
//
//        semestreService.alterarSemestreAtual(semestreAtual);
//
//    }
//
//    public static void menuSemestreVerAtual(){
//        int contador = 0;
//        for (Semestre semestre : semestreService.listar()) {
//            System.out.println("ID: "+semestre.getID()+ " | Ano: "+semestre.getAno()+ " | Periodo: "+semestre.getPeriodo().name() + " | Estado Atual: "+semestre.getEstado());
//            contador++;
//        }
//        if(contador == 0){
//            System.out.println("Não há no momento nenhum semestre ativo, cadestre um semestre e defina um semestre atual!!!!");
//        }
//    }
//
//    public static void menuSemestreListarTodos(){
//        System.out.println("\n----------------- Listando todos os semestres ----------------");
//        for (Semestre semestre : semestreService.listarTodos()) {
//            System.out.println("ID: "+semestre.getID()+ " | Ano: "+semestre.getAno()+ " | Periodo: "+semestre.getPeriodo().name() + " | Estado Atual: "+semestre.getEstado());
//        }
//    }
//
//    public static void menuSemestreInciarMaterias(){
//        for (Semestre semestre : semestreService.listar()) {
//            materiaSemestreService.gerarMateriaSemestre(semestre.getID());
//        }
//    }
//
//    public static void menuSemestreListarMaterias(){
//        if(!semestreService.existeSemestreAtivo()){
//            return;
//        }
//        System.out.println("\n----------------- Listando todos as materias do semestre ----------------");
//        System.out.println("--------- Semestre atual -----------");
//        Semestre semestreAtivo = semestreService.pegarSemestreAtivo();
//
//        System.out.println("ID: "+semestreAtivo.getID()+ " | Ano: "+semestreAtivo.getAno()+ " | Periodo: "+semestreAtivo.getPeriodo().name() + " | Estado Atual: "+semestreAtivo.getEstado());
//        
//        for(MateriaSemestre ms : materiaSemestreService.listarPeloSemestre(semestreAtivo.getID())){
//
//            Materia materia = materiaService.buscar(ms.getIdMateria());
//            Curso[] cursosDaMateria = materiaService.listarCursoDaMateria(materia.getID());
//            String cursos = "";
//            for (Curso curso : cursosDaMateria) {
//                cursos += curso.getNome()+", ";
//            }
//            System.out.println("ID materia: "+materia.getID()+ " | Nome materia: "+materia.getNome()+ " | Cursos: "+cursos);
//        }
//    }
//
//    public static void informacaoMateriaSemestreBasico(){
//        for (MateriaSemestre materiaSemestre : materiaSemestreService.listarPeloSemestre(semestreService.pegarSemestreAtivo().getID())) {
//            System.out.println("ID: "+materiaSemestre.getID() + "| Nome: "+materiaSemestre.getNome());
//        }
//    }
//    public static void menuSemestreGerenciarMateria(){
//        boolean continuarMenuSemestre = true;
//        do {
//            System.out.println("---------------- MENU GERENCIAR MATERIAS DO SEMESTRE ----------------");
//            System.out.println("(1) - Gerar Materia para o semestre atual");
//            System.out.println("(2) - Atributir professor a materia");
//            System.out.println("(3) - Atribuir aluno a materia");
//            System.out.println("(4) - Listar alunos e professores de uma materia");
//            System.out.println("(5) - Adicionar aulas a materia do semestre");
//            System.out.println("(6) - Listar as aulas de uma materia do semestre");
//            System.out.println("(7) - alterar materia do semestre");
//            System.out.println("(8) - Sair menu Materia do semestre");
//            int escolhaMenuMateriaSemestre = Ler.lerInt();
//
//            switch (escolhaMenuMateriaSemestre) {
//                case 1:
//                    break;
//                case 2:
//                    menuMateriaSemestreAtribuirProfessor();
//                    break;
//                case 3:
//                    menuMateriaSemestreAtribuirAluno();
//                    break;
//                case 4:
//                    menuMateriaSemestreListarAlunoProfessor();
//                    break;
//                case 5:
//                    menuMateriaSemestreAdicionarAula();
//                    break;
//                case 6:
//                    menuMateriaSemestreListarAula();
//                    break;
//                case 7:
//                    
//                    break;
//                case 8:
//                    continuarMenuSemestre = false;
//                    break;
//                default:
//                    break;
//            }
//        } while (continuarMenuSemestre);
//    }
//
//    public static void menuMateriaSemestreAtribuirProfessor(){
//        System.out.println("Digite o ID da materia do semestre que deseja atributir professor");
//        informacaoMateriaBasico();
//        int idMateriaSemestre = Ler.lerInt();
//
//        System.out.println("Digite o ID do professor que deseja atributir a materia");
//        for (Professor professor : professorService.listar()) {
//            System.out.println("ID: "+professor.getID()+ " | Nome: "+professor.getNome()+ "| \n\tFormação: "+professor.getFormacao());
//        }
//        int idProfessor = Ler.lerInt();
//
//        materiaSemestreService.adicionarProfessor(idProfessor, idMateriaSemestre);
//    }
//
//    public static void menuMateriaSemestreAtribuirAluno(){
//        System.out.println("Digite o ID da materia do semestre que deseja atributir aluno");
//        informacaoMateriaBasico();
//        int idMateriaSemestre = Ler.lerInt();
//
//        System.out.println("Digite o ID do aluno que deseja atributir a materia");
//        for (Aluno aluno : alunoService.listar()) {
//            System.out.println("ID: "+aluno.getID()+ " | Nome: "+aluno.getNome()+ "| \n\tCurso: "+cursoService.buscar(aluno.getIdCurso()).getNome());
//        }
//        int idProfessor = Ler.lerInt();
//
//        materiaSemestreService.adicionarAluno(idProfessor, idMateriaSemestre);
//    }
//
//    public static void menuMateriaSemestreListarAlunoProfessor(){
//        System.out.println("Digite o ID da materia do semestre que deseja ver os professores e aluno");
//        informacaoMateriaSemestreBasico();
//        int idMateriaSemestre = Ler.lerInt();
//
//        System.out.println("-------- Professores da materia -------------");
//        for (Professor professor : materiaSemestreService.listarProfessorDaMateriaSemestre(idMateriaSemestre)) {
//            if(professor == null){
//                continue;
//            }
//            System.out.println("ID: "+professor.getID()+" | Nome: "+professor.getNome());
//        }
//        System.out.println("\n------------- Alunos da Materia ----------");
//        for (Aluno aluno : materiaSemestreService.listarAlunosDaMateriaSemestre(idMateriaSemestre)) {
//            System.out.println("ID: "+aluno.getID()+ " | Nome: "+aluno.getNome());
//        }
//    }
//
//    public static void menuMateriaSemestreAdicionarAula(){
//        System.out.println("Digite o ID da materia do semestre que deseja adicionar aula");
//        informacaoMateriaSemestreBasico();
//        int idMateriaSemestre = Ler.lerInt();
//
//        System.out.println("Defina se a aula vai ser online ou presencial");
//        System.out.println("(1) - Presencial");
//        System.out.println("(2) - Online/Ead");
//
//
//        System.out.println("Defina qual professor da materia sera responsavel pela aula pelo ID");
//        for (Professor professor : materiaSemestreService.listarProfessorDaMateriaSemestre(idMateriaSemestre)) {
//            System.out.println("ID: "+professor.getID()+ "| Nome: "+professor.getNome()+ " | Formação: "+professor.getFormacao());
//        }
//        int idProfessor = Ler.lerInt();
//
//        System.out.println("Escolha o dia da semana que ocorrera a aula pelo numero");
//        for (DiaSemana diaSemana : DiaSemana.values()) {
//            System.out.println("N°: "+diaSemana.getID()+" "+diaSemana.getNome());
//        }
//        int idDiaSemana = Ler.lerInt();
//
//        System.out.println("Digite o horario que começa a aula(Formato: HH:MM)");
//        LocalTime horarioInicio = Ler.lerHorario();
//
//        System.out.println("Digite o horario que termina a aula(Formato: HH:MM)");
//        LocalTime horarioFim = Ler.lerHorario();
//
//
//        int escolhaModalidade = Ler.lerInt();
//        switch (escolhaModalidade) {
//            case 1:
//                System.out.println("Digite o N° do andar que Ocorrera a aula");
//                String sala = Ler.lerString();
//                
//                System.out.println("Digite o n° da sala que Ocorrera a aula");
//                String andar = Ler.lerString();
//
//                aulaService.cadastrarAulaPresencial(idMateriaSemestre, idProfessor, idDiaSemana, horarioInicio, horarioFim, sala, andar);
//                break;
//            case 2:
//                System.out.println("Digite a plataforma onde ocorrera a aula");
//                String plataforma = Ler.lerString();
//
//                System.out.println("Digite o link da sala onde ocorrera a aula");
//                String linkAcesso = Ler.lerString();
//
//                System.out.println("Digite qual vai ser o  codigo de acesso da aula");
//                String codigoAcesso = Ler.lerString();
//
//                aulaService.cadastrarAulaEad(idMateriaSemestre, idProfessor, idDiaSemana, horarioInicio, horarioFim, plataforma, linkAcesso, codigoAcesso);
//                break;
//            default:
//                System.out.println("Escolha invaldia");
//                break;
//        }
//    } 
//
//    public static void menuMateriaSemestreListarAula(){
//        System.out.println("Digite o ID da materia do semestre que deseja ver aulas");
//        informacaoMateriaSemestreBasico();
//        int idMateriaSemestre = Ler.lerInt();
//
//        for (Aula aula : aulaService.listarAulasDaMateria(idMateriaSemestre)) {
//            System.out.println("ID Aula: "+aula.getID());
//            System.out.println("Dia da semana que ocorre: "+aula.getDiaSemana().name());
//            System.out.println("Professor responsavel: "+professorService.buscar(aula.getIdProfessor()).getNome());
//            System.out.println("Horario estimado que começa: " +aula.getHorarioInicio());
//            System.out.println("Horario estimada que termina: "+aula.getHorarioFim());
//            
//            if(aula instanceof AulaPresencial){
//                AulaPresencial aulaPresencial = (AulaPresencial) aula;
//
//                System.out.println("Andar: "+aulaPresencial.getAndar());
//                System.out.println("Sala: "+aulaPresencial.getSala());
//            } else if(aula instanceof AulaEad){
//                AulaEad aulaEad = (AulaEad) aula;
//
//                System.out.println("Plataforma para acessar a aula: "+aulaEad.getPlataforma());
//                System.out.println("Link de acesso: "+aulaEad.getCodigoAcesso());
//                System.out.println("Codigo para acessar a aula: "+aulaEad.getCodigoAcesso());
//            }
//        }
//
//    }
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//    public static void menuAluno() {
//        boolean continuarMenuAluno = true;
//        do {
//            System.out.println("---------------- MENU ALUNO ----------------");
//            System.out.println("(1) - Cadastrar novo aluno");
//            System.out.println("(2) - Remover aluno existente");
//            System.out.println("(3) - Alterar aluno");
//            System.out.println("(4) - Listar alunos");
//            System.out.println("(5) - Sair menu aluno");
//            int escolhaMenuCurso = Ler.lerInt();
//
//            switch (escolhaMenuCurso) {
//                case 1:
//                    menuAlunoCadastrar();
//                    break;
//                case 2:
//                    menuAlunoRemover();
//                    break;
//                case 3:
//                    menuAlunoAlterar();
//                    break;
//                case 4:
//                    menuAlunoListar();
//                    break;
//                case 5:
//                    continuarMenuAluno = false;
//                    break;
//                default:
//                    break;
//            }
//        } while (continuarMenuAluno);
//    }
//
//    public static void menuAlunoCadastrar(){
//        if(!cursoService.existeCurso()){
//            System.out.println("\n=======================");
//            System.out.println("Cadastre um curso primeiro!!!");
//            System.out.println("=======================\n");
//            return;
//        }
//
//        System.out.println("\n------------------- Cadastro aluno ----------------");
//        System.out.println("Digite o nome do aluno: ");
//        String nome = Ler.lerString();
//        System.out.println("Escolha o campus do aluno");
//        for (Campus campu : Campus.values()) {
//            System.out.println("ID: "+campu.getID()+ " | nome: "+campu.getNome());
//        }
//        int escolhaCampu = Ler.lerInt();
//        System.out.println("Escolha o curso que o aluno vai cursar");
//        for (Curso curso : cursoService.listar()) {
//            System.out.println("ID: "+curso.getID()+ " | Nome: "+curso.getNome());
//        }
//        int escolhaCurso = Ler.lerInt();
//
//        Campus campusEscolhido = Campus.buscarID(escolhaCampu);
//
//        alunoService.cadastrarAluno(nome, campusEscolhido, escolhaCurso);
//    }
//
//    public static void menuAlunoListar(){
//        if(!alunoService.existeAluno()){
//            System.out.println("\n=======================");
//            System.out.println("Nenhum aluno cadastrado ou ativo!!!");
//            System.out.println("=======================\n");
//            return;
//        }
//
//        System.out.println("------------------- LISTANDO ALUNOS --------------");
//        for (Aluno aluno : alunoService.listar()) {
//            System.out.println("=====================");
//            System.out.println("Nome: "+aluno.getNome());
//            System.out.println("Email: "+aluno.getEmail());
//            System.out.println("Campus: "+aluno.getCampus().getNome());
//
//            Curso cursoAluno = cursoService.buscar(aluno.getIdCurso());
//            System.out.println("Curso: "+cursoAluno.getNome());
//        }
//    }
//
//    public static void menuAlunoRemover(){
//        if(!alunoService.existeAluno()){
//            System.out.println("\n=======================");
//            System.out.println("Nenhum aluno cadastrado ou ativo!!!");
//            System.out.println("=======================\n");
//            return;
//        }
//
//        System.out.println("Digite o ID do aluno que deseja remover");
//        for (Aluno aluno : alunoService.listar()) {
//            System.out.println("ID: "+aluno.getID()+ " | Nome: "+aluno.getNome());
//        }
//        int idAluno = Ler.lerInt();
//
//        alunoService.remover(idAluno);
//    }
//
//    public static void menuAlunoAlterar(){
//        if(!alunoService.existeAluno()){
//            System.out.println("\n=======================");
//            System.out.println("Nenhum aluno cadastrado ou ativo!!!");
//            System.out.println("=======================\n");
//            return;
//        }
//
//        boolean continuarMenuAlterarAluno = true;
//        do {
//
//            System.out.println("---------------- MENU ALTERAR ALUNO ----------------");
//            System.out.println("(1) - Alterar nome");
//            System.out.println("(2) - Alterar campus");
//            System.out.println("(3) - Alterar curso");
//            System.out.println("(4) - Sair do menu aluno");
//            int escolhaMenu = Ler.lerInt();
//
//            switch (escolhaMenu) {
//                case 1:
//                    System.out.println("Digite o ID do aluno que deseja alterar");
//                    for (Aluno aluno : alunoService.listar()) {
//                        System.out.println("ID: "+aluno.getID()+" | Nome: "+aluno.getNome());
//                    }
//                    int escolhaAlunoNome = Ler.lerInt();
//
//                    System.out.println("Digite o novo nome");
//                    String novoNovo = Ler.lerString();
//
//                    alunoService.alterarNome(escolhaAlunoNome, novoNovo);
//                    break;
//                case 2:
//                    System.out.println("Digite o ID do aluno que deseja alterar");
//                    for (Aluno aluno : alunoService.listar()) {
//                        System.out.println("ID: "+aluno.getID()+" | Nome: "+aluno.getNome());
//                    }
//                    int escolhaAlunoCampus = Ler.lerInt();
//
//                    System.out.println("Digite o ID do campus que deseja para substituir o atual");
//                    for (Campus campus : Campus.values()) {
//                        System.out.println("ID: "+campus.getID()+" | Nome: "+campus.getNome());
//                    }
//                    int escolhaNovoCampus = Ler.lerInt();
//
//                    alunoService.alterarCampus(escolhaAlunoCampus, escolhaNovoCampus);
//                    break;
//                case 3:
//                    System.out.println("Digite o ID do aluno que deseja alterar");
//                    for (Aluno aluno : alunoService.listar()) {
//                        System.out.println("ID: "+aluno.getID()+" | Nome: "+aluno.getNome());
//                    }
//                    int escolhaAlunoCurso = Ler.lerInt();
//
//                    System.out.println("Digite o ID do curso que deseja para substituir o atual");
//                    for (Curso curso : cursoService.listar()) {
//                        System.out.println("ID: "+curso.getID()+" | Nome: "+curso.getNome());
//                    }
//                    int escolhaNovoCurso = Ler.lerInt();
//
//                    alunoService.alterarCurso(escolhaAlunoCurso, escolhaNovoCurso);
//                    break;
//                case 4:
//                    continuarMenuAlterarAluno = false;
//                    break;
//                default:
//                    break;
//            }
//
//        } while(continuarMenuAlterarAluno);
//    }
//
//
//
//
//
//
//
//
//
//
//    public static void menuProfessor() {
//        boolean continuarMenuProfessor = true;
//        do {
//            System.out.println("---------------- MENU PROFESSOR ----------------");
//            System.out.println("(1) - Cadastrar novo professor");
//            System.out.println("(2) - Remover professor existente");
//            System.out.println("(3) - Alterar professor");
//            System.out.println("(4) - Listar professores");
//            System.out.println("(5) - Sair menu professor");
//            int escolhaMenuProfessor = Ler.lerInt();
//
//            switch (escolhaMenuProfessor) {
//                case 1:
//                    menuProfessorCadastrar();
//                    break;
//                case 2:
//                    menuProfessorRemover();
//                    break;
//                case 3:
//                    menuProfessorAlterar();
//                    break;
//                case 4:
//                    menuProfessorListar();
//                    break;
//                case 5:
//                    continuarMenuProfessor = false;
//                    break;
//                default:
//                    break;
//            }
//        } while (continuarMenuProfessor);
//    }
//
//    public static void menuProfessorCadastrar(){
//        System.out.println("Qual o nome do professor");
//        String nome = Ler.lerString();
//
//        System.out.println("Qual a formação academica do professor");
//        String formacao = Ler.lerString();
//
//        System.out.println("Qual a data de contratação (formato: yyyy-mm-dd)");
//        LocalDate dataContratacao = Ler.lerData();
//
//
//        professorService.cadastroProfessor(nome, formacao, dataContratacao);
//    }
//    public static void menuProfessorAlterar(){
//        if(!professorService.existeProfessor()){
//            System.out.println("\n=======================");
//            System.out.println("Nenhum professor cadastrado ou ativo!!!");
//            System.out.println("=======================\n");
//            return;
//        }
//
//        boolean continuarMenuAlterarProfessor = true;
//        do {
//
//            System.out.println("---------------- MENU ALTERAR PROFESSOR ----------------");
//            System.out.println("(1) - Alterar nome");
//            System.out.println("(2) - Alterar formacao");
//            System.out.println("(4) - Sair do menu aluno");
//            int escolhaMenu = Ler.lerInt();
//
//            switch (escolhaMenu) {
//                case 1:
//                    System.out.println("Digite o ID do Professor que deseja alterar");
//                    for (Professor professor : professorService.listar()) {
//                        System.out.println("ID: "+professor.getID()+" | Nome: "+professor.getNome());
//                    }
//                    int escolhaProfessorNome = Ler.lerInt();
//
//                    System.out.println("Digite o novo nome");
//                    String professorNovoNome = Ler.lerString();
//
//                    professorService.alterarNome(escolhaProfessorNome, professorNovoNome);
//                    break;
//                case 2:
//                    System.out.println("Digite o ID do Professor que deseja alterar");
//                    for (Professor professor : professorService.listar()) {
//                        System.out.println("ID: "+professor.getID()+" | Nome: "+professor.getNome());
//                    }
//                    int escolhaProfessorFormacao = Ler.lerInt();
//
//                    System.out.println("Digite a nova formação do professor");
//                    String professorNovoFormacao = Ler.lerString();
//
//                    professorService.alterarFormacao(escolhaProfessorFormacao, professorNovoFormacao);
//                    break;
//                case 3:
//                    break;
//                default:
//                    break;
//            }
//        } while(continuarMenuAlterarProfessor);
//    }
//    public static void menuProfessorRemover(){
//        if(!professorService.existeProfessor()){
//            System.out.println("\n=======================");
//            System.out.println("Nenhum professor cadastrado ou ativo!!!");
//            System.out.println("=======================\n");
//            return;
//        }
//
//        System.out.println("Digite o ID do professor que deseja remover");
//        for (Professor professor : professorService.listar()) {
//            System.out.println("ID: "+professor.getID()+ " | Nome: "+professor.getNome());
//        }
//        int idProfessor = Ler.lerInt();
//
//        professorService.remover(idProfessor);
//    }
//
//
//    public static void menuProfessorListar(){
//        if(!professorService.existeProfessor()){
//            System.out.println("\n=======================");
//            System.out.println("Nenhum professor cadastrado ou ativo!!!");
//            System.out.println("=======================\n");
//            return;
//        }
//
//        System.out.println("------------------- LISTANDO PROFESSORES --------------");
//        for (Professor professor : professorService.listar()) {
//            if (professor == null) {
//                continue;
//            }
//
//            System.out.println("============================");
//            System.out.println("ID Professor: " + professor.getID());
//            System.out.println("Nome: " + professor.getNome());
//            System.out.println("RA: "+professor.getRaProfessor());
//            System.out.println("Email: " + professor.getEmail());
//            System.out.println("Formação: "+ professor.getFormacao());
//        }
//    }
//
//
//
//
//
//
//
//
//
//
//
//    public static void menuCurso() {
//        boolean continuarMenuCurso = true;
//        do {
//            System.out.println("---------------- MENU CURSO ----------------");
//            System.out.println("(1) - Cadastrar novo Curso");
//            System.out.println("(2) - Remover Curso existente");
//            System.out.println("(3) - Alterar Curso");
//            System.out.println("(4) - Listar cursos");
//            System.out.println("(5) - Adicionar Materia a curso");
//            System.out.println("(6) - Sair menu curso");
//            int escolhaMenuCurso = Ler.lerInt();
//
//            switch (escolhaMenuCurso) {
//                case 1:
//                    menuCursoCadastrar();
//                    break;
//                case 2:
//                    menuCursoRemover();
//                    break;
//                case 3:
//                    menuCursoAlterar();
//                    break;
//                case 4:
//                    menuCursoListar();
//                    break;
//                case 5:
//                    menuCursoAdicionarMateria();
//                    break;
//                case 6:    
//                    continuarMenuCurso = false;
//                    break;
//                default:
//                    break;
//            }
//        } while (continuarMenuCurso);
//    }
//
//    public static void menuCursoAdicionarMateria(){
//        if(!materiaService.existeMateria()){
//            System.out.println("\n=======================");
//            System.out.println("Nenhuma materia cadastrada ou ativa para adicionar!!!");
//            System.out.println("=======================\n");
//            return;
//        }
//
//        System.out.println("Digite o ID do curso que deseja adicionar materia");
//        informacaoMateriaBasico();
//        int idCurso = Ler.lerInt();
//
//        for (Materia materia : materiaService.listar()) {
//            System.out.println("ID: "+materia.getID()+" | Nome: "+materia.getNome());
//        }
//        int idMateria = Ler.lerInt();
//
//        cursoService.adicionarMateria(idCurso, idMateria);
//    }
//    public static void menuCursoCadastrar() {
//
//        System.out.println("Qual o nome do curso: ");
//        String nomeCurso = Ler.lerString();
//        System.out.println("Qual a mensalidade do curso: ");
//        double mensalidadeCurso = Ler.lerDouble();
//
//        System.out.println("Quantidade de semestre: ");
//        int quantidadeSemestre = Ler.lerInt();
//
//        Curso cursoCriado = cursoService.cadastrarCurso(nomeCurso, quantidadeSemestre, mensalidadeCurso);
//
//        if(!materiaService.existeMateria()){
//            return;
//        }
//        
//        System.out.println("Adicionar materias (s/n)");
//        String adicionarMaterias = Ler.lerString();
//
//
//        if (adicionarMaterias.equalsIgnoreCase("s")) {
//            System.out.println("----------- selecionar as materias -------------");
//            System.out.println("Digite os ID separados por virugula (exemplo: 1,3,4,5)");
//            for (Materia materia : materiaService.listar()) {
//                System.out.println("Id: " + materia.getID() + " | Nome: " + materia.getNome());
//            }
//            String escolhas = Ler.lerString();
//            String[] listaMaterias = escolhas.split(",");
//            for (String idMateriaTexto : listaMaterias) {
//                int idMateria = Integer.parseInt(idMateriaTexto.trim());
//
//                Materia materia = materiaService.buscar(idMateria);
//                if (materia != null) {
//                    cursoService.adicionarMateria(cursoCriado.getID(), materia.getID());
//                } else {
//                    System.out.println("Materia " + materia.getNome() + " não foi encontrada");
//                }
//            }
//
//        }
//    }
//
//    public static void menuCursoListar() {
//        System.out.println("------------------- LISTANDO CURSOS --------------");
//        for (Curso curso : cursoService.listar()) {
//            if (curso == null) {
//                continue;
//            }
//
//            System.out.println("============================");
//            System.out.println("ID Curso: " + curso.getID());
//            System.out.println("Curso: " + curso.getNome());
//            System.out.println("Quantidade de semestre: " + curso.getQuantidadeSemestres());
//            System.out.println("Mensalidade: " + curso.getMensalidade());
//            for (Materia materia : cursoService.listarMateriasDoCurso(curso.getID())) {
//                if (materia != null) {
//                    System.out.println("\tMateria: ID: " + materia.getID() + " | nome: " + materia.getNome());
//                }
//            }
//
//        }
//    }
//
//    public static void menuCursoRemover() {
//        System.out.println("Digite o ID do curso que deseja remover");
//        informacaoCursoBasico();
//        int escolhaCurso = Ler.lerInt();
//
//        Curso c = cursoService.buscar(escolhaCurso);
//        cursoService.remover(c.getID());
//    }
//
//    public static void informacaoCursoBasico() {
//        for (Curso curso : cursoService.listar()) {
//            System.out.println("ID: " + curso.getID() + " | Nome: " + curso.getNome());
//        }
//    }
//
//    public static void menuCursoAlterar() {
//        if(!cursoService.existeCurso()){
//            System.out.println("\n=======================");
//            System.out.println("Nenhum curso cadastrado ou ativo!!!");
//            System.out.println("=======================\n");
//            return;
//        }
//
//        boolean continuarMenuAlterarCurso = true;
//        do {
//
//            System.out.println("---------------- MENU ALTERAR CURSO ----------------");
//            System.out.println("(1) - Alterar nome");
//            System.out.println("(2) - Alterar Mensalidade");
//            System.out.println("(3) - Alterar quantidade de semestre");
//            System.out.println("(4) - Alterar materias");
//            System.out.println("(5) - Sair do menu curso");
//            int escolhaMenuAlterarCurso = Ler.lerInt();
//
//            switch (escolhaMenuAlterarCurso) {
//                case 1:
//                    System.out.println("Digite o id do curso que deseja alterar");
//                    informacaoCursoBasico();
//                    int idCursoNome = Ler.lerInt();
//                    System.out.println("Digite o novo nome do curso:");
//                    String cursoNovoNome = Ler.lerString();
//
//                    cursoService.alterarCursoNome(idCursoNome, cursoNovoNome);
//                    break;
//                case 2:
//                    System.out.println("Digite o id do curso que deseja alterar");
//                    informacaoCursoBasico();
//                    int idCursoMensalidade = Ler.lerInt();
//
//                    System.out.println("Digite ha nova mensalidade do curso");
//                    double cursoNovaMensalidade = Ler.lerDouble();
//
//                    cursoService.alterarCursoMensalidade(idCursoMensalidade, cursoNovaMensalidade);
//                    break;
//                case 3:
//                    System.out.println("Digite o id do curso que deseja alterar");
//                    informacaoCursoBasico();
//                    int idCursoQuantidadeSemestre = Ler.lerInt();
//                    Curso cursoQuantidadeSemestre = cursoService.buscar(idCursoQuantidadeSemestre);
//
//                    System.out.println("Digite há nova quantidade de semestre que o curso possui");
//                    int cursoNovaQuantidadeSemestre = Ler.lerInt();
//
//                    // fazer validação antes se o curso tem materia cadastrada;
//                    if (cursoQuantidadeSemestre.getQuantidadeSemestres() < cursoNovaQuantidadeSemestre) {
//                        System.out.println("Digite os ID das materias que deseja manter separado por virgulas (exemplo: 1,2,3,4)");
//                        for (Materia materia : cursoService.listarMateriasDoCurso(idCursoQuantidadeSemestre)) {
//                            System.out.println("ID: " + materia.getID() + " | Nome: " + materia.getNome());
//                        }
//                        String escolhaQuantidadeSemestre = Ler.lerString();
//                        String[] listaEscolhaQuantidadeSemestre = escolhaQuantidadeSemestre.split(",");
//
//                        Materia[] materiaMantem = new Materia[listaEscolhaQuantidadeSemestre.length];
//                        for (int i = 0; i < listaEscolhaQuantidadeSemestre.length; i++) {
//                            if (listaEscolhaQuantidadeSemestre[i] == null) {
//                                continue;
//                            }
//
//                            materiaMantem[i] = materiaService
//                                    .buscar(Integer.parseInt(listaEscolhaQuantidadeSemestre[i].trim()));
//                        }
//
//                        cursoService.alterarQuantidadeSemestre(idCursoQuantidadeSemestre, cursoNovaQuantidadeSemestre,
//                                materiaMantem);
//
//                    } else {
//                        cursoService.alterarQuantidadeSemestre(idCursoQuantidadeSemestre, cursoNovaQuantidadeSemestre);
//                    }
//
//                    break;
//                case 4:
//                    System.out.println("Digite o id do curso que deseja alterar as materias");
//                    informacaoCursoBasico();
//                    int idCursoMaterias = Ler.lerInt();
//                    Curso cursoMaterias = cursoService.buscar(idCursoMaterias);
//
//                    if(cursoService.listarMateriasDoCurso(idCursoMaterias).length == 0){
//                        System.out.println("\nCurso não possui materias cadastradas!!!\n");
//                        return;
//                    }
//                    System.out.println("Digite os ID das materias que deseja alterar separado por virgulas (exemplo: 1,2,3,4)");
//                    for (Materia materia : cursoService.listarMateriasDoCurso(cursoMaterias.getID())) {
//                        System.out.println("ID: " + materia.getID() + " | Nome: " + materia.getNome());
//                    }
//
//                    String escolhaCursoMateria = Ler.lerString();
//                    String[] listaEscolhaCursoMateria = escolhaCursoMateria.split(",");
//                    for (String idCursoMateriaTexto : listaEscolhaCursoMateria) {
//                        int idMateria = Integer.parseInt(idCursoMateriaTexto.trim());
//
//                        Materia materia = materiaService.buscar(idMateria);
//                        System.out.println("\nOque deseja fazer com a materia");
//                        System.out.println("1 - Alterar");
//                        System.out.println("2 - Remover");
//                        int escolhaDecisaoMateria = Ler.lerInt();
//
//                        if (escolhaDecisaoMateria == 1) {
//                            System.out.println("Digite o id da materia que deseja que substitua a antiga");
//                            for (Materia materiaSubstituir : materiaService.listar()) {
//                                System.out.println(
//                                        "ID: " + materiaSubstituir.getID() + " | Nome: " + materia.getNome());
//                            }
//                            int idMateriaSubstituir = Ler.lerInt();
//
//                            cursoService.alterarMaterias(idCursoMaterias, idMateria, idMateriaSubstituir);
//                            ;
//                        } else if (escolhaDecisaoMateria == 2) {
//                            cursoService.removerMateria(idCursoMaterias, idMateria);
//                        } else {
//                            System.out.println("Escolha invalida!");
//                        }
//                    }
//
//                    break;
//                case 5:
//                    continuarMenuAlterarCurso = false;
//                    break;
//                default:
//                    break;
//            }
//
//        } while (continuarMenuAlterarCurso);
//    }
//
//
//
//
//
//
//
//
//
//
//
//    public static void menuMateria() {
//        boolean continuarMenuMateria = true;
//        do {
//
//            System.out.println("---------------- MENU MATERIA ----------------");
//            System.out.println("(1) - Cadastrar nova Materia");
//            System.out.println("(2) - Remover Materia existente");
//            System.out.println("(3) - Alterar Materia");
//            System.out.println("(4) - Listar Materias");
//            System.out.println("(5) - Adicioanar curso a materia");
//            System.out.println("(6) - Sair do menu materia");
//            int escolhaMenuMateria = Ler.lerInt();
//
//            switch (escolhaMenuMateria) {
//                case 1:
//                    menuMateriaCadastrarMateria();
//                    break;
//                case 2:
//                    menuMaterialRemoverMateria();
//                    break;
//                case 3:
//                    menuMateriaAlterarMateria();
//                    break;
//                case 4:
//                    menuMateriaListarMateria();
//                    break;
//                case 5:
//                    menuMateriaAdicionarCurso();
//                    break;
//                case 6:
//                    continuarMenuMateria = false;
//                    break;
//                default:
//                    break;
//            }
//
//        } while (continuarMenuMateria);
//    }
//    public static void menuMateriaAdicionarCurso(){
//        if(!cursoService.existeCurso()){
//            System.out.println("\n=======================");
//            System.out.println("Nenhum curso cadastrado ou ativo!!!");
//            System.out.println("=======================\n");
//            return;
//        }
//
//        System.out.println("Digite o ID da materia que deseja adicionar a um curso");
//        informacaoMateriaBasico();
//        int idMateria = Ler.lerInt();
//
//        System.out.println("Digite o ID do curso que deseja adicionar");
//        for (Curso curso : cursoService.listar()) {
//            System.out.println("ID: "+curso.getID() + "| Nome: "+curso.getNome());
//        }
//        int idCurso = Ler.lerInt();
//
//        cursoService.adicionarMateria(idCurso, idMateria);
//
//    }
//    public static void menuMateriaCadastrarMateria() {
//        System.out.println("Qual o nome da materia");
//        String nomeMateria = Ler.lerString();
//
//        Materia materiaCriada = materiaService.cadastrarMateria(nomeMateria);
//
//        if(!cursoService.existeCurso()){
//            return;    
//        }
//
//        System.out.println("Deseja adicionar os cursos? (s/n)");
//        String adicionarCursos = Ler.lerString();
//
//        System.out.println(materiaCriada.getID());
//        if (adicionarCursos.equalsIgnoreCase("s")) {
//            System.out.println("----------- selecionar os cursos -------------");
//            System.out.println("Digite os ID separados por virugula (exemplo: 1,3,4,5");
//            for (Curso curso : cursoService.listar()) {
//                System.out.println("Id: " + curso.getID() + " | Nome: " + curso.getNome());
//            }
//            String escolhas = Ler.lerString();
//            String[] listaCursos = escolhas.split(",");
//
//            for (String idCursoTexto : listaCursos) {
//                int idCurso = Integer.parseInt(idCursoTexto.trim());
//
//                Curso curso = cursoService.buscar(idCurso);
//
//                if (curso != null) {
//                    cursoService.adicionarMateria(curso.getID(), materiaCriada.getID());
//                } else {
//                    System.out.println("Curso " + curso.getNome() + " não foi encontrada");
//                }
//            }
//        }
//    }
//
//    public static void menuMateriaListarMateria() {
//        if(!materiaService.existeMateria()){
//            System.out.println("\n=======================");
//            System.out.println("Nenhuma materia cadastrada ou ativa!!!");
//            System.out.println("=======================\n");
//            return;
//        }
//
//        System.out.println("------------------- LISTANDO MATERIAS --------------");
//
//        for (Materia materia : materiaService.listar()) {
//            System.out.println("============================");
//            if (materia != null) {
//                System.out.println("ID Materia: "+ materia.getID());
//                System.out.println("Materia nome: " + materia.getNome());
//                for (Curso curso : materiaService.listarCursoDaMateria(materia.getID())) {
//                    if (curso != null) {
//                        System.out.println("\tCurso: ID: " + curso.getID() + " | nome: " + curso.getNome());
//                    }
//                }
//            }
//        }
//    }
//
//    public static void informacaoMateriaBasico() {
//        for (Materia materia : materiaService.listar()) {
//            System.out.println("ID: " + materia.getID() + " | Nome: " + materia.getNome());
//        }
//    }
//
//    public static void menuMateriaAlterarMateria() {
//        if(!materiaService.existeMateria()){
//            System.out.println("\n=======================");
//            System.out.println("Nenhuma materia cadastrada ou ativa!!!");
//            System.out.println("=======================\n");
//            return;
//        }
//
//        boolean continuarMenuAlterarMateria = true;
//        do {
//
//            System.out.println("---------------- MENU ALTERAR MATERIA ----------------");
//            System.out.println("(1) - Alterar nome");
//            System.out.println("(2) - Alterar Curso");
//            System.out.println("(3) - Sair do menu materia");
//            int escolhaMenuAlterarMateria = Ler.lerInt();
//
//            switch (escolhaMenuAlterarMateria) {
//                case 1:
//                    System.out.println("\nDigite o ID da materia que deseja alterar: ");
//                    informacaoMateriaBasico();
//                    int idMateria_AlterarNomeMateria = Ler.lerInt();
//
//                    System.out.println("\nQual vai ser o novo nome da materia: ");
//                    String novoNomeMateria = Ler.lerString();
//
//                    materiaService.alterarNome(idMateria_AlterarNomeMateria, novoNomeMateria);
//                    break;
//                case 2:
//                    System.out.println("\nDigite o ID da materia que deseja alterar: ");
//                    informacaoMateriaBasico();
//                    int idMateria_AlterarCursoMateria = Ler.lerInt();
//
//                    if(materiaService.listarCursoDaMateria(idMateria_AlterarCursoMateria).length == 0){
//                        System.out.println("\nEssa materia não tem curso!!!\n");
//                        return;
//                    }
//
//                    System.out.println("\bDigite o ID do curso que  deseja alterar na materia: ");
//                    for (Curso curso : materiaService.listarCursoDaMateria(idMateria_AlterarCursoMateria)) {
//                        System.out.println("ID: " + curso.getID() + " | Nome: " + curso.getNome());
//                    }
//                    int idAntigoCurso_AlterarCursoMateria = Ler.lerInt();
//
//                    System.out.println("Escolha oque deseja fazer com o curso: ");
//                    System.out.println("1 - Substituir por outro");
//                    System.out.println("2 - Remover materia no curso");
//                    int escolhaCursoAlterar = Ler.lerInt();
//
//                    if (escolhaCursoAlterar == 1) {
//                        System.out.println("\bDigite o ID do curso que deseja Colocar no lugar: ");
//                        for (Curso curso : cursoService.listar()) {
//                            System.out.println("ID: " + curso.getID() + " | Nome: " + curso.getNome());
//                        }
//                        int idCursoAlterar = Ler.lerInt();
//
//                        materiaService.alterarMateriaCurso(idMateria_AlterarCursoMateria, idAntigoCurso_AlterarCursoMateria, idCursoAlterar);
//                    } else if (escolhaCursoAlterar == 2) {
//                        cursoService.removerMateria(idAntigoCurso_AlterarCursoMateria, idMateria_AlterarCursoMateria);
//                    } else {
//                        System.out.println("Escolha invalida");
//                    }
//                    break;
//                case 3:
//                    continuarMenuAlterarMateria = false;
//                default:
//                    break;
//            }
//        } while (continuarMenuAlterarMateria);
//    }
//
//    public static void menuMaterialRemoverMateria() {
//        if(!materiaService.existeMateria()){
//            System.out.println("\n=======================");
//            System.out.println("Nenhuma materia cadastrada ou ativa!!!");
//            System.out.println("=======================\n");
//            return;
//        }
//
//        System.out.println("Qual o ID da materia que deseja remover?");
//        informacaoMateriaBasico();
//        int idMateria = Ler.lerInt();
//
//        Materia materia = materiaService.buscar(idMateria);
//        materiaService.remover(idMateria);
//    }
}
