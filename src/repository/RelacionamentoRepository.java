package repository;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Arrays;

import enums.Estados;
import model.bidirecional.CursoMateria;
import model.bidirecional.Relacionamento;
import utils.RedimensionarArray;

public abstract class RelacionamentoRepository<T extends Relacionamento> implements Serializable {
    private final Class<T> tipo;

    private T[] listaRegistros;
    private int tamanho;

    protected RelacionamentoRepository(Class<T> tipo) {
        this.tipo = tipo;
        listaRegistros = (T[]) Array.newInstance(tipo, 1);
        tamanho = 0;
    }
    //se já existe mais estava inativo ele reativa novamente, agora senão existe ele cria a devolve o elemento criado
    
    /**
     * adicionar um registro a lista, de um relacionamento, caso o registro já
     * exista dentro da lista ele so reativa (muda estado para ATIVO)
     * @param registro
     * @return
     */
    public T adicionar(T registro) {
        if(registro == null){
            throw new IllegalArgumentException("Registro não pode ser nulo");
        }

        if(tamanho >= listaRegistros.length){
            listaRegistros = RedimensionarArray.aumentarArray(listaRegistros);
        }
        boolean jaExiste = false;
        int indice = 0;

        for (int i = 0; i < tamanho; i++) {
            if(listaRegistros[i].getId1() == registro.getId1() && listaRegistros[i].getId2() == registro.getId2()){
                listaRegistros[i].setEstado(Estados.ATIVO);
                jaExiste = true;
                indice = i;
            }
        }
        if(jaExiste == false){
            listaRegistros[tamanho] = registro;
            tamanho++;
            return listaRegistros[tamanho - 1];
        } else{
            return listaRegistros[indice];
        }
        // for (int i = 0; i < listaRegistros.length; i++) {
        //     if(listaRegistros[i] == null){
        //         listaRegistros[i] = registro;
        //         tamanho++;
        //     }
        //     continue;
        // }
        // listaRegistros = RedimensionarArray.aumentarArray(listaRegistros);
        // adicionar(registro);
    }

    /**
     * adicionar varios registro de uma unica vez, no fima adicionar um registro a lista, de um relacionamento, caso o registro já
     * exista dentro da lista ele so reativa (muda estado para ATIVO)
     * @param registros
     */
    public void adicionar(T[] registros){
        for (T t : registros) {
            adicionar(t);
        }
    }

    /**
     * faz um soft delete, ao inves de remover no array/lista ele so muda o estado
     * para inativo
     * @param registro
     */
    public void remover(T registro){

        if(registro == null){
            throw new IllegalArgumentException("Registro não pode ser nulo");
        }


        for (int i = 0; i < tamanho; i++) {
            if(listaRegistros[i].equals(registro)){
                listaRegistros[i].setEstado(Estados.INATIVO);
                return;
            }
        }

    }
    
    /**
     * remove verdadeiramente o registro da lista, então o objeto/instancia se perde
     * @param registro
     */
    public void removerDefinitivo(T registro){
        if(registro == null){
            throw new IllegalArgumentException("Registro não pode ser nulo");
        }


        for (int i = 0; i < tamanho; i++) {
            if(listaRegistros[i].equals(registro)){
                for (int j = i; j < tamanho-1; j++) {
                    listaRegistros[j] = listaRegistros[j + 1];
                }

                listaRegistros[tamanho - 1] = null;
                tamanho--;
                return;
            }
        }
    }

    /**
     * faz o soft delete (mudar estado para inativo) de varios registro de uma unica vez
     * @param registro
     */
    public void remover(T[] registro){
        for (T t : registro) {
            remover(t);
        }
    }

    /**
     * remove definitivamente varios registro de uma vez
     * @param registro
     */
    public void removerDefinitivo(T[] registro){
        for (T t : registro) {
            removerDefinitivo(t);
        }
    }
    // public T[] listar(){
    //     return listaRegistros;
    // }
    
    /**
     * busca um elemento/objeto na lista com estado ATIVO, com base nos dois ID, se algum elemento tiver esses dois ID ele retorna, senão retorna null
     * @param id1
     * @param id2
     * @return
     */
    public T buscar(int id1, int id2){
        for (int i = 0; i < tamanho; i++) {
            if(listaRegistros[i] == null){
                continue;
            }
            if(listaRegistros[i].getId1() == id1 && listaRegistros[i].getId2() == id2){
                if(listaRegistros[i].getEstado() == Estados.INATIVO){
                    continue;
                }

                return listaRegistros[i];
            }
        }

        return null;
    }

    /**
     * busca um elemento/objeto na lista com estado INATIVO, com base nos dois ID, se algum elemento tiver esses dois ID ele retorna, senão retorna null
     * @param id1
     * @param id2
     * @return
     */
    public T buscarInativo(int id1, int id2){
        for (int i = 0; i < tamanho; i++) {
            if(listaRegistros[i] == null){
                continue;
            }
            if(listaRegistros[i].getId1() == id1 && listaRegistros[i].getId2() == id2){
                if(listaRegistros[i].getEstado() == Estados.ATIVO){
                    continue;
                }

                return listaRegistros[i];
            }
        }

        return null;
    }

