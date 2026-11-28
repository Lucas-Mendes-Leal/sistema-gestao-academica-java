package interfaces;

public interface Crud<T> {

    /**
     * adiciona um objeto ao array
     * @param obj
     */
    public void adicionar(T obj);
    
    /**
     * lista os objetos do array se o estado for ativo
     * @return
     */
    public T[] listar();
    
    /**
     * deleta o objeto do array pelo id
     * @param id
     */
    public void deletar(int id);
    
    /**
     * altera um objeto do array pelo id
     * @param id
     * @return
     */
    public T alterar(int id);
    
    /**
     * busca um objeto no array pelo id
     * @param id
     * @return
     */
    public T buscarPorID(int id);
}
