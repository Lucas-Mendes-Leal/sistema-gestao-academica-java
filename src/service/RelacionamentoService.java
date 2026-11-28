package service;

import java.lang.reflect.Array;
import java.util.Arrays;

import model.Entidade;
import model.bidirecional.Relacionamento;
import repository.EntidadeRepository;
import repository.RelacionamentoRepository;

public abstract class RelacionamentoService <R extends Relacionamento, E1 extends Entidade, E2 extends Entidade> {
    protected RelacionamentoRepository<R> tabelaRelacionamento;
    protected EntidadeRepository<E1> tabelaEntidade1;
    protected EntidadeRepository<E2> tabelaEntidade2;

    protected Class<E1> tipoE1;
    protected Class<E2> tipoE2;



    public RelacionamentoService(RelacionamentoRepository<R> tabelaRelacionamento, EntidadeRepository<E1> tabelaEntidade1, EntidadeRepository<E2> tabelaEntidade2, Class<E1> tipoEntidade1, Class<E2> tipoEntidade2) {
        this.tabelaRelacionamento = tabelaRelacionamento;
        this.tabelaEntidade1 = tabelaEntidade1;
        this.tabelaEntidade2 = tabelaEntidade2;

        this.tipoE1 = tipoEntidade1;
        this.tipoE2 = tipoEntidade2;
    }


    /**
     * Deixa a classe filha implementar como vai adicionar o registro  na tabela
     */
    public abstract R associar(int id1, int id2);

    /**
     * Remove o relacionamento no repositorio
     * @param id1
     * @param id2
     */
    public void desassociar(int id1, int id2){
        tabelaRelacionamento.remover(tabelaRelacionamento.buscar(id1, id2));
    }
    public void desassociarDefinitvo(int id1, int id2){
        tabelaRelacionamento.removerDefinitivo(tabelaRelacionamento.buscar(id1, id2));
    }
    public R buscar(int id1, int id2){
        return tabelaRelacionamento.buscar(id1, id2);
    }
    public R buscarTodos(int id1, int id2){
        return tabelaRelacionamento.buscarTodos(id1, id2);
    }
    /**
     * Busca no repositorio do relacionamento os ID2 com base no ID1
     * @param id1
     * @return
     */
    public E2[] buscarE2PelaE1(int id1){
        R[] registros = tabelaRelacionamento.buscarID2_pelo_ID1(id1);
        E2[] entidades = (E2[]) Array.newInstance(tipoE2, registros.length);
        int tamanho = 0;
        for (int i = 0; i < registros.length; i++) {
            if(registros[i] == null){
                continue;
            }
            entidades[tamanho] = tabelaEntidade2.buscarPorID(registros[i].getId2());
            tamanho++;
        }

        entidades = Arrays.copyOf(entidades, tamanho);
        return entidades;
    }
    public E2[] buscarE2PelaE1Todos(int id1){
        R[] registros = tabelaRelacionamento.buscarID2_pelo_ID1_Todos(id1);
        E2[] entidades = (E2[]) Array.newInstance(tipoE2, registros.length);
        int tamanho = 0;
        for (int i = 0; i < registros.length; i++) {
            if(registros[i] == null){
                continue;
            }
            entidades[tamanho] = tabelaEntidade2.buscarPorID(registros[i].getId2());
            tamanho++;
        }

        entidades = Arrays.copyOf(entidades, tamanho);
        return entidades;
    }

    /** 
     * Busca no repositorio do relacionamento os ID1 com base no id2
     * @param id2
     * @return o Tipo do Elemento
     */
    public E1[] buscarE1PelaE2(int id2){
        R[] registros = tabelaRelacionamento.buscarID1_pelo_ID2(id2);
        E1[] entidades = (E1[]) Array.newInstance(tipoE1, registros.length);
        int tamanho = 0;
        for (int i = 0; i < registros.length; i++) {
            if(registros[i] == null){
                continue;
            }
            entidades[tamanho] = tabelaEntidade1.buscarPorID(registros[i].getId1());
            tamanho++;
        }
        entidades = Arrays.copyOf(entidades, tamanho);
        return entidades;
    }
    public E1[] buscarE1PelaE2Todos(int id2){
        R[] registros = tabelaRelacionamento.buscarID1_pelo_ID2_Todos(id2);
        E1[] entidades = (E1[]) Array.newInstance(tipoE1, registros.length);
        int tamanho = 0;
        for (int i = 0; i < registros.length; i++) {
            if(registros[i] == null){
                continue;
            }
            entidades[tamanho] = tabelaEntidade1.buscarPorID(registros[i].getId1());
            tamanho++;
        }

        entidades = Arrays.copyOf(entidades, tamanho);
        return entidades;
    }
}

