package service;

import java.time.LocalTime;
import java.util.Arrays;

import enums.DiaSemana;
import enums.Turno;
import model.Entidade;
import model.universidade.aulas.Aula;
import model.universidade.aulas.AulaEad;
import model.universidade.aulas.AulaPresencial;
import repository.BancoDados;
import utils.RedimensionarArray;

public class AulaService extends EntidadeService<Aula> {

    public AulaService(BancoDados bancoDados) {
        super(bancoDados);
    }

    public void cadastrarAulaEad(int idMateriaSemestre, int idProfessor, int idDiaSemana, LocalTime horarioInicio, LocalTime horarioFim, String plataforma, String linkAula, String codigoAcesso){
        DiaSemana dia = DiaSemana.buscarPorID(idDiaSemana);

        if(dia == null){
            return;
        }

        if(horarioFim.isBefore(horarioInicio)){
            return;
        }
        AulaEad aula = new AulaEad(bancoDados.gerarIdAula(),idMateriaSemestre, idProfessor,dia, horarioInicio, horarioFim, linkAula, plataforma, codigoAcesso);
    }

    public void cadastrarAulaPresencial(int idMateriaSemestre, int idProfessor, int idDiaSemana, LocalTime horarioInicio, LocalTime horarioFim, String sala, String andar){
        DiaSemana dia = DiaSemana.buscarPorID(idDiaSemana);

        if(dia == null){
            return;
        }
        if(horarioFim.isBefore(horarioInicio)){
            return;
        }

        AulaPresencial aula = new AulaPresencial(bancoDados.gerarIdAula(),idMateriaSemestre, idProfessor,dia, horarioInicio, horarioFim, sala, andar);
    }

    @Override
    public Aula[] listar() {
        return bancoDados.getTabelaAula().listar();
    }

    public Aula[] listarAulasDaMateria(int idMateriaSemestre){

        Aula[] aulasDaMateria = new Aula[1];
        int tamanho = 0;
        for (Aula aula : bancoDados.getTabelaAula().listar()) {
            if(aula.getIdMateriaSemestre() == idMateriaSemestre){
                if (tamanho >= aulasDaMateria.length) {
                    aulasDaMateria = RedimensionarArray.aumentarArray(aulasDaMateria);
                }

                aulasDaMateria[tamanho] = aula;
                tamanho++;
            }    
        }

        aulasDaMateria = Arrays.copyOf(aulasDaMateria, tamanho);
        return aulasDaMateria;
    }
    @Override
    public Aula buscar(int id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscar'");
    }

    @Override
    public void remover(int id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'remover'");
    }


    
}
