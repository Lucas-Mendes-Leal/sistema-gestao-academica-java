package model.entidades;

import model.Entidade;

public abstract class Pessoa extends Entidade {
    private String nome;
    private String email;
    private String senha;

    

    public Pessoa(int iD, String nome) {
        super(iD);
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    
    
}
