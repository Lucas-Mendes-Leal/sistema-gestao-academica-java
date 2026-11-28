package model.universidade.aulas;

import java.time.LocalTime;

import enums.DiaSemana;
import enums.Turno;
import model.Entidade;

public abstract class Aula extends Entidade {
    private int idMateriaSemestre;
    private int idProfessor;
    private DiaSemana diaSemana;
    // private Turno turno;
    private LocalTime horarioInicio;
    private LocalTime horarioFim;

    public Aula(int iD, int idMateriaSemestre, int idProfessor, DiaSemana diaSemana, LocalTime horarioInicio, LocalTime horarioFim) {
        super(iD);
        this.idMateriaSemestre = idMateriaSemestre;
        this.idProfessor = idProfessor;
        this.diaSemana = diaSemana;
        // this.turno = turno;
        this.horarioInicio = horarioInicio;
        this.horarioFim = horarioFim;
    }

    public int getIdMateriaSemestre() {
        return idMateriaSemestre;
    }

    public int getIdProfessor() {
        return idProfessor;
    }

    public DiaSemana getDiaSemana() {
        return diaSemana;
    }

    public LocalTime getHorarioInicio() {
        return horarioInicio;
    }

    public LocalTime getHorarioFim() {
        return horarioFim;
    }
    
}
