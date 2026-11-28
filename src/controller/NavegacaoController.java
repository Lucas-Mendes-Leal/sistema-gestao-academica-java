package controller;

import interfaces.AtualizavelTela;
import java.awt.CardLayout;
import java.awt.Component;
import javax.swing.JPanel;
import view.aluno.PanelAlunoAlterar;
import view.aluno.PanelAlunoVisualizar;
import view.curso.PanelCursoAlterar;
import view.curso.PanelCursoVisualizar;
import view.materia.PanelMateriaAlterar;
import view.materia.PanelMateriaVisualizar;
import view.materiaSemestre.PanelMateriaSemestre;
import view.materiaSemestre.PanelMateriaSemestreAlterar;
import view.materiaSemestre.PanelMateriaSemestreVisualizar;
import view.professor.PanelProfessorAlterar;
import view.professor.PanelProfessorVisualizar;
import view.semestre.PanelSemestreVisualizar;

public class NavegacaoController {

    private JPanel container;
    private CardLayout layout;

    public NavegacaoController(JPanel container) {
        this.container = container;
        this.layout = (CardLayout) container.getLayout();
    }

    public void atualizarTela() {
        for (java.awt.Component componente : container.getComponents()) {

            if (componente instanceof AtualizavelTela) {
                ((AtualizavelTela) componente).atualizarTela();
            }

        }
    }

    public void abrirDashboard() {
        atualizarTela();
        layout.show(container, "DASHBOARD");
    }

    public void abrirCurso() {
        atualizarTela();
        layout.show(container, "CURSO");
    }
    public void abrirMateria(){
        atualizarTela();
        layout.show(container, "MATERIA");
    }
    public void abrirProfessor(){
        atualizarTela();
        layout.show(container, "PROFESSOR");
    }
    public void abrirAluno(){
        atualizarTela();
        layout.show(container, "ALUNO");
    }
    public void abrirCursoCadastro() {
        atualizarTela();
        layout.show(container, "CURSO_CADASTRO");
    }
    public void abrirSemestre(){
        atualizarTela();
        layout.show(container, "SEMESTRE");
    }
     public void abrirCursoAlterar(int idCurso){
        atualizarTela();
        for (Component componente : container.getComponents()) {

            if (componente instanceof PanelCursoAlterar) {

                PanelCursoAlterar tela
                        = (PanelCursoAlterar) componente;

                tela.carregarCurso(idCurso);

                break;
            }
        }
        layout.show(container, "CURSO_ALTERAR");
    }
        
    public void abrirCursoVisualizar(int idCurso) {
        atualizarTela();
        for (Component componente : container.getComponents()) {

            if (componente instanceof PanelCursoVisualizar) {

                PanelCursoVisualizar tela
                        = (PanelCursoVisualizar) componente;

                tela.carregarCurso(idCurso);

                break;
            }
        }
        layout.show(container, "CURSO_VISUALIZAR");
    }
    
    public void abrirMateriaCadastro(){
        atualizarTela();
        layout.show(container, "MATERIA_CADASTRO");
    }
    
    public void abrirMateriaVisualizar(int idMateria){
        atualizarTela();
        for (Component componente : container.getComponents()) {

            if (componente instanceof PanelMateriaVisualizar) {

                PanelMateriaVisualizar tela
                        = (PanelMateriaVisualizar) componente;

                tela.carregarMateria(idMateria);

                break;
            }
        }
        layout.show(container, "MATERIA_VISUALIZAR");
    }
   
    public void abrirMateriaAlterar(int idMateria){
        atualizarTela();
        for (Component componente : container.getComponents()) {

            if (componente instanceof PanelMateriaAlterar) {

                PanelMateriaAlterar tela
                        = (PanelMateriaAlterar) componente;

                tela.carregarMateria(idMateria);

                break;
            }
        }
        layout.show(container, "MATERIA_ALTERAR");
    }
    
    public void abrirProfessorCadastro(){
        atualizarTela();
        
        layout.show(container, "PROFESSOR_CADASTRO");
    }
    
    public void abrirProfessorVisualizar(int idProfessor){
        atualizarTela();
        for (Component componente : container.getComponents()) {

            if (componente instanceof PanelProfessorVisualizar) {

                PanelProfessorVisualizar tela
                        = (PanelProfessorVisualizar) componente;

                tela.carregarProfessor(idProfessor);

                break;
            }
        }
        layout.show(container, "PROFESSOR_VISUALIZAR");
    }
    
    public void abrirProfessorAlterar(int idProfessor){
        atualizarTela();
        for (Component componente : container.getComponents()) {

            if (componente instanceof PanelProfessorAlterar) {

                PanelProfessorAlterar tela
                        = (PanelProfessorAlterar) componente;

                tela.carregarProfessor(idProfessor);

                break;
            }
        }
        layout.show(container, "PROFESSOR_ALTERAR");
    }
    
    public void abrirAlunoCadastro(){
        atualizarTela();
        layout.show(container, "ALUNO_CADASTRO");
    }
    
    
    public void abrirAlunoVisualizar(int idAluno){
        atualizarTela();
        for (Component componente : container.getComponents()) {

            if (componente instanceof PanelAlunoVisualizar) {

                PanelAlunoVisualizar tela
                        = (PanelAlunoVisualizar) componente;

                tela.carregarPanelAluno(idAluno);

                break;
            }
        }
        layout.show(container, "ALUNO_VISUALIZAR");
    }
    public void abrirAlunoAlterar(int idAluno){
        atualizarTela();
        for (Component componente : container.getComponents()) {

            if (componente instanceof PanelAlunoAlterar) {

                PanelAlunoAlterar tela
                        = (PanelAlunoAlterar) componente;

                tela.carregarPanelAluno(idAluno);

                break;
            }
        }
        layout.show(container, "ALUNO_ALTERAR");
    }
    
    public void abrirSemestreVisualizar(int idSemestre){
        atualizarTela();
        for (Component componente : container.getComponents()) {

            if (componente instanceof PanelSemestreVisualizar) {

                PanelSemestreVisualizar tela
                        = (PanelSemestreVisualizar) componente;

                tela.carregarPanelSemestre(idSemestre);

                break;
            }
        }
        layout.show(container, "SEMESTRE_VISUALIZAR");
    }
    
    public void abrirTurma(int idSemestre){
        atualizarTela();
        for (Component componente : container.getComponents()) {

            if (componente instanceof PanelMateriaSemestre) {

                PanelMateriaSemestre tela
                        = (PanelMateriaSemestre) componente;

                tela.carregarPanelInfo(idSemestre);

                break;
            }
        }
        layout.show(container, "TURMA");
    }
    public void abrirTurmaVisualizar(int idTurma){
        atualizarTela();
        for (Component componente : container.getComponents()) {

            if (componente instanceof PanelMateriaSemestreVisualizar) {

                PanelMateriaSemestreVisualizar tela
                        = (PanelMateriaSemestreVisualizar) componente;

                tela.carregarPanelInfo(idTurma);

                break;
            }
        }
        layout.show(container, "TURMA_VISUALIZAR");  
    }
    public void abrirTurmaAlterar(int idTurma){
        atualizarTela();
        for (Component componente : container.getComponents()) {

            if (componente instanceof PanelMateriaSemestreAlterar) {

                PanelMateriaSemestreAlterar tela
                        = (PanelMateriaSemestreAlterar) componente;

                tela.carregarPanelInfo(idTurma);

                break;
            }
        }
        layout.show(container, "TURMA_ALTERAR");  
    }
}
