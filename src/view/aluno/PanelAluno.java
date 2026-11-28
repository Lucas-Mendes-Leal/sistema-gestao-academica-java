/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package view.aluno;

import controller.AlunoController;
import view.materia.*;
import view.curso.*;
import controller.MateriaController;
import controller.NavegacaoController;
import enums.Campus;
import enums.Turno;
import interfaces.AtualizavelTela;
import java.awt.Color;
import java.awt.Font;
import java.time.LocalDate;
import javax.swing.BorderFactory;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import model.entidades.Aluno;
import model.universidade.Curso;
import model.universidade.Materia;

/**
 *
 * @author leals
 */
public class PanelAluno extends javax.swing.JPanel implements AtualizavelTela {

    private Color cursoBotaoAcaoCorNormal = new Color(250, 250, 250);
    private Color cursoBotaoAcaoCorHover = new Color(242, 247, 255);

    private AlunoController controle;
    private NavegacaoController navegacao;

    public PanelAluno(AlunoController controle, NavegacaoController navegacao) {
        initComponents();
        this.controle = controle;
        this.navegacao = navegacao;

        ajustarTabela();
        atualizarTela();
    }

    @Override
    public void atualizarTela() {
        carregarPanelInfo();
        carregarTabela();
    }

    private void carregarPanelInfo() {
        lblPorcentagemAlunoAtivo.setText(String.valueOf(controle.porcentagemAlunosAtivos()) + "% do total");
        lblPorcentagemAlunoInativo.setText(String.valueOf(controle.porcentagemAlunosInativos()) + "% do total");
        lblPorcentagemConcluentes.setText(String.valueOf(controle.porcentagemAlunosConcluentes()) + "% do total");
        lblTotalAlunos.setText(String.valueOf(controle.quantidadeAlunosTodos()));
        lblTotalAlunosAtivos.setText(String.valueOf(controle.quantidadeAlunosAtivos()));
        lblTotalAlunosInativos.setText(String.valueOf(controle.quantidadeAlunosInativos()));
        lblTotalAlunosConcluentes.setText(String.valueOf(controle.quantidadeAlunosConcluentes()));

    }

    private Integer getIdSelecionado() {
        int linha = tableCurso.getSelectedRow();

        if (linha == -1) {
            return null;
        }

        return Integer.parseInt(tableCurso.getValueAt(linha, 0).toString());
    }

    private void ajustarTabela() {
        DefaultTableCellRenderer centralizado = new DefaultTableCellRenderer();
        DefaultTableCellRenderer ladoEsquerdo = new DefaultTableCellRenderer();
        centralizado.setHorizontalAlignment(SwingConstants.CENTER);
        ladoEsquerdo.setHorizontalAlignment(SwingConstants.LEFT);
        ladoEsquerdo.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );
        tableCurso.getTableHeader().setFont(new Font("Arial", Font.BOLD, 16));
        tableCurso.getTableHeader().setBackground(new Color(241, 245, 254));
        tableCurso.getTableHeader().setBorder(null);

        tableCurso.getTableHeader().setFont(new Font("Arial", Font.BOLD, 16));
        tableCurso.getTableHeader().setBackground(new Color(246, 248, 251));
        tableCurso.getTableHeader().setForeground(new Color(100, 100, 100));

        tableCurso.getColumnModel().getColumn(0).setMaxWidth(100);
        tableCurso.getColumnModel().getColumn(2).setMaxWidth(450);
        tableCurso.getColumnModel().getColumn(2).setPreferredWidth(450);
        tableCurso.getColumnModel().getColumn(3).setMaxWidth(200);
        tableCurso.getColumnModel().getColumn(3).setPreferredWidth(200);
        tableCurso.getColumnModel().getColumn(4).setMaxWidth(150);
        tableCurso.getColumnModel().getColumn(4).setPreferredWidth(150);
        tableCurso.getColumnModel().getColumn(5).setMaxWidth(150);
        tableCurso.getColumnModel().getColumn(5).setPreferredWidth(150);

