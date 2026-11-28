package model.universidade;

import java.time.LocalDate;
import model.Entidade;

public class Materia extends Entidade{
    private String nome;
    private int cargaHoraria;
    private Integer idPreRequisitoMateria;
    private int semestreIdeal;
    private String descricao;
    private String codigo;
    private LocalDate dataCriacao;
    private LocalDate dateAlteracao;
    
    public Materia(int idMateria, String nome) {
        super(idMateria);
        this.nome = nome;
    }
    
    public Materia(int idMateria, String nome, int cargaHoraria, int semestreIdeal){
        super(idMateria);
        this.nome = nome;
        this.cargaHoraria = cargaHoraria;
        this.semestreIdeal = semestreIdeal;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(int cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }

    public Integer getIdPreRequisitoMateria() {
        return idPreRequisitoMateria;
    }

    public void setIdPreRequisitoMateria(Integer idPreRequisitoMateria) {
        this.idPreRequisitoMateria = idPreRequisitoMateria;
    }

    public int getSemestreIdeal() {
        return semestreIdeal;
    }

    public void setSemestreIdeal(int semestreIdeal) {
        this.semestreIdeal = semestreIdeal;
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

    public LocalDate getDateAlteracao() {
        return dateAlteracao;
    }

    public void setDateAlteracao(LocalDate dateAlteracao) {
        this.dateAlteracao = dateAlteracao;
    }

    @Override
    public String toString() {
        return nome;
    }

    
}
