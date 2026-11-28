package model;

import java.io.Serializable;

import enums.Estados;

public class Entidade implements Serializable {
    protected final int ID;
    protected Estados estado;

    public Entidade(int iD) {
        ID = iD;
        estado = Estados.ATIVO;
    }

    public int getID() {
        return ID;
    }
    public Estados getEstado() {
        return estado;
    }
    public void setEstado(Estados estado) {
        this.estado = estado;
    }

    
}