        for (int i = 0; i < tableCurso.getColumnCount(); i++) {
            if (i == 1 || i == 2) {
                tableCurso.getColumnModel().getColumn(i).setCellRenderer(ladoEsquerdo);
            } else {
                tableCurso.getColumnModel().getColumn(i).setCellRenderer(centralizado);
            }
        }

//        tableCurso.setShowVerticalLines(false);
//        tableCurso.setGridColor(new Color(230,230,230));
    }

    private void carregarTabela() {
        DefaultTableModel modelo = (DefaultTableModel) tableCurso.getModel();

        modelo.setRowCount(0);

        for (Aluno aluno : controle.listarTodosAlunos()) {
            Curso curso = controle.buscarCursoAluno(aluno.getIdCurso());
            modelo.addRow(new Object[]{
                aluno.getID(),
                "   " + aluno.getNome(),
                "   " + curso.getNome(),
                aluno.getEmail(),
                aluno.getSemestreAtual(),
                aluno.getEstado(),});
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableCurso = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        pnlAlterarCurso = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        pnlVerCurso = new javax.swing.JPanel();
        jPanel18 = new javax.swing.JPanel();
        jLabel26 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        pnlCadastrarCurso = new javax.swing.JPanel();
        jPanel20 = new javax.swing.JPanel();
        jLabel29 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        pnlRemoverCurso = new javax.swing.JPanel();
        jPanel22 = new javax.swing.JPanel();
        jLabel32 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        jLabel34 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        lblTotalAlunos = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jPanel10 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        lblTotalAlunosInativos = new javax.swing.JLabel();
        lblPorcentagemAlunoInativo = new javax.swing.JLabel();
        jPanel13 = new javax.swing.JPanel();
        jPanel14 = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        lblTotalAlunosAtivos = new javax.swing.JLabel();
        lblPorcentagemAlunoAtivo = new javax.swing.JLabel();
        jPanel15 = new javax.swing.JPanel();
        jPanel16 = new javax.swing.JPanel();
        jLabel20 = new javax.swing.JLabel();
        lblTotalAlunosConcluentes = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        lblPorcentagemConcluentes = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(250, 250, 250));
        setMaximumSize(new java.awt.Dimension(1640, 1080));
        setMinimumSize(new java.awt.Dimension(1640, 1080));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, new java.awt.Color(204, 204, 204)));

        tableCurso.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        tableCurso.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "NOME DA ALUNO", "CURSO", "EMAIL", "PERIODO", "STATUS"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Object.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tableCurso.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        tableCurso.setRowHeight(30);
        tableCurso.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tableCurso.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane1.setViewportView(tableCurso);
        if (tableCurso.getColumnModel().getColumnCount() > 0) {
            tableCurso.getColumnModel().getColumn(0).setResizable(false);
            tableCurso.getColumnModel().getColumn(1).setResizable(false);
            tableCurso.getColumnModel().getColumn(2).setResizable(false);
            tableCurso.getColumnModel().getColumn(3).setResizable(false);
        }

        jLabel3.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jLabel3.setText("Lista de alunos");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(22, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1548, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(16, 16, 16))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(21, Short.MAX_VALUE)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 398, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14))
        );

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, new java.awt.Color(204, 204, 204)));

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 296, Short.MAX_VALUE)
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 308, Short.MAX_VALUE)
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        pnlAlterarCurso.setBackground(new java.awt.Color(250, 250, 250));
        pnlAlterarCurso.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, new java.awt.Color(204, 204, 204)));
        pnlAlterarCurso.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        pnlAlterarCurso.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pnlAlterarCursoMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                pnlAlterarCursoMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                pnlAlterarCursoMouseExited(evt);
            }
        });

        jPanel6.setBackground(new java.awt.Color(50, 230, 204));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/Curso/editar32x32Branco.png"))); // NOI18N

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addContainerGap(17, Short.MAX_VALUE)
                .addComponent(jLabel6)
                .addGap(15, 15, 15))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel6)
                .addContainerGap(17, Short.MAX_VALUE))
        );

        jLabel4.setBackground(new java.awt.Color(255, 255, 255));
        jLabel4.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel4.setText("Alterar aluno");

        jLabel5.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(51, 51, 51));
        jLabel5.setText("Alterar dados do aluno");

        javax.swing.GroupLayout pnlAlterarCursoLayout = new javax.swing.GroupLayout(pnlAlterarCurso);
        pnlAlterarCurso.setLayout(pnlAlterarCursoLayout);
        pnlAlterarCursoLayout.setHorizontalGroup(
            pnlAlterarCursoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlAlterarCursoLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlAlterarCursoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, 193, Short.MAX_VALUE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(68, Short.MAX_VALUE))
        );
        pnlAlterarCursoLayout.setVerticalGroup(
            pnlAlterarCursoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlAlterarCursoLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(pnlAlterarCursoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlAlterarCursoLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel5))
                    .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        jLabel25.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel25.setForeground(new java.awt.Color(51, 51, 51));
        jLabel25.setText("Ações rápidas");

        pnlVerCurso.setBackground(new java.awt.Color(250, 250, 250));
        pnlVerCurso.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, new java.awt.Color(204, 204, 204)));
        pnlVerCurso.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        pnlVerCurso.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pnlVerCursoMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                pnlVerCursoMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                pnlVerCursoMouseExited(evt);
            }
        });

        jPanel18.setBackground(new java.awt.Color(50, 230, 204));

        jLabel26.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/Curso/olho32x32Branco.png"))); // NOI18N

        javax.swing.GroupLayout jPanel18Layout = new javax.swing.GroupLayout(jPanel18);
        jPanel18.setLayout(jPanel18Layout);
        jPanel18Layout.setHorizontalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel18Layout.createSequentialGroup()
                .addContainerGap(17, Short.MAX_VALUE)
                .addComponent(jLabel26)
                .addGap(15, 15, 15))
        );
        jPanel18Layout.setVerticalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel18Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel26)
                .addContainerGap(17, Short.MAX_VALUE))
        );

        jLabel27.setBackground(new java.awt.Color(255, 255, 255));
        jLabel27.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel27.setText("Ver aluno");

        jLabel28.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jLabel28.setForeground(new java.awt.Color(51, 51, 51));
        jLabel28.setText("Conferir um aluno na lista");

        javax.swing.GroupLayout pnlVerCursoLayout = new javax.swing.GroupLayout(pnlVerCurso);
        pnlVerCurso.setLayout(pnlVerCursoLayout);
        pnlVerCursoLayout.setHorizontalGroup(
            pnlVerCursoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlVerCursoLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jPanel18, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlVerCursoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel28)
                    .addComponent(jLabel27, javax.swing.GroupLayout.PREFERRED_SIZE, 227, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(40, Short.MAX_VALUE))
        );
        pnlVerCursoLayout.setVerticalGroup(
            pnlVerCursoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlVerCursoLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(pnlVerCursoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlVerCursoLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(jLabel27)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel28))
                    .addComponent(jPanel18, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        pnlCadastrarCurso.setBackground(new java.awt.Color(250, 250, 250));
        pnlCadastrarCurso.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, new java.awt.Color(204, 204, 204)));
        pnlCadastrarCurso.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        pnlCadastrarCurso.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pnlCadastrarCursoMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                pnlCadastrarCursoMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                pnlCadastrarCursoMouseExited(evt);
            }
        });

        jPanel20.setBackground(new java.awt.Color(50, 230, 204));

        jLabel29.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/Professor/user32x32.png"))); // NOI18N

        javax.swing.GroupLayout jPanel20Layout = new javax.swing.GroupLayout(jPanel20);
        jPanel20.setLayout(jPanel20Layout);
        jPanel20Layout.setHorizontalGroup(
            jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel20Layout.createSequentialGroup()
                .addContainerGap(17, Short.MAX_VALUE)
                .addComponent(jLabel29)
                .addGap(15, 15, 15))
        );
        jPanel20Layout.setVerticalGroup(
            jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel20Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel29)
                .addContainerGap(17, Short.MAX_VALUE))
        );

        jLabel30.setBackground(new java.awt.Color(255, 255, 255));
        jLabel30.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel30.setText("Cadastrar novo aluno");

        jLabel31.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jLabel31.setForeground(new java.awt.Color(51, 51, 51));
        jLabel31.setText("Adicionar um novo aluno");

        javax.swing.GroupLayout pnlCadastrarCursoLayout = new javax.swing.GroupLayout(pnlCadastrarCurso);
        pnlCadastrarCurso.setLayout(pnlCadastrarCursoLayout);
        pnlCadastrarCursoLayout.setHorizontalGroup(
            pnlCadastrarCursoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCadastrarCursoLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jPanel20, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlCadastrarCursoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel31)
                    .addComponent(jLabel30, javax.swing.GroupLayout.PREFERRED_SIZE, 238, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(23, Short.MAX_VALUE))
        );
        pnlCadastrarCursoLayout.setVerticalGroup(
            pnlCadastrarCursoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlCadastrarCursoLayout.createSequentialGroup()
                .addContainerGap(10, Short.MAX_VALUE)
                .addGroup(pnlCadastrarCursoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlCadastrarCursoLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(jLabel30)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel31))
                    .addComponent(jPanel20, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        pnlRemoverCurso.setBackground(new java.awt.Color(250, 250, 250));
        pnlRemoverCurso.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, new java.awt.Color(204, 204, 204)));
        pnlRemoverCurso.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        pnlRemoverCurso.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pnlRemoverCursoMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                pnlRemoverCursoMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                pnlRemoverCursoMouseExited(evt);
            }
        });

        jPanel22.setBackground(new java.awt.Color(50, 230, 204));

        jLabel32.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/Curso/lixeria32x32Branca.png"))); // NOI18N

        javax.swing.GroupLayout jPanel22Layout = new javax.swing.GroupLayout(jPanel22);
        jPanel22.setLayout(jPanel22Layout);
        jPanel22Layout.setHorizontalGroup(
            jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel22Layout.createSequentialGroup()
                .addContainerGap(17, Short.MAX_VALUE)
                .addComponent(jLabel32)
                .addGap(15, 15, 15))
        );
        jPanel22Layout.setVerticalGroup(
            jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel22Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel32)
                .addContainerGap(17, Short.MAX_VALUE))
        );

        jLabel33.setBackground(new java.awt.Color(255, 255, 255));
        jLabel33.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel33.setText("Remover aluno");

        jLabel34.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jLabel34.setForeground(new java.awt.Color(51, 51, 51));
        jLabel34.setText("Inativar aluno no sistema");

        javax.swing.GroupLayout pnlRemoverCursoLayout = new javax.swing.GroupLayout(pnlRemoverCurso);
        pnlRemoverCurso.setLayout(pnlRemoverCursoLayout);
        pnlRemoverCursoLayout.setHorizontalGroup(
            pnlRemoverCursoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlRemoverCursoLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jPanel22, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlRemoverCursoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel33, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel34, javax.swing.GroupLayout.DEFAULT_SIZE, 202, Short.MAX_VALUE))
                .addContainerGap(59, Short.MAX_VALUE))
        );
        pnlRemoverCursoLayout.setVerticalGroup(
            pnlRemoverCursoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlRemoverCursoLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(pnlRemoverCursoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlRemoverCursoLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(jLabel33)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel34))
                    .addComponent(jPanel22, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel25)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(100, 100, 100)
                        .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(52, 52, 52))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(pnlCadastrarCurso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(pnlVerCurso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(pnlAlterarCurso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(31, 31, 31)
                        .addComponent(pnlRemoverCurso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(23, 23, 23))))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(jLabel25)))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(pnlCadastrarCurso, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlAlterarCurso, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlVerCurso, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlRemoverCurso, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(129, Short.MAX_VALUE))
        );

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, new java.awt.Color(204, 204, 204)));

        jPanel2.setBackground(new java.awt.Color(245, 250, 247));

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/Aluno/student64x64Color.png"))); // NOI18N

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(19, Short.MAX_VALUE)
                .addComponent(jLabel7)
                .addGap(17, 17, 17))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel7)
                .addContainerGap(18, Short.MAX_VALUE))
        );

        jLabel1.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(102, 102, 102));
        jLabel1.setText("TOTAL DE ALUNOS");

        lblTotalAlunos.setFont(new java.awt.Font("Arial", 1, 33)); // NOI18N
        lblTotalAlunos.setText("34");

        jLabel10.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(22, 163, 74));
        jLabel10.setText("Total cadastrados");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, 142, Short.MAX_VALUE)
                        .addComponent(lblTotalAlunos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(26, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblTotalAlunos)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(21, Short.MAX_VALUE))
        );

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, new java.awt.Color(204, 204, 204)));

        jPanel10.setBackground(new java.awt.Color(254, 250, 246));

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/Professor/pause64x64Color.png"))); // NOI18N

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel10Layout.createSequentialGroup()
                .addContainerGap(19, Short.MAX_VALUE)
                .addComponent(jLabel11)
                .addGap(17, 17, 17))
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel11)
                .addContainerGap(18, Short.MAX_VALUE))
        );

        jLabel12.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(102, 102, 102));
        jLabel12.setText("ALUNOS INATIVOS");

        lblTotalAlunosInativos.setFont(new java.awt.Font("Arial", 1, 33)); // NOI18N
        lblTotalAlunosInativos.setText("34");

        lblPorcentagemAlunoInativo.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblPorcentagemAlunoInativo.setForeground(new java.awt.Color(253, 135, 21));
        lblPorcentagemAlunoInativo.setText("7.4% do total");

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(lblPorcentagemAlunoInativo, javax.swing.GroupLayout.DEFAULT_SIZE, 139, Short.MAX_VALUE)
                        .addComponent(lblTotalAlunosInativos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 197, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(17, Short.MAX_VALUE))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addComponent(jLabel12)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblTotalAlunosInativos)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblPorcentagemAlunoInativo, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(22, Short.MAX_VALUE))
        );

        jPanel13.setBackground(new java.awt.Color(255, 255, 255));
        jPanel13.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, new java.awt.Color(204, 204, 204)));

        jPanel14.setBackground(new java.awt.Color(242, 247, 255));

        jLabel16.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/Aluno/check64x64Color.png"))); // NOI18N

        javax.swing.GroupLayout jPanel14Layout = new javax.swing.GroupLayout(jPanel14);
        jPanel14.setLayout(jPanel14Layout);
        jPanel14Layout.setHorizontalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel14Layout.createSequentialGroup()
                .addContainerGap(19, Short.MAX_VALUE)
                .addComponent(jLabel16)
                .addGap(17, 17, 17))
        );
        jPanel14Layout.setVerticalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel16)
                .addContainerGap(18, Short.MAX_VALUE))
        );

        jLabel17.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(102, 102, 102));
        jLabel17.setText("ALUNOS ATIVOS");

        lblTotalAlunosAtivos.setFont(new java.awt.Font("Arial", 1, 33)); // NOI18N
        lblTotalAlunosAtivos.setText("34");

        lblPorcentagemAlunoAtivo.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblPorcentagemAlunoAtivo.setForeground(new java.awt.Color(102, 102, 255));
        lblPorcentagemAlunoAtivo.setText("91.7% do total");

        javax.swing.GroupLayout jPanel13Layout = new javax.swing.GroupLayout(jPanel13);
        jPanel13.setLayout(jPanel13Layout);
        jPanel13Layout.setHorizontalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jPanel14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(lblPorcentagemAlunoAtivo, javax.swing.GroupLayout.DEFAULT_SIZE, 123, Short.MAX_VALUE)
                        .addComponent(lblTotalAlunosAtivos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(21, Short.MAX_VALUE))
        );
        jPanel13Layout.setVerticalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel13Layout.createSequentialGroup()
                        .addComponent(jLabel17)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblTotalAlunosAtivos)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblPorcentagemAlunoAtivo, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(22, Short.MAX_VALUE))
        );

        jPanel15.setBackground(new java.awt.Color(255, 255, 255));
        jPanel15.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, new java.awt.Color(204, 204, 204)));

        jPanel16.setBackground(new java.awt.Color(249, 246, 253));

        jLabel20.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/Curso/group64x64Colorido.png"))); // NOI18N

        javax.swing.GroupLayout jPanel16Layout = new javax.swing.GroupLayout(jPanel16);
        jPanel16.setLayout(jPanel16Layout);
        jPanel16Layout.setHorizontalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel16Layout.createSequentialGroup()
                .addContainerGap(19, Short.MAX_VALUE)
                .addComponent(jLabel20)
                .addGap(17, 17, 17))
        );
        jPanel16Layout.setVerticalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel16Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel20)
                .addContainerGap(18, Short.MAX_VALUE))
        );

        lblTotalAlunosConcluentes.setFont(new java.awt.Font("Arial", 1, 33)); // NOI18N
        lblTotalAlunosConcluentes.setText("34");

        jLabel21.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(102, 102, 102));
        jLabel21.setText("ALUNOS CONCLUENTES");

        lblPorcentagemConcluentes.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblPorcentagemConcluentes.setForeground(new java.awt.Color(124, 58, 237));
        lblPorcentagemConcluentes.setText("34% do total");

        javax.swing.GroupLayout jPanel15Layout = new javax.swing.GroupLayout(jPanel15);
        jPanel15.setLayout(jPanel15Layout);
        jPanel15Layout.setHorizontalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jPanel16, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(lblTotalAlunosConcluentes, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblPorcentagemConcluentes, javax.swing.GroupLayout.DEFAULT_SIZE, 172, Short.MAX_VALUE))
                    .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(25, Short.MAX_VALUE))
        );
        jPanel15Layout.setVerticalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel15Layout.createSequentialGroup()
                        .addComponent(jLabel21)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblTotalAlunosConcluentes)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblPorcentagemConcluentes, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel16, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(23, Short.MAX_VALUE))
        );

        jLabel24.setFont(new java.awt.Font("Arial", 1, 36)); // NOI18N
        jLabel24.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/Aluno/student64x64.png"))); // NOI18N
        jLabel24.setText("Alunos");
        jLabel24.setIconTextGap(20);

        jLabel8.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jLabel8.setText("Gerencie todas os alunos da instituição.");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel8)
                    .addComponent(jLabel24)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(55, 55, 55)
                            .addComponent(jPanel13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(56, 56, 56)
                            .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel15, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(22, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jLabel24)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel8)
                .addGap(17, 17, 17)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jPanel13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jPanel15, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 16, Short.MAX_VALUE)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void pnlCadastrarCursoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlCadastrarCursoMouseClicked
