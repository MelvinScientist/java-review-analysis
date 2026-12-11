package pt.ipluso.saed.exceptions;

/**
 * Exceção lançada quando há erro ao gerar relatório.
 *
 * Causas comuns:
 * - Não tem permissão para escrever no diretório
 * - Disco cheio
 * - Caminho inválido
 *
 * @author Melvin Pires
 */
public class ReportGenerationException extends Exception {

    public ReportGenerationException(String message) {
        super(message);
    }

    public ReportGenerationException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Construtor com caminho do ficheiro.
     *
     * @param message descrição
     * @param filePath caminho onde tentou escrever
     */
    public ReportGenerationException(String message, String filePath) {
        super(String.format("%s - Ficheiro: %s", message, filePath));
    }
}