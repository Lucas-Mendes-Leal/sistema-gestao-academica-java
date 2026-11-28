package utils;

import java.util.Arrays;

public class Lista<T> {
    private T[] elementos;

    private int tamanho;

    public Lista() {
        elementos = (T[]) new Object[1];
        tamanho = 0;
    }

    /**
     * Adiciona um elemento ao array.
     * 
     * @param obj
     * 
     */
    public void adicionar(T obj) {
        if (tamanho >= elementos.length) {
            aumentarArray();
        }

        elementos[tamanho] = obj;
        tamanho++;
    }

    /**
     * Limpa todos os elementos dentro do array, deixando ele novamente vazio.
     */
    public void limparTudo() {
        elementos = (T[]) new Object[1];
        tamanho = 0;
    }

    /**
     * Se o array estiver vazio/sem elementos retorna TRUE, caso tiver pelo menos 1
     * elemento ele retorna FALSE.
     * 
     * @return boolean.
     */
    public boolean estaVazio() {
        if (tamanho == 0) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * Retorna a quantidade de elementos dentro do array.
     * 
     * @return int.
     */
    public int tamanho() {
        return tamanho;
    }

    /**
     * Verifica se existe o elemento no indice indicado, se existir retorna o
     * elemento.
     * 
     * @param indice
     * @return Tipo da lista.
     * @throws IndexOutOfBoundsException Erro caso o indice indicado não seja
     *                                   valido.
     */
    public T pegar(int indice) {
        if (indice > tamanho) {
            throw new IndexOutOfBoundsException("Indice invalido");
        }

        return elementos[indice];
    }

    /**
     * Verifica se existe o elemento dentro do array, se existir retorna o elemento.
     * 
     * @param obj
     * @return Tipo da lista.
     * @throws NullPointerException Erro caso o elemento não for encontrado.
     */
    public T pegar(T obj) {
        T elemento = null;

        for (int i = 0; i < tamanho; i++) {
            if (elementos[i].equals(obj)) {
                elemento = elementos[i];
            }
        }

        if (elemento == null) {
            throw new IllegalArgumentException("Elemento não encontrado");
        }

        return elemento;
    }

    public T pegarPrimeiro() {
        return elementos[0];
    }

    public T pegarUltimo() {
        return elementos[tamanho - 1];
    }

    /**
     * Verifica se o elemento existe dentro do array, caso existir retorna TRUE,
     * senão retorna FALSE.
     * 
     * @param obj
     * @return boolean
     */
    public boolean contem(T obj) {
        boolean contem = false;
        for (int i = 0; i < tamanho; i++) {
            if (elementos[i].equals(obj)) {
                contem = true;
            }
        }
        return contem;
    }

    /**
     * Remove o elementro dentro do array se o objeto for encontrado.
     * 
     * @param obj
     * @throws IndexOutOfBoundsException Ocorre erro se indice informado for
     *                                   invalido ou não existir elemento nesse
     *                                   indice.
     */
    public void remover(T obj) {
        for (int i = 0; i < tamanho; i++) {
            if (elementos[i] == obj) {
                int indice = i;
                remover(indice);
                break;
            }
        }

    }

    /**
     * Remove o elemento dentro do array pelo indice informado.
     * 
     * @param indice
     * @throws IndexOutOfBoundsException Ocorre erro se indice informado for
     *                                   invalido ou não existir elemento nesse
     *                                   indice.
     */
    public void remover(int indice) {
        if (indice >= tamanho) {
            throw new IndexOutOfBoundsException("Indice invalido");
        }

        if (elementos[indice] == null) {
            throw new IndexOutOfBoundsException("Não existe objeto nesse indice");
        }

        for (int i = indice; i < tamanho - 1; i++) {
            elementos[i] = elementos[i + 1];
        }

        elementos[tamanho - 1] = null;
        tamanho--;
    }

    public int buscarIndiceElemento(T obj) {
        for (int i = 0; i < tamanho; i++) {
            if (elementos[i].equals(obj)) {
                return i;
            }
        }

        throw new IllegalArgumentException("Elemento não encontrado");
    }

    public void trocarPosicoes(int indice1, int indice2) {
        if (indice1 >= tamanho || indice2 >= tamanho) {
            throw new IndexOutOfBoundsException("Indice invalido");
        }

        T elemento1 = elementos[indice1];
        T elemento2 = elementos[indice2];

        elementos[indice2] = elemento1;
        elementos[indice1] = elemento2;
    }

    public void trocaPosicoes(T elemento1, T elemento2) {
        int indice1 = buscarIndiceElemento(elemento1);
        int indice2 = buscarIndiceElemento(elemento2);

        trocarPosicoes(indice1, indice2);
    }

    public T substituirElemento(int indice, T novoElemento) {
        if (indice >= tamanho) {
            throw new IndexOutOfBoundsException("Indice invalido");
        }

        if (novoElemento == null) {
            throw new NumberFormatException("O novo elemento não pode ser NULL");
        }

        T antigoElmento = elementos[indice];
        elementos[indice] = novoElemento;

        return antigoElmento;
    }

    public void substituirElemento(T antigoElemento, T novoElemento) {
        int indiceAntigo = buscarIndiceElemento(antigoElemento);

        substituirElemento(indiceAntigo, novoElemento);
    }

    public void inverter() {
        T[] listaInvetida = (T[]) new Object[elementos.length];
        int contador = 0;

        for (int i = tamanho - 1; i >= 0; i--) {
            listaInvetida[contador] = elementos[i];
            contador++;
        }

        elementos = listaInvetida;
    }

    private void aumentarArray() {
        elementos = Arrays.copyOf(elementos, elementos.length + (elementos.length / 2) + 1);
    }
}