//        controle.cadastrarAluno("João Pedro Silva", "42.158.963-2", "154.823.756-10", "(11) 99852-1452", "Rua das Flores, 125", "Masculino", LocalDate.of(2005, 4, 12), 1, Campus.MOOCA, Turno.MATUTUINO);
//
//controle.cadastrarAluno("Maria Eduarda Souza", "54.236.985-7", "268.145.789-25", "(11) 99145-2541", "Av. Paulista, 1540", "Feminino", LocalDate.of(2004, 9, 23), 1, Campus.MOOCA, Turno.NOTURNO);
//
//controle.cadastrarAluno("Gabriel Lima Santos", "48.125.785-3", "321.654.987-11", "(11) 99632-7814", "Rua São Bento, 56", "Masculino", LocalDate.of(2003, 2, 8), 1, Campus.MOOCA, Turno.NOTURNO);
//
//controle.cadastrarAluno("Ana Carolina Ribeiro", "37.521.456-1", "458.123.789-14", "(11) 98875-6321", "Rua XV de Novembro, 75", "Feminino", LocalDate.of(2005, 11, 15), 1, Campus.MOOCA, Turno.MATUTUINO);
//
//controle.cadastrarAluno("Lucas Henrique Costa", "41.874.125-9", "563.214.785-41", "(11) 99785-4521", "Rua Bela Vista, 200", "Masculino", LocalDate.of(2004, 5, 28), 1, Campus.MOOCA, Turno.MATUTUINO);
//
//controle.cadastrarAluno("Felipe Martins Oliveira", "51.852.963-4", "698.547.123-52", "(11) 99365-1478", "Rua Augusta, 500", "Masculino", LocalDate.of(2005, 1, 10), 2, Campus.MOOCA, Turno.NOTURNO);
//
//controle.cadastrarAluno("Júlia Ferreira Almeida", "45.632.785-2", "741.258.963-85", "(11) 98954-7812", "Rua Oscar Freire, 302", "Feminino", LocalDate.of(2004, 7, 4), 2, Campus.MOOCA, Turno.MATUTUINO);
//
//controle.cadastrarAluno("Rafael Gomes Pereira", "52.147.896-8", "852.963.741-15", "(11) 99236-5412", "Rua Vergueiro, 890", "Masculino", LocalDate.of(2003, 8, 16), 2, Campus.MOOCA, Turno.NOTURNO);
//
//controle.cadastrarAluno("Isabella Rocha", "39.741.258-7", "936.852.147-45", "(11) 99852-3214", "Rua Afonso Pena, 110", "Feminino", LocalDate.of(2005, 3, 27), 2, Campus.MOOCA, Turno.MATUTUINO);
//
//controle.cadastrarAluno("Gustavo Moreira", "44.852.369-1", "147.258.369-99", "(11) 99541-2587", "Rua Harmonia, 82", "Masculino", LocalDate.of(2004, 12, 2), 2, Campus.MOOCA, Turno.NOTURNO);
//
//controle.cadastrarAluno("Pedro Henrique Alves", "61.258.963-5", "258.369.147-65", "(11) 99123-6547", "Rua das Palmeiras, 50", "Masculino", LocalDate.of(2002, 6, 20), 3, Campus.MOOCA, Turno.MATUTUINO);
//
//controle.cadastrarAluno("Mariana Castro", "63.741.852-1", "369.147.258-88", "(11) 99785-3214", "Rua dos Médicos, 300", "Feminino", LocalDate.of(2003, 9, 11), 3, Campus.MOOCA, Turno.MATUTUINO);
//
//controle.cadastrarAluno("Bruno Carvalho", "58.369.147-7", "471.258.369-77", "(11) 99654-7896", "Rua da Paz, 101", "Masculino", LocalDate.of(2001, 2, 19), 3, Campus.MOOCA, Turno.MATUTUINO);
//
//controle.cadastrarAluno("Camila Nunes", "60.741.258-3", "582.369.147-55", "(11) 99321-4568", "Rua Liberdade, 420", "Feminino", LocalDate.of(2004, 1, 7), 3, Campus.MOOCA, Turno.MATUTUINO);
//
//controle.cadastrarAluno("Eduardo Mendes", "57.852.369-9", "693.147.258-44", "(11) 99885-2147", "Rua das Acácias, 87", "Masculino", LocalDate.of(2003, 4, 24), 3, Campus.MOOCA, Turno.MATUTUINO);
//
//controle.cadastrarAluno("Laura Barbosa", "33.741.258-4", "714.258.369-22", "(11) 99258-7412", "Rua Sete de Setembro, 215", "Feminino", LocalDate.of(2004, 10, 5), 4, Campus.MOOCA, Turno.NOTURNO);
//
//controle.cadastrarAluno("Vinicius Teixeira", "35.852.369-8", "825.369.147-31", "(11) 99563-2145", "Rua Rui Barbosa, 480", "Masculino", LocalDate.of(2003, 12, 14), 4, Campus.MOOCA, Turno.NOTURNO);
//
//controle.cadastrarAluno("Fernanda Lopes", "31.258.963-2", "936.147.258-29", "(11) 99852-1478", "Rua São João, 340", "Feminino", LocalDate.of(2005, 7, 22), 4, Campus.MOOCA, Turno.MATUTUINO);
//
//controle.cadastrarAluno("Ricardo Azevedo", "36.147.258-5", "147.369.258-63", "(11) 99147-2589", "Rua Dom Pedro, 71", "Masculino", LocalDate.of(2004, 1, 9), 4, Campus.MOOCA, Turno.NOTURNO);
//
//controle.cadastrarAluno("Beatriz Moraes", "32.963.741-4", "258.471.369-14", "(11) 99456-1236", "Rua Conselheiro, 90", "Feminino", LocalDate.of(2005, 8, 18), 4, Campus.MOOCA, Turno.MATUTUINO);
//
//controle.cadastrarAluno("Thiago Rodrigues", "27.741.852-6", "369.582.147-75", "(11) 99745-3218", "Rua dos Andradas, 65", "Masculino", LocalDate.of(2004, 3, 15), 5, Campus.MOOCA, Turno.NOTURNO);
//
//controle.cadastrarAluno("Patrícia Freitas", "28.963.741-1", "471.693.258-88", "(11) 99236-4785", "Rua Castro Alves, 77", "Feminino", LocalDate.of(2005, 6, 1), 5, Campus.MOOCA, Turno.MATUTUINO);
//
//controle.cadastrarAluno("Marcelo Vieira", "25.852.147-3", "582.714.369-54", "(11) 99874-5214", "Rua do Comércio, 210", "Masculino", LocalDate.of(2003, 11, 29), 5, Campus.MOOCA, Turno.NOTURNO);
//
//controle.cadastrarAluno("Natália Gomes", "29.147.258-9", "693.825.471-63", "(11) 99521-3698", "Rua São José, 122", "Feminino", LocalDate.of(2004, 5, 13), 5, Campus.MOOCA, Turno.MATUTUINO);
//
//controle.cadastrarAluno("Daniel Fernandes", "26.741.369-2", "714.936.582-77", "(11) 99145-8741", "Rua dos Lírios, 98", "Masculino", LocalDate.of(2005, 1, 30), 5, Campus.MOOCA, Turno.NOTURNO);
        navegacao.abrirAlunoCadastro();
    }//GEN-LAST:event_pnlCadastrarCursoMouseClicked

    private void pnlCadastrarCursoMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlCadastrarCursoMouseEntered
        pnlCadastrarCurso.setBackground(cursoBotaoAcaoCorHover);
    }//GEN-LAST:event_pnlCadastrarCursoMouseEntered

    private void pnlCadastrarCursoMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlCadastrarCursoMouseExited
        pnlCadastrarCurso.setBackground(cursoBotaoAcaoCorNormal);
    }//GEN-LAST:event_pnlCadastrarCursoMouseExited

    private void pnlVerCursoMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlVerCursoMouseEntered
        pnlVerCurso.setBackground(cursoBotaoAcaoCorHover);
    }//GEN-LAST:event_pnlVerCursoMouseEntered

    private void pnlVerCursoMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlVerCursoMouseExited
        pnlVerCurso.setBackground(cursoBotaoAcaoCorNormal);
    }//GEN-LAST:event_pnlVerCursoMouseExited

    private void pnlAlterarCursoMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlAlterarCursoMouseEntered
        pnlAlterarCurso.setBackground(cursoBotaoAcaoCorHover);
    }//GEN-LAST:event_pnlAlterarCursoMouseEntered

    private void pnlAlterarCursoMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlAlterarCursoMouseExited
        pnlAlterarCurso.setBackground(cursoBotaoAcaoCorNormal);
    }//GEN-LAST:event_pnlAlterarCursoMouseExited

    private void pnlRemoverCursoMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlRemoverCursoMouseEntered
        pnlRemoverCurso.setBackground(cursoBotaoAcaoCorHover);
    }//GEN-LAST:event_pnlRemoverCursoMouseEntered

    private void pnlRemoverCursoMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlRemoverCursoMouseExited
        pnlRemoverCurso.setBackground(cursoBotaoAcaoCorNormal);
    }//GEN-LAST:event_pnlRemoverCursoMouseExited

    private void pnlRemoverCursoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlRemoverCursoMouseClicked
        Integer id = getIdSelecionado();;
        if (id == null) {
            JOptionPane.showMessageDialog(this, "Selecione um aluno primeiro.");
            return;
        } else {
            try {
                Aluno aluno = controle.buscarAluno(id);
                int resposta = JOptionPane.showConfirmDialog(this, "Deseja remover o aluno: \n\nID: " + aluno.getID() + " | " + aluno.getNome() + "?", "Confirmação", JOptionPane.YES_NO_OPTION);

                if (resposta == JOptionPane.YES_OPTION) {
                    controle.removerAluno(id);
                    JOptionPane.showMessageDialog(this, "aluno inativado com sucesso");
                    atualizarTela();
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, e.getMessage(), " Erro ao remover aluno", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_pnlRemoverCursoMouseClicked

    private void pnlVerCursoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlVerCursoMouseClicked
        Integer idAluno = getIdSelecionado();
        if (idAluno == null) {
            JOptionPane.showMessageDialog(this, "Selecione um aluno primeiro.");
            return;
        } else {
            navegacao.abrirAlunoVisualizar(idAluno);
        }


    }//GEN-LAST:event_pnlVerCursoMouseClicked

    private void pnlAlterarCursoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlAlterarCursoMouseClicked
        Integer idAluno = getIdSelecionado();
        if (idAluno == null) {
            JOptionPane.showMessageDialog(this, "Selecione um aluno primeiro.");
            return;
        } else {
            navegacao.abrirAlunoAlterar(idAluno);
        }
    }//GEN-LAST:event_pnlAlterarCursoMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JPanel jPanel18;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel20;
    private javax.swing.JPanel jPanel22;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblPorcentagemAlunoAtivo;
    private javax.swing.JLabel lblPorcentagemAlunoInativo;
    private javax.swing.JLabel lblPorcentagemConcluentes;
    private javax.swing.JLabel lblTotalAlunos;
    private javax.swing.JLabel lblTotalAlunosAtivos;
    private javax.swing.JLabel lblTotalAlunosConcluentes;
    private javax.swing.JLabel lblTotalAlunosInativos;
    private javax.swing.JPanel pnlAlterarCurso;
    private javax.swing.JPanel pnlCadastrarCurso;
    private javax.swing.JPanel pnlRemoverCurso;
    private javax.swing.JPanel pnlVerCurso;
    private javax.swing.JTable tableCurso;
    // End of variables declaration//GEN-END:variables
}
