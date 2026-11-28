package model.bidirecional;

import enums.Situacao;

public class AlunoMateriaSemestre  extends Relacionamento{
    private float a1;
    private float a2;
    private float a3;
    private Situacao situacao;

    public AlunoMateriaSemestre(int id, int id1, int id2) {
        super(id, id1, id2);
        this.a1 = 0;
        this.a2 = 0;
        this.a3 = 0;
    }
    public int getIdAluno() {
        return getId1();
    }

    public int getIdMateriaSemestre() {
        return getId2();
    }

    public float notaFinal(){
        float media = a1 + a2 + a3;
        if(media > 0){
            return media / 3;
        } else{
            return 0;
        }
    }
    public float getA1() {
        return a1;
    }
    public float getA2() {
        return a2;
    }
    public float getA3() {
        return a3;
    }
    public Situacao getSituacao() {
        return situacao;
    }

    public void setA1(float a1) {
        this.a1 = a1;
    }

    public void setA2(float a2) {
        this.a2 = a2;
    }

    public void setA3(float a3) {
        this.a3 = a3;
    }

    public void setSituacao(Situacao situacao) {
        this.situacao = situacao;
    }
    
    
}
