package pt.ipluso.saed.exceptions;

/**
 * Exceção lançada quando o formato do dataset CSV é inválido.
 *
 * CONCEITO: CHECKED EXCEPTION
 * - Extends Exception (não RuntimeException)
 * - OBRIGA quem chama a tratar (try-catch ou throws)
 * - Usado para erros RECUPERÁVEIS
 *
 * Exemplos de uso:
 * - Ficheiro CSV sem cabeçalhos
 * - Colunas em falta
 * - Formato incompatível
 *
 * @author Melvin Pires
 */
public class InvalidDatasetFormatException extends Exception {

    /**
     * Construtor com mensagem simples.
     *
     * @param message descrição do erro
     */
    public InvalidDatasetFormatException(String message) {
        super(message);
    }

    /**
     * Construtor com mensagem e causa raiz.
     *
     * EXPLICAÇÃO: Permite "embrulhar" outra exceção
     *
     * Exemplo:
     * try {
     *   // código que lança IOException
     * } catch (IOException e) {
     *   throw new InvalidDatasetFormatException("Erro ao ler CSV", e);
     * }
     *
     * @param message descrição do erro
     * @param cause exceção original que causou este erro
     */
    public InvalidDatasetFormatException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Construtor com linha específica do erro.
     *
     * SOBRECARGA: Mesmo nome, parâmetros diferentes
     *
     * @param message descrição
     * @param lineNumber número da linha com erro
     */
    public InvalidDatasetFormatException(String message, int lineNumber) {
        super(String.format("%s (linha %d)", message, lineNumber));
    }
}