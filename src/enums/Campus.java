package enums;

public enum Campus {
    VILA_OLIMPIA(1, "Vila Olimpia", "Rua Casa do Ator, 294 - Vila Olímpia, São Paulo - SP"),
    PAULISTA(2, "Paulista", "Avenida Paulista, 2000 - Bela Vista, São Paulo - SP."),
    MOOCA(3, "Mooca", "Rua Dr. Almeida Lima, 1134 - Mooca, São Paulo - SP."),
    MORUMBI(4, "Morumbi","Avenida Roque Petroni Jr., 630 - Morumbi, São Paulo - SP."),
    SAO_JOSE_DOS_CAMPOS(5, "São josé dos campos", "Avenida Major Benedito R. de Jesus, 393 - Jd. Colinas, São José dos Campos - SP."),
    PIRACICABA(6, "Piracicaba", "Avenida Armando de Salles Oliveira, 2413 - Centro, Piracicaba - SP."),
    SOROCABA(7, "Sorocaba", " Rua da Penha, 1181 - Centro, Sorocaba - SP.");

    private final int ID;
    private String nome, endereco;

    Campus(int id, String nome, String rua){
        this.ID = id;
        this.nome = nome;
        this.endereco = rua;
    }

    public static Campus buscarID(int id){
        for (Campus campus : Campus.values()) {
            if(campus.getID() == id){
                return campus;
            }
        }

        return null;
    }

    public String getNome() {
        return nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public int getID() {
        return ID;
    }
    
    
}
