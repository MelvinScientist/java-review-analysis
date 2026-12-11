package pt.ipluso.saed.exceptions;

/**
 * Exceção lançada quando o dataset está vazio.
 *
 * Casos de uso:
 * - Ficheiro CSV sem dados (só cabeçalhos)
 * - Filtros que resultam em 0 reviews
 * - Import de ficheiro vazio
 *
 * @author Melvin Pires
 */
public class EmptyDatasetException extends Exception {

    /**
     * Construtor padrão com mensagem genérica.
     */
    public EmptyDatasetException() {
        super("O dataset está vazio. Não há dados para processar.");
    }

    /**
     * Construtor com mensagem customizada.
     *
     * @param message descrição do erro
     */
    public EmptyDatasetException(String message) {
        super(message);
    }

    /**
     * Construtor com mensagem e causa raiz.
     *
     * @param message descrição
     * @param cause exceção que causou este erro
     */
    public EmptyDatasetException(String message, Throwable cause) {
        super(message, cause);
    }
}