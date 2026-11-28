package enums;

import java.time.LocalDate;
import java.time.Month;

public enum SemestrePeriodo {
    INICIO_MEIO(1,Month.FEBRUARY, Month.JUNE, "1° periodo") {
        @Override
        public String getDescricao() {
            return "Do inicio de Fevereiro ate fim de junho";
        }
    },
    MEIO_FIM(2, Month.AUGUST, Month.DECEMBER, "2° periodo") {
        @Override
        public String getDescricao() {
            return "Do inicio de Agosto ate fim de dezembro";        
        }
    };

    private int id;
    private String nome;
    private Month dataInicio;
    private Month dataFim;

    SemestrePeriodo(int id, Month dataInicio, Month dataFim, String nome){
        this.id = id;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.nome = nome;
    }

    public abstract String getDescricao();


    public static SemestrePeriodo buscarPorID(int id){
        for (SemestrePeriodo periodo : SemestrePeriodo.values()) {
            if(periodo.getId() == id){
                return periodo;
            }
        }
        return null;
    }
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public Month getDataInicio() {
        return dataInicio;
    }

    public Month getDataFim() {
        return dataFim;
    }
    
}
