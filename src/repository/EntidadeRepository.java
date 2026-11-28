package repository;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Arrays;

import enums.Estados;
import interfaces.Crud;
import interfaces.CrudLista;
import model.Entidade;
import utils.RedimensionarArray;

public abstract class EntidadeRepository<T extends Entidade> implements Crud<T>, CrudLista<T>, Serializable {

    private final Class<T> tipo;

    private T[] listaElementos;
    private int tamanho;

    public EntidadeRepository(Class<T> tipo) {
        this.tipo = tipo;
        listaElementos = (T[]) Array.newInstance(tipo, 1);
        tamanho = 0;
    }

    @Override
    public void adicionar(T obj) {
        if (tamanho >= listaElementos.length) {
            listaElementos = RedimensionarArray.aumentarArray(listaElementos);
        }

        listaElementos[tamanho] = obj;
        tamanho++;
    }

    @Override
    public T[] listar() {
        T[] listaAtiva = (T[]) Array.newInstance(tipo, 1);

        int contador = 0;
        for (int i = 0; i < tamanho; i++) {
            if (listaElementos[i] == null) {
                continue;
            }

            if (listaElementos[i].getEstado() == Estados.INATIVO) {
                continue;
            }

            if (contador >= listaAtiva.length) {
                listaAtiva = RedimensionarArray.aumentarArray(listaAtiva);
            }
            listaAtiva[contador] = listaElementos[i];
            contador++;
        }

        listaAtiva = Arrays.copyOf(listaAtiva, contador);
        return listaAtiva;
    }

    @Override
    public T[] listarInativo() {
        T[] listaAtiva = (T[]) Array.newInstance(tipo, 1);

        int contador = 0;
        for (int i = 0; i < tamanho; i++) {
            if (listaElementos[i] == null) {
                continue;
            }

            if (listaElementos[i].getEstado() == Estados.ATIVO) {
                continue;
            }

            if (contador >= listaAtiva.length) {
                listaAtiva = RedimensionarArray.aumentarArray(listaAtiva);
            }
            listaAtiva[contador] = listaElementos[i];
            contador++;
        }

        listaAtiva = Arrays.copyOf(listaAtiva, contador);
        return listaAtiva;
    }

    @Override
    public T[] listarTodos() {
        return Arrays.copyOf(listaElementos, tamanho);
    }

    @Override
    public void deletar(int id) {
        T buscar = buscarPorID(id);

        if (buscar != null) {
            buscar.setEstado(Estados.INATIVO);
        }
    }

    /**
     * deleta de forma definitiva o objeto no array, retirando da lista e
     * redimensioanando
     * @param id
     */
    public void deletarDefinitivo(int id) {
        T buscar = buscarPorID(id);
        if (buscar == null) {
            return;
        }
        for (int i = 0; i < tamanho; i++) {
            if (listaElementos[i].equals(buscar)) {
                for (int j = 0; j < tamanho - 1; j++) {
                    listaElementos[j] = listaElementos[j + 1];
                }

                listaElementos[tamanho - 1] = null;
                tamanho--;
                return;
            }
        }
    }

    @Override
    public T alterar(int id) {
        return buscarPorID(id);
    }

    @Override
    public T buscarPorID(int id) {
        for (int i = 0; i < tamanho; i++) {

            if (listaElementos[i] == null) {
                continue;
            }

            if (listaElementos[i].getID() == id) {
                return listaElementos[i];
            }

        }
        return null;
    }

    /**
     * retorna a quantidade de elementos/objetos na lista que estão ativos
     * @return
     */
    public int quantidadeAtivos() {
        int contador = 0;
        for (int i = 0; i < tamanho; i++) {
            if (listaElementos[i].getEstado() == Estados.ATIVO) {
                contador++;
            }
        }
        return contador;
    }

    /**
     * retorna a quantidade de elementos/objetos na lista que estão inativos
     * soft delete
     * @return
     */
    public int quantidadeInativos() {
        int contador = 0;
        for (int i = 0; i < tamanho; i++) {
            if (listaElementos[i].getEstado() == Estados.INATIVO) {
                contador++;
            }
        }
        return contador;
    }
    
    /**
     * retorna a quantidade total de objetos/elementos da lista
     * @return
     */
    public int quantidadeTotal(){
        return tamanho;
    }
}
