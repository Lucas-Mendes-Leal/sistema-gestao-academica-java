package view.frame;

import controller.AlunoController;
import controller.CursoController;
import controller.DashboardController;
import controller.MateriaController;
import controller.MateriaSemestreController;
import controller.NavegacaoController;
import controller.ProfessorController;
import controller.SemestreController;
import java.awt.CardLayout;
import java.awt.Color;
import principal.AppContexto;
import view.aluno.PanelAluno;
import view.aluno.PanelAlunoAlterar;
import view.aluno.PanelAlunoCadastro;
import view.aluno.PanelAlunoVisualizar;
import view.curso.PanelCurso;
import view.curso.PanelCursoAlterar;
import view.curso.PanelCursoVisualizar;
import view.curso.PanelCursoCadastro;
import view.dashboard.PanelDashboard;
import view.materia.PanelMateriaCadastro;
import view.inicial.TelaMenuInicial;
import view.materia.PanelMateria;
import view.materia.PanelMateriaAlterar;
import view.materia.PanelMateriaVisualizar;
import view.materiaSemestre.PanelMateriaSemestre;
import view.materiaSemestre.PanelMateriaSemestreAlterar;
import view.materiaSemestre.PanelMateriaSemestreVisualizar;
import view.professor.PanelProfessor;
import view.professor.PanelProfessorAlterar;
import view.professor.PanelProfessorCadastro;
import view.professor.PanelProfessorVisualizar;
import view.semestre.PanelSemestre;
import view.semestre.PanelSemestreVisualizar;

