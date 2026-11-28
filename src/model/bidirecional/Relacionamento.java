package model.bidirecional;

import java.io.Serializable;

import model.Entidade;

public class Relacionamento extends Entidade implements Serializable  {
    protected int id1;
    protected int id2;


    public Relacionamento(int id, int id1, int id2){
        super(id);
        this.id1 = id1;
        this.id2 = id2;
    }


    public int getId1() {
        return id1;
    }


    public int getId2() {
        return id2;
    }

}