    /**
     * busca um elemento/objeto na lista independente do estado, com base nos dois ID, se algum elemento tiver esses dois ID ele retorna, senão retorna null
     * @param id1
     * @param id2
     * @return
     */
    public T buscarTodos(int id1, int id2){
        for (int i = 0; i < tamanho; i++) {
            if(listaRegistros[i] == null){
                continue;
            }
            if(listaRegistros[i].getId1() == id1 && listaRegistros[i].getId2() == id2){

                return listaRegistros[i];
            }
        }

        return null;
    }
    /**
     * busca todos os ID2 com base no ID1 que estejam ativos, no final devolve os registro correspondente
     * @param id
     * @return array dos registro.
     */
    public T[] buscarID1_pelo_ID2(int id){
        
        T[] elementosAchados = (T[]) Array.newInstance(tipo, 1);
        int achados = 0;

        for (int i = 0; i < tamanho; i++) {
            if(listaRegistros[i] == null){
                continue;
            }
            if(listaRegistros[i].getEstado() == Estados.INATIVO){
                continue;
            }

            if(listaRegistros[i].getId2() == id){
                if(elementosAchados.length <= achados){
                    elementosAchados = RedimensionarArray.aumentarArray(elementosAchados);
                }

                elementosAchados[achados] = listaRegistros[i];
                achados++;
            }

        }

        elementosAchados = Arrays.copyOf(elementosAchados, achados);

        return elementosAchados;
    }

    /**
     * busca todos os ID2 com base no ID1 que estejam inativos, no final devolve os registro correspondente
     * @param id
     * @return
     */
    public T[] buscarID1_pelo_ID2_Inativos(int id){
        
        T[] elementosAchados = (T[]) Array.newInstance(tipo, 1);
        int achados = 0;

        for (int i = 0; i < tamanho; i++) {
            if(listaRegistros[i] == null){
                continue;
            }
            if(listaRegistros[i].getEstado() == Estados.ATIVO){
                continue;
            }

            if(listaRegistros[i].getId2() == id){
                if(elementosAchados.length <= achados){
                    elementosAchados = RedimensionarArray.aumentarArray(elementosAchados);
                }

                elementosAchados[achados] = listaRegistros[i];
                achados++;
            }

        }

        elementosAchados = Arrays.copyOf(elementosAchados, achados);

        return elementosAchados;
    }

    /**
     *busca todos os ID2 com base no ID1 independente do estado, no final devolve os registro correspondente
     * @param id
     * @return
     */
    public T[] buscarID1_pelo_ID2_Todos(int id){
        
        T[] elementosAchados = (T[]) Array.newInstance(tipo, 1);
        int achados = 0;

        for (int i = 0; i < tamanho; i++) {
            if(listaRegistros[i] == null){
                continue;
            }

            if(listaRegistros[i].getId2() == id){
                if(elementosAchados.length <= achados){
                    elementosAchados = RedimensionarArray.aumentarArray(elementosAchados);
                }

                elementosAchados[achados] = listaRegistros[i];
                achados++;
            }

        }

        elementosAchados = Arrays.copyOf(elementosAchados, achados);

        return elementosAchados;
    }
    /**
     * busca todos os ID1 com base no ID2 com estado ativo, no final devolve os registro correspondente
     * @param idCurso
     * @return array dos registro.
     */
    public T[] buscarID2_pelo_ID1(int id){
        T[] elementosAchados = (T[]) Array.newInstance(tipo, 1);
        int achados = 0;
        for (int i = 0; i < tamanho; i++) {
            if(listaRegistros[i] == null){
                continue;
            }
            if(listaRegistros[i].getEstado() == Estados.INATIVO){
                continue;
            }
            if(listaRegistros[i].getId1() == id){
                if(elementosAchados.length <= achados){
                    elementosAchados = RedimensionarArray.aumentarArray(elementosAchados);
                }

                elementosAchados[achados] = listaRegistros[i];
                achados++;
            }

        }

        return elementosAchados;
    }

    /**
     * busca todos os ID1 com base no ID2 com estado inativo, no final devolve os registro correspondente
     * @param id
     * @return
     */
    public T[] buscarID2_pelo_ID1_Inativos(int id){
        T[] elementosAchados = (T[]) Array.newInstance(tipo, 1);
        int achados = 0;
        for (int i = 0; i < tamanho; i++) {
            if(listaRegistros[i] == null){
                continue;
            }
            if(listaRegistros[i].getEstado() == Estados.ATIVO){
                continue;
            }
            if(listaRegistros[i].getId1() == id){
                if(elementosAchados.length <= achados){
                    elementosAchados = RedimensionarArray.aumentarArray(elementosAchados);
                }

                elementosAchados[achados] = listaRegistros[i];
                achados++;
            }

        }

        return elementosAchados;
    }
    
    /**
     *busca todos os ID1 com base no ID2 indepedente do estado, no final devolve os registro correspondente
     * @param id
     * @return
     */
    public T[] buscarID2_pelo_ID1_Todos(int id){
        T[] elementosAchados = (T[]) Array.newInstance(tipo, 1);
        int achados = 0;
        for (int i = 0; i < tamanho; i++) {
            if(listaRegistros[i] == null){
                continue;
            }
            if(listaRegistros[i].getId1() == id){
                if(elementosAchados.length <= achados){
                    elementosAchados = RedimensionarArray.aumentarArray(elementosAchados);
                }

                elementosAchados[achados] = listaRegistros[i];
                achados++;
            }

        }

        return elementosAchados;
    }
}