public class TelaPrincipal extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TelaPrincipal.class.getName());
    private Color menuLateralBotaoCorNormal = new Color(1,30,111);
    private Color menuLateralBotaoCorHover = new Color(37,99,235);
    private NavegacaoController navegacao;
    private AppContexto contexto;
    
    public TelaPrincipal(AppContexto contexto) {
        initComponents();
        this.contexto = contexto;
        DashboardController dashboardController = new DashboardController(contexto);
        CursoController cursoController = new CursoController(contexto);
        MateriaController materiaController = new MateriaController(contexto);
        ProfessorController professorController = new ProfessorController(contexto);
        AlunoController alunoController = new AlunoController(contexto);
        SemestreController semestreController = new SemestreController(contexto);
        MateriaSemestreController materiaSemestreController = new MateriaSemestreController(contexto);
        
        navegacao = new NavegacaoController(painelConteudo);
        
        painelConteudo.add(new TelaMenuInicial(), "INICIAL");
        painelConteudo.add(new PanelDashboard(dashboardController, navegacao), "DASHBOARD");
        painelConteudo.add(new PanelCurso(cursoController, navegacao), "CURSO");
        painelConteudo.add(new PanelCursoCadastro(cursoController, navegacao), "CURSO_CADASTRO");
        painelConteudo.add(new PanelCursoVisualizar(cursoController, navegacao), "CURSO_VISUALIZAR");
        painelConteudo.add(new PanelCursoAlterar(cursoController, navegacao), "CURSO_ALTERAR");
        painelConteudo.add(new PanelMateria(materiaController, navegacao), "MATERIA");
        painelConteudo.add(new PanelMateriaCadastro(materiaController, navegacao), "MATERIA_CADASTRO");
        painelConteudo.add(new PanelMateriaVisualizar(materiaController, navegacao), "MATERIA_VISUALIZAR");
        painelConteudo.add(new PanelMateriaAlterar(materiaController, navegacao), "MATERIA_ALTERAR");
        painelConteudo.add(new PanelProfessor(professorController, navegacao), "PROFESSOR");
        painelConteudo.add(new PanelProfessorCadastro(professorController, navegacao), "PROFESSOR_CADASTRO");
        painelConteudo.add(new PanelProfessorVisualizar(professorController, navegacao), "PROFESSOR_VISUALIZAR");
        painelConteudo.add(new PanelProfessorAlterar(professorController, navegacao), "PROFESSOR_ALTERAR");
        painelConteudo.add(new PanelAluno(alunoController,navegacao), "ALUNO");
        painelConteudo.add(new PanelAlunoCadastro(alunoController, navegacao), "ALUNO_CADASTRO");
        painelConteudo.add(new PanelAlunoVisualizar(alunoController, navegacao), "ALUNO_VISUALIZAR");
        painelConteudo.add(new PanelAlunoAlterar(alunoController, navegacao), "ALUNO_ALTERAR");
        painelConteudo.add(new PanelSemestre(semestreController, navegacao), "SEMESTRE");
        painelConteudo.add(new PanelSemestreVisualizar(semestreController, navegacao), "SEMESTRE_VISUALIZAR");
        painelConteudo.add(new PanelMateriaSemestre(materiaSemestreController, navegacao), "TURMA");
        painelConteudo.add(new PanelMateriaSemestreVisualizar(materiaSemestreController, navegacao), "TURMA_VISUALIZAR");
        painelConteudo.add(new PanelMateriaSemestreAlterar(materiaSemestreController, navegacao), "TURMA_ALTERAR");
        trocarTela("DASHBOARD");
//        trocarTela("INICIAL");
    }

    public void trocarTela(String nomeTela){
         CardLayout card = (CardLayout) painelConteudo.getLayout();

        card.show(painelConteudo, nomeTela);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        painelConteudo = new javax.swing.JPanel();
        painelMenuLateral = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btnMateriaMenuLateral = new javax.swing.JButton();
        btnDashboardMenuLateral1 = new javax.swing.JButton();
        btnProfessorMenuLateral2 = new javax.swing.JButton();
        btnAlunoMenuLateral3 = new javax.swing.JButton();
        btnSemestreMenuLateral4 = new javax.swing.JButton();
        btnCursoMenuLateral5 = new javax.swing.JButton();
        jSeparator1 = new javax.swing.JSeparator();
        btnSairMenuLateral5 = new javax.swing.JButton();
        btnUsuarioMenuLateral = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Desanima");
        setMaximumSize(new java.awt.Dimension(1920, 1080));
        setMinimumSize(new java.awt.Dimension(1920, 1080));
        setPreferredSize(new java.awt.Dimension(1920, 1080));
        setResizable(false);
        setSize(new java.awt.Dimension(1920, 1080));

        painelConteudo.setMaximumSize(new java.awt.Dimension(1640, 1080));
        painelConteudo.setMinimumSize(new java.awt.Dimension(1640, 1080));
        painelConteudo.setName(""); // NOI18N
        painelConteudo.setPreferredSize(new java.awt.Dimension(1640, 1080));
        painelConteudo.setLayout(new java.awt.CardLayout());

        painelMenuLateral.setBackground(new java.awt.Color(1, 30, 111));
        painelMenuLateral.setPreferredSize(new java.awt.Dimension(280, 1080));

        jPanel1.setBackground(new java.awt.Color(1, 6, 59));

        jLabel1.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/menuLateral/graduacao32x32.png"))); // NOI18N
        jLabel1.setText("SISTEMA ACADÊMICO");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jLabel1)
                .addContainerGap(27, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(41, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(37, 37, 37))
        );

        jLabel2.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(204, 204, 204));
        jLabel2.setText("Menu Principal");

        btnMateriaMenuLateral.setBackground(new java.awt.Color(1, 30, 111));
        btnMateriaMenuLateral.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnMateriaMenuLateral.setForeground(new java.awt.Color(255, 255, 255));
        btnMateriaMenuLateral.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/menuLateral/abra-o-livro32x32.png"))); // NOI18N
        btnMateriaMenuLateral.setText("Materia");
        btnMateriaMenuLateral.setToolTipText("Ir para menu materia");
        btnMateriaMenuLateral.setBorder(null);
        btnMateriaMenuLateral.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnMateriaMenuLateral.setFocusable(false);
        btnMateriaMenuLateral.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnMateriaMenuLateral.setIconTextGap(40);
        btnMateriaMenuLateral.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnMateriaMenuLateralMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnMateriaMenuLateralMouseExited(evt);
            }
        });
        btnMateriaMenuLateral.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMateriaMenuLateralActionPerformed(evt);
            }
        });

        btnDashboardMenuLateral1.setBackground(new java.awt.Color(1, 30, 111));
        btnDashboardMenuLateral1.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnDashboardMenuLateral1.setForeground(new java.awt.Color(255, 255, 255));
        btnDashboardMenuLateral1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/menuLateral/casa32x32.png"))); // NOI18N
        btnDashboardMenuLateral1.setText("DashBoard");
        btnDashboardMenuLateral1.setToolTipText("Ir para menu principal");
        btnDashboardMenuLateral1.setBorder(null);
        btnDashboardMenuLateral1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnDashboardMenuLateral1.setFocusable(false);
        btnDashboardMenuLateral1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnDashboardMenuLateral1.setIconTextGap(40);
        btnDashboardMenuLateral1.setOpaque(true);
        btnDashboardMenuLateral1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnDashboardMenuLateral1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnDashboardMenuLateral1MouseExited(evt);
            }
        });
        btnDashboardMenuLateral1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDashboardMenuLateral1ActionPerformed(evt);
            }
        });

        btnProfessorMenuLateral2.setBackground(new java.awt.Color(1, 30, 111));
        btnProfessorMenuLateral2.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnProfessorMenuLateral2.setForeground(new java.awt.Color(255, 255, 255));
        btnProfessorMenuLateral2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/menuLateral/professor32x32.png"))); // NOI18N
        btnProfessorMenuLateral2.setText("Professor");
        btnProfessorMenuLateral2.setToolTipText("Ir para menu Professor");
        btnProfessorMenuLateral2.setBorder(null);
        btnProfessorMenuLateral2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnProfessorMenuLateral2.setFocusable(false);
        btnProfessorMenuLateral2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnProfessorMenuLateral2.setIconTextGap(40);
        btnProfessorMenuLateral2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnProfessorMenuLateral2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnProfessorMenuLateral2MouseExited(evt);
            }
        });
        btnProfessorMenuLateral2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProfessorMenuLateral2ActionPerformed(evt);
            }
        });

        btnAlunoMenuLateral3.setBackground(new java.awt.Color(1, 30, 111));
        btnAlunoMenuLateral3.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnAlunoMenuLateral3.setForeground(new java.awt.Color(255, 255, 255));
        btnAlunoMenuLateral3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/menuLateral/estudante-de-graduacao32x32.png"))); // NOI18N
        btnAlunoMenuLateral3.setText("Aluno");
        btnAlunoMenuLateral3.setToolTipText("Ir para menu Aluno");
        btnAlunoMenuLateral3.setBorder(null);
        btnAlunoMenuLateral3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnAlunoMenuLateral3.setFocusable(false);
        btnAlunoMenuLateral3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnAlunoMenuLateral3.setIconTextGap(40);
        btnAlunoMenuLateral3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnAlunoMenuLateral3MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnAlunoMenuLateral3MouseExited(evt);
            }
        });
        btnAlunoMenuLateral3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAlunoMenuLateral3ActionPerformed(evt);
            }
        });

        btnSemestreMenuLateral4.setBackground(new java.awt.Color(1, 30, 111));
        btnSemestreMenuLateral4.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnSemestreMenuLateral4.setForeground(new java.awt.Color(255, 255, 255));
        btnSemestreMenuLateral4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/menuLateral/calendario-de-parede-mensal32x32.png"))); // NOI18N
        btnSemestreMenuLateral4.setText("Semestre");
        btnSemestreMenuLateral4.setToolTipText("Ir para menu Semestre");
        btnSemestreMenuLateral4.setBorder(null);
        btnSemestreMenuLateral4.setFocusable(false);
        btnSemestreMenuLateral4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnSemestreMenuLateral4.setIconTextGap(40);
        btnSemestreMenuLateral4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnSemestreMenuLateral4MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnSemestreMenuLateral4MouseExited(evt);
            }
        });
        btnSemestreMenuLateral4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSemestreMenuLateral4ActionPerformed(evt);
            }
        });

        btnCursoMenuLateral5.setBackground(new java.awt.Color(1, 30, 111));
        btnCursoMenuLateral5.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnCursoMenuLateral5.setForeground(new java.awt.Color(255, 255, 255));
        btnCursoMenuLateral5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/menuLateral/educacao32x32.png"))); // NOI18N
        btnCursoMenuLateral5.setText("Curso");
        btnCursoMenuLateral5.setToolTipText("Ir para menu curso");
        btnCursoMenuLateral5.setBorder(null);
        btnCursoMenuLateral5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnCursoMenuLateral5.setFocusable(false);
        btnCursoMenuLateral5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnCursoMenuLateral5.setIconTextGap(40);
        btnCursoMenuLateral5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnCursoMenuLateral5MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnCursoMenuLateral5MouseExited(evt);
            }
        });
        btnCursoMenuLateral5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCursoMenuLateral5ActionPerformed(evt);
            }
        });

        btnSairMenuLateral5.setBackground(new java.awt.Color(1, 30, 111));
        btnSairMenuLateral5.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnSairMenuLateral5.setForeground(new java.awt.Color(255, 255, 255));
        btnSairMenuLateral5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/menuLateral/sair32x32.png"))); // NOI18N
        btnSairMenuLateral5.setText("Sair do sistema");
        btnSairMenuLateral5.setToolTipText("Ir para menu Semestre");
        btnSairMenuLateral5.setBorder(null);
        btnSairMenuLateral5.setFocusable(false);
        btnSairMenuLateral5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnSairMenuLateral5.setIconTextGap(40);
        btnSairMenuLateral5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnSairMenuLateral5MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnSairMenuLateral5MouseExited(evt);
            }
        });
        btnSairMenuLateral5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSairMenuLateral5ActionPerformed(evt);
            }
        });

        btnUsuarioMenuLateral.setBackground(new java.awt.Color(1, 30, 111));
        btnUsuarioMenuLateral.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnUsuarioMenuLateral.setForeground(new java.awt.Color(255, 255, 255));
        btnUsuarioMenuLateral.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/menuLateral/do-utilizador32x32.png"))); // NOI18N
        btnUsuarioMenuLateral.setText("Usuarios");
        btnUsuarioMenuLateral.setToolTipText("Ir para menu Semestre");
        btnUsuarioMenuLateral.setBorder(null);
        btnUsuarioMenuLateral.setFocusable(false);
        btnUsuarioMenuLateral.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnUsuarioMenuLateral.setIconTextGap(40);
        btnUsuarioMenuLateral.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnUsuarioMenuLateralMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnUsuarioMenuLateralMouseExited(evt);
            }
        });
        btnUsuarioMenuLateral.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUsuarioMenuLateralActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(204, 204, 204));
        jLabel3.setText("Outros");

        javax.swing.GroupLayout painelMenuLateralLayout = new javax.swing.GroupLayout(painelMenuLateral);
        painelMenuLateral.setLayout(painelMenuLateralLayout);
        painelMenuLateralLayout.setHorizontalGroup(
            painelMenuLateralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(painelMenuLateralLayout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(jLabel2)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, painelMenuLateralLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(painelMenuLateralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(painelMenuLateralLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(jLabel3))
                    .addGroup(painelMenuLateralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(btnCursoMenuLateral5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnMateriaMenuLateral, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnProfessorMenuLateral2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnAlunoMenuLateral3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnSemestreMenuLateral4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnSairMenuLateral5, javax.swing.GroupLayout.DEFAULT_SIZE, 247, Short.MAX_VALUE)
                        .addComponent(jSeparator1, javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jSeparator2, javax.swing.GroupLayout.Alignment.LEADING)))
                .addGap(15, 15, 15))
            .addGroup(painelMenuLateralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(painelMenuLateralLayout.createSequentialGroup()
                    .addGap(17, 17, 17)
                    .addComponent(btnDashboardMenuLateral1, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(18, Short.MAX_VALUE)))
            .addGroup(painelMenuLateralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(painelMenuLateralLayout.createSequentialGroup()
                    .addGap(19, 19, 19)
                    .addComponent(btnUsuarioMenuLateral, javax.swing.GroupLayout.PREFERRED_SIZE, 243, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(18, Short.MAX_VALUE)))
        );
        painelMenuLateralLayout.setVerticalGroup(
            painelMenuLateralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(painelMenuLateralLayout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(87, 87, 87)
                .addComponent(btnCursoMenuLateral5, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnMateriaMenuLateral, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnProfessorMenuLateral2, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnAlunoMenuLateral3, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnSemestreMenuLateral4, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnSairMenuLateral5, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(59, 59, 59))
            .addGroup(painelMenuLateralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(painelMenuLateralLayout.createSequentialGroup()
                    .addGap(179, 179, 179)
                    .addComponent(btnDashboardMenuLateral1, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(848, Short.MAX_VALUE)))
            .addGroup(painelMenuLateralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, painelMenuLateralLayout.createSequentialGroup()
                    .addContainerGap(630, Short.MAX_VALUE)
                    .addComponent(btnUsuarioMenuLateral, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(397, 397, 397)))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(painelMenuLateral, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(painelConteudo, javax.swing.GroupLayout.PREFERRED_SIZE, 1634, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(painelMenuLateral, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(painelConteudo, javax.swing.GroupLayout.PREFERRED_SIZE, 1080, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        setSize(new java.awt.Dimension(1936, 1089));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnMateriaMenuLateralMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnMateriaMenuLateralMouseEntered
        btnMateriaMenuLateral.setBackground(menuLateralBotaoCorHover);
    }//GEN-LAST:event_btnMateriaMenuLateralMouseEntered

    private void btnMateriaMenuLateralMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnMateriaMenuLateralMouseExited
        btnMateriaMenuLateral.setBackground(menuLateralBotaoCorNormal);
    }//GEN-LAST:event_btnMateriaMenuLateralMouseExited

    private void btnDashboardMenuLateral1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnDashboardMenuLateral1MouseEntered
        btnDashboardMenuLateral1.setBackground(menuLateralBotaoCorHover);
    }//GEN-LAST:event_btnDashboardMenuLateral1MouseEntered

    private void btnDashboardMenuLateral1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnDashboardMenuLateral1MouseExited
        btnDashboardMenuLateral1.setBackground(menuLateralBotaoCorNormal);
    }//GEN-LAST:event_btnDashboardMenuLateral1MouseExited

    private void btnMateriaMenuLateralActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMateriaMenuLateralActionPerformed
        navegacao.abrirMateria();
    }//GEN-LAST:event_btnMateriaMenuLateralActionPerformed

    private void btnProfessorMenuLateral2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnProfessorMenuLateral2MouseEntered
        btnProfessorMenuLateral2.setBackground(menuLateralBotaoCorHover);
    }//GEN-LAST:event_btnProfessorMenuLateral2MouseEntered

    private void btnProfessorMenuLateral2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnProfessorMenuLateral2MouseExited
        btnProfessorMenuLateral2.setBackground(menuLateralBotaoCorNormal);
    }//GEN-LAST:event_btnProfessorMenuLateral2MouseExited

    private void btnProfessorMenuLateral2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProfessorMenuLateral2ActionPerformed
        navegacao.abrirProfessor();
    }//GEN-LAST:event_btnProfessorMenuLateral2ActionPerformed

    private void btnAlunoMenuLateral3MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnAlunoMenuLateral3MouseEntered
        btnAlunoMenuLateral3.setBackground(menuLateralBotaoCorHover);
    }//GEN-LAST:event_btnAlunoMenuLateral3MouseEntered

    private void btnAlunoMenuLateral3MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnAlunoMenuLateral3MouseExited
        btnAlunoMenuLateral3.setBackground(menuLateralBotaoCorNormal);
    }//GEN-LAST:event_btnAlunoMenuLateral3MouseExited

    private void btnAlunoMenuLateral3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlunoMenuLateral3ActionPerformed
        navegacao.abrirAluno();
    }//GEN-LAST:event_btnAlunoMenuLateral3ActionPerformed

    private void btnSemestreMenuLateral4MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSemestreMenuLateral4MouseEntered
        btnSemestreMenuLateral4.setBackground(menuLateralBotaoCorHover);
    }//GEN-LAST:event_btnSemestreMenuLateral4MouseEntered

    private void btnSemestreMenuLateral4MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSemestreMenuLateral4MouseExited
        btnSemestreMenuLateral4.setBackground(menuLateralBotaoCorNormal);
    }//GEN-LAST:event_btnSemestreMenuLateral4MouseExited

    private void btnSemestreMenuLateral4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSemestreMenuLateral4ActionPerformed
        navegacao.abrirSemestre();
    }//GEN-LAST:event_btnSemestreMenuLateral4ActionPerformed

    private void btnCursoMenuLateral5MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnCursoMenuLateral5MouseEntered
        btnCursoMenuLateral5.setBackground(menuLateralBotaoCorHover);
    }//GEN-LAST:event_btnCursoMenuLateral5MouseEntered

    private void btnCursoMenuLateral5MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnCursoMenuLateral5MouseExited
        btnCursoMenuLateral5.setBackground(menuLateralBotaoCorNormal);
    }//GEN-LAST:event_btnCursoMenuLateral5MouseExited

    private void btnCursoMenuLateral5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCursoMenuLateral5ActionPerformed
        navegacao.abrirCurso();
    }//GEN-LAST:event_btnCursoMenuLateral5ActionPerformed

    private void btnDashboardMenuLateral1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDashboardMenuLateral1ActionPerformed
        navegacao.abrirDashboard();
    }//GEN-LAST:event_btnDashboardMenuLateral1ActionPerformed

    private void btnSairMenuLateral5MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSairMenuLateral5MouseEntered
        btnSairMenuLateral5.setBackground(menuLateralBotaoCorHover);
    }//GEN-LAST:event_btnSairMenuLateral5MouseEntered

    private void btnSairMenuLateral5MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSairMenuLateral5MouseExited
        btnSairMenuLateral5.setBackground(menuLateralBotaoCorNormal);
    }//GEN-LAST:event_btnSairMenuLateral5MouseExited

    private void btnSairMenuLateral5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSairMenuLateral5ActionPerformed
        contexto.getBancoDados().salvar();
        System.exit(0);
    }//GEN-LAST:event_btnSairMenuLateral5ActionPerformed

    private void btnUsuarioMenuLateralMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnUsuarioMenuLateralMouseEntered
        btnUsuarioMenuLateral.setBackground(menuLateralBotaoCorHover);
    }//GEN-LAST:event_btnUsuarioMenuLateralMouseEntered

    private void btnUsuarioMenuLateralMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnUsuarioMenuLateralMouseExited
        btnUsuarioMenuLateral.setBackground(menuLateralBotaoCorNormal);
    }//GEN-LAST:event_btnUsuarioMenuLateralMouseExited

    private void btnUsuarioMenuLateralActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUsuarioMenuLateralActionPerformed
       
    }//GEN-LAST:event_btnUsuarioMenuLateralActionPerformed

//    public static void main(String args[]) {;
//
//        java.awt.EventQueue.invokeLater(() -> new TelaPrincipal().setVisible(true));
//    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAlunoMenuLateral3;
    private javax.swing.JButton btnCursoMenuLateral5;
    private javax.swing.JButton btnDashboardMenuLateral1;
    private javax.swing.JButton btnMateriaMenuLateral;
    private javax.swing.JButton btnProfessorMenuLateral2;
    private javax.swing.JButton btnSairMenuLateral5;
    private javax.swing.JButton btnSemestreMenuLateral4;
    private javax.swing.JButton btnUsuarioMenuLateral;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JPanel painelConteudo;
    private javax.swing.JPanel painelMenuLateral;
    // End of variables declaration//GEN-END:variables
}
