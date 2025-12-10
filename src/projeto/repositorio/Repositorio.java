package projeto.repositorio;

import java.util.List;

/**
 * Interface genérica de repositório.
 * Demonstra uso de Generics e abstração para CRUD.
 *
 * @param <T>  Tipo da entidade
 * @param <ID> Tipo do identificador
 */
public interface Repositorio<T, ID> {

    // CREATE / UPDATE (se o ID já existir, considera atualização)
    void adicionar(T entidade);

    // READ - busca por ID
    T buscar(ID id);

    // DELETE - remove por ID
    void remover(ID id);

    // READ - lista todos
    List<T> listarTodos();
}
