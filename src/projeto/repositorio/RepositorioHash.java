package projeto.repositorio;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/**
 * Classe genérica para gerenciamento de entidades usando HashMap.
 * Requisito: Classe genérica com Function para ID.
 *
 * @param <T>  Tipo da entidade
 * @param <ID> Tipo do ID
 */
public class RepositorioHash<T, ID> implements Repositorio<T, ID> {

    private Map<ID, T> mapa;
    private Function<T, ID> extratorId;

    public RepositorioHash(Function<T, ID> extratorId) {
        this.mapa = new HashMap<>();
        this.extratorId = extratorId;
    }

    @Override
    public void adicionar(T entidade) {
        ID id = extratorId.apply(entidade);
        if (mapa.containsKey(id)) {
            System.out.println("Aviso: Substituindo item com ID " + id + " (UPDATE)");
        }
        mapa.put(id, entidade);
    }

    @Override
    public T buscar(ID id) {
        return mapa.get(id);
    }

    @Override
    public void remover(ID id) {
        mapa.remove(id);
    }

    @Override
    public List<T> listarTodos() {
        return new ArrayList<>(mapa.values());
    }
}


