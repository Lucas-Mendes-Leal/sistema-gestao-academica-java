package enums;

public enum DiaSemana {
    SEGUNDA_FEIRA(1, "Segunda-feira"),
    TERCA_FEIRA(2, "Terça-feira"),
    QUARTA_FEIRA(3, "Quarta-feira"),
    QUINTA_FEIRA(4, "Quinta-feira"),
    SEXTA_FEIRA(5, "Sexta-feira"),
    SABADO(6,"Sabado"),
    DOMINGO(7,"Domingo");
    
    private int ID;
    private String nome;

    private DiaSemana(int id, String nome) {
        this.ID = id;
        this.nome = nome;
    }

    public static DiaSemana buscarPorID(int id){
        for (DiaSemana dia : DiaSemana.values()) {
            if(dia.getID() == id){
                return dia;
            }
        }
        return null;
    }

    public int getID() {
        return ID;
    }
    public String getNome() {
        return nome;
    }
    

    
}
