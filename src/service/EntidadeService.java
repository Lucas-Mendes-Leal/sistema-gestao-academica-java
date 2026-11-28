package service;

import model.Entidade;
import repository.BancoDados;

public abstract class EntidadeService<T extends Entidade> {
    protected BancoDados bancoDados;

    public EntidadeService(BancoDados bancoDados) {
        this.bancoDados = bancoDados;
    }

    /**
     * lista os objetos do array
     * @return
     */
    public abstract T[] listar();
    
    /**
     * busca um objeto do array pelo id
     * @param id
     * @return
     */
    public abstract T buscar(int id);
    
    /**
     * remove um elemento
     * @param id
     */
    public abstract void remover(int id);
}
