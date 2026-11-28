package model.universidade;

import enums.Turno;
import model.Entidade;
import model.universidade.aulas.Aula;

public class MateriaSemestre extends Entidade {
    private int idMateria;
    private int idSemestre;
    private String nome;
    private Turno turno;
    
    public MateriaSemestre(int iD, int idMateria, int idSemestre, String nome) {
        super(iD);
        this.idSemestre = idSemestre;
        this.idMateria = idMateria;
        this.nome = nome;
    }

    public int getIdMateria() {
        return idMateria;
    }

    public int getIdSemestre() {
        return idSemestre;
    }

    public String getNome() {
        return nome;
    }

    public Turno getTurno() {
        return turno;
    }

    public void setTurno(Turno turno) {
        this.turno = turno;
    }
    
    
    
    
}
