package model.entidades;

import java.util.Random;

import enums.Campus;
import enums.Turno;
import java.time.LocalDate;
import model.universidade.Curso;

public class Aluno extends Pessoa {
    private long ra;
    private String rg;
    private String cpf;
    private String telefone;
    private String endereco;
    private String sexo;
    private LocalDate dataNascimento;
    private LocalDate dataAdmissao;
    private LocalDate dataFormado;
    private int idCurso;
    private Campus campus;
    private Turno turnoPreferencia;
    private boolean formado;
    private int semestreAtual;

    public Aluno(int iD, String nome, Campus campus, int idCurso) {
        super(iD, nome);
        Random gerarRa = new Random();
        
        long n = (gerarRa.nextInt(888888888) + 111111111);

        this.ra = n;
        this.campus = campus;
        this.idCurso = idCurso;
        setEmail(n + "@ulife.com.br");
        this.formado = false;
    }
    
    public Aluno(int id, String nome, String rg, String cpf, String telefone, String endereco, String sexo, LocalDate dataNascimento, int idCurso, Campus campus, Turno turnoPreferencial){
        super(id, nome);
        Random gerarRa = new Random();
        
        long n = (gerarRa.nextInt(888888888) + 111111111);
        this.ra = n;
        setEmail(ra + "@ulife.com.br");
        this.rg = rg;
        this.cpf = cpf;
        this.telefone = telefone;
        this.endereco = endereco;
        this.sexo = sexo;
        this.dataNascimento = dataNascimento;
        this.idCurso = idCurso;
        this.campus = campus;
        this.turnoPreferencia = turnoPreferencial;
        this.dataAdmissao = LocalDate.now();
    }

    public long getRa() {
        return ra;
    }

    public int getIdCurso() {
        return idCurso;
    }

    public Campus getCampus() {
        return campus;
    }
    public void setCampus(Campus campus) {
        this.campus = campus;
    }

    public void setIdCurso(int idCurso) {
        this.idCurso = idCurso;
    }

    public boolean isFormado() {
        return formado;
    }

    public void setFormado(boolean formado) {
        this.formado = formado;
    }

    public int getSemestreAtual() {
        return semestreAtual;
    }

    public void setSemestreAtual(int semestreAtual) {
        this.semestreAtual = semestreAtual;
    }

    public String getRg() {
        return rg;
    }

    public String getCpf() {
        return cpf;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getEndereco() {
        return endereco;
    }

    public String getSexo() {
        return sexo;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public Turno getTurnoPreferencia() {
        return turnoPreferencia;
    }

    public void setRg(String rg) {
        this.rg = rg;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public void setTurnoPreferencia(Turno turnoPreferencia) {
        this.turnoPreferencia = turnoPreferencia;
    }

    public LocalDate getDataAdmissao() {
        return dataAdmissao;
    }

    public LocalDate getDataFormado() {
        return dataFormado;
    }

    public void setDataFormado(LocalDate dataFormado) {
        this.dataFormado = dataFormado;
    }

    @Override
    public String toString() {
        return super.getNome();
    }
    
    
    
}
