package model.universidade.aulas;

import java.time.LocalTime;

import enums.DiaSemana;
import enums.Turno;

public class AulaEad extends Aula {
    private String linkAula;
    private String plataforma;
    private String codigoAcesso;
    public AulaEad(int iD, int idMateriaSemestre, int idProfessor, DiaSemana diaSemana, LocalTime horarioInicio, LocalTime horarioFim, String linkAula, String plataforma, String codigoAcesso) {
        super(iD, idMateriaSemestre, idProfessor, diaSemana, horarioInicio, horarioFim);
        this.linkAula = linkAula;
        this.plataforma = plataforma;
        this.codigoAcesso = codigoAcesso;
    }
    public String getLinkAula() {
        return linkAula;
    }
    public String getPlataforma() {
        return plataforma;
    }
    public String getCodigoAcesso() {
        return codigoAcesso;
    }

    
}
