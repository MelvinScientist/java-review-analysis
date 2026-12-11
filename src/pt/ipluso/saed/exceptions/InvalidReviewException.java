package pt.ipluso.saed.exceptions;

/**
 * Exceção lançada quando um review tem dados inválidos.
 *
 * CONCEITO: UNCHECKED EXCEPTION
 * - Extends RuntimeException
 * - NÃO obriga a tratar (opcional try-catch)
 * - Usado para ERROS DE PROGRAMAÇÃO
 *
 * Diferença entre CHECKED vs UNCHECKED:
 *
 * CHECKED (extends Exception):
 * - Erros esperados/recuperáveis
 * - Obriga tratamento
 * - Ex: ficheiro não encontrado
 *
 * UNCHECKED (extends RuntimeException):
 * - Erros de programação/bugs
 * - Tratamento opcional
 * - Ex: null pointer, índice inválido
 *
 * @author Melvin Pires
 */
public class InvalidReviewException extends RuntimeException {

    public InvalidReviewException(String message) {
        super(message);
    }

    public InvalidReviewException(String message, Throwable cause) {
        super(message, cause);
    }
}