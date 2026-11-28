package interfaces;

public interface CrudLista<T> {

    /**
     * lista os objetos no array que estão no estado inativos
     * @return
     */
    public T[] listarInativo();
    
    /**
     * lista os objetos no array independete do estado.
     * @return
     */
    public T[] listarTodos();
}
