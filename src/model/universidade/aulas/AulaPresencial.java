package model.universidade.aulas;

import java.time.LocalTime;

import enums.DiaSemana;
import enums.Turno;

public class AulaPresencial extends Aula {
    private String sala;
    private String andar;

    public AulaPresencial(int iD, int idMateriaSemestre, int idProfessor, DiaSemana diaSemana, LocalTime horarioInicio, LocalTime horarioFim, String sala, String andar) {
        super(iD, idMateriaSemestre, idProfessor, diaSemana, horarioInicio, horarioFim);
        this.sala = sala;
        this.andar = andar;
    }

    public String getSala() {
        return sala;
    }

    public String getAndar() {
        return andar;
    }
    
    
}
