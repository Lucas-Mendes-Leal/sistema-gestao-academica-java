package model.universidade;

import java.time.LocalDate;
import model.Entidade;

public class Curso extends Entidade {
    private String nome;
    private int quantidadeSemestres;
    private double mensalidade;
    private String descricao;
    private String codigo;
    private LocalDate dataCriacao;
    private LocalDate dataAlteracao;
    private Integer idCoordenador;

    public Curso(int idCurso, String nome, int quantidadeSemestres, double mensalidade) {
        super(idCurso);
        this.nome = nome;
        this.quantidadeSemestres = quantidadeSemestres;
        this.mensalidade = mensalidade;

    }
    public Curso(int idCurso, String nome, int quantidadeSemestres, double mensalidade, String codigo, String descricao){
        super(idCurso);
        this.nome = nome;
        this.quantidadeSemestres = quantidadeSemestres;
        this.mensalidade = mensalidade;
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public String getNome() {
        return nome;
    }

    public int getQuantidadeSemestres() {
        return quantidadeSemestres;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setQuantidadeSemestres(int quantidadeSemestres) {
        this.quantidadeSemestres = quantidadeSemestres;
    }

    public double getMensalidade() {
        return mensalidade;
    }

    public void setMensalidade(double mensalidade) {
        this.mensalidade = mensalidade;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public LocalDate getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDate dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public LocalDate getDataAlteracao() {
        return dataAlteracao;
    }

    public void setDataAlteracao(LocalDate dataAlteracao) {
        this.dataAlteracao = dataAlteracao;
    }

    public Integer getIdCoordenador() {
        return idCoordenador;
    }

    public void setIdCoordenador(Integer idCoordenador) {
        this.idCoordenador = idCoordenador;
    }

    @Override
    public String toString() {
        return nome;
    }
    
    
}
