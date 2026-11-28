package model.universidade;

import java.time.LocalDate;

import enums.SemestrePeriodo;
import model.Entidade;

public class Semestre extends Entidade {

    private String nome;
    private int ano;
    private SemestrePeriodo periodo; 
    private boolean encerrado;
    private LocalDate dataCadastro;
    private LocalDate dataAlteracao;

    public Semestre(int iD, int ano, SemestrePeriodo periodo) {
        super(iD);
        this.ano = ano;
        this.periodo = periodo;
        this.nome = ano +"/"+ periodo.getId();
        this.encerrado = false;
        this.dataCadastro = LocalDate.now();
    }

    
    public int getAno() {
        return ano;
    }

    public SemestrePeriodo getPeriodo() {
        return periodo;
    }

    public void setEncerrado(boolean encerrado) {
        this.encerrado = encerrado;
    }

    public boolean isEncerrado() {
        return encerrado;
    }

    public String getNome() {
        return nome;
    }

    public LocalDate getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(LocalDate dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    public LocalDate getDataAlteracao() {
        return dataAlteracao;
    }

    public void setDataAlteracao(LocalDate dataAlteracao) {
        this.dataAlteracao = dataAlteracao;
    }
    
}
