
package enums;


public enum Titulacao {
    LICENCIATURA(1, "Licenciatura"),
    BACHARELADO(2, "Bacharelado"),
    TECNOLOGO(3, "Tecnólogo"),
    ESPECIALIZACAO(4, "Especialização"),
    MESTRADO(5, "Mestrado"),
    DOUTORADO(6, "Doutorado");
    
    private int id;
    private String nome;

    private Titulacao(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public Titulacao buscarPorId(int id){
        for (Titulacao titulacao : Titulacao.values()) {
            if(titulacao.getId() == id){
                return titulacao;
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
    
    
    
    
    
}
