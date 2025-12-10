package projeto.exception;

/**
 * Exceção personalizada para regras de negócio.
 * Requisito: Exceção de negócio.
 */
public class NegocioException extends Exception {
    public NegocioException(String mensagem) {
        super(mensagem);
    }
}

