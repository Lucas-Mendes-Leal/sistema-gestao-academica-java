package model.entidades;

import enums.Titulacao;
import java.time.LocalDate;
import java.util.Random;

public class Professor extends Pessoa {
    private long raProfessor;
    private String formacao;
    private Titulacao titulacao;
    private String cpf;
    private String telefone;
    private LocalDate dataNascimento;
    private LocalDate dataContratacao;
    private LocalDate dataDemissao;
    private String sobreMim;

    public Professor(int iD, String nome, String formacao, LocalDate dataContratacao) {
        super(iD, nome);
        Random gerarRa = new Random();
        long n = (gerarRa.nextInt(888888888) + 111111111);
        this.raProfessor =  n;
        this.formacao = formacao;
        this.dataContratacao = dataContratacao;
        setEmail(n + "@ulife.prof.com.br");
    }

    public Professor(int iD, String nome, String email, String formacao, Titulacao titulacao, String cpf, String telefone, LocalDate dataNascimento, LocalDate dataContratacao) {
        super(iD, nome);
        this.formacao = formacao;
        this.titulacao = titulacao;
        this.cpf = cpf;
        this.telefone = telefone;
        this.dataNascimento = dataNascimento;
        this.dataContratacao = dataContratacao;
        
        Random gerarRa = new Random();
        long n = (gerarRa.nextInt(888888888) + 111111111);
        this.raProfessor = n;
        setEmail(email + "@ulife.com.br");
        
        this.dataDemissao = null;
    }

    public long getRaProfessor() {
        return raProfessor;
    }
    public String getFormacao() {
        return formacao;
    }

    public void setFormacao(String formacao) {
        this.formacao = formacao;
    }

    public Titulacao getTitulacao() {
        return titulacao;
    }

    public void setTitulacao(Titulacao titulacao) {
        this.titulacao = titulacao;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public LocalDate getDataContratacao() {
        return dataContratacao;
    }

    public String getSobreMim() {
        return sobreMim;
    }

    public void setSobreMim(String sobreMim) {
        this.sobreMim = sobreMim;
    }

    public LocalDate getDataDemissao() {
        return dataDemissao;
    }

    public void setDataDemissao(LocalDate dataDemissao) {
        this.dataDemissao = dataDemissao;
    }
    
    
    



    
    @Override
    public String toString() {
        return super.getNome();
    }

    
}
