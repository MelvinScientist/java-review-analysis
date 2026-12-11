package pt.ipluso.saed.interfaces;

import java.util.List;
import java.util.function.Predicate;

/**
 * Interface para coleções que suportam filtragem.
 *
 * CONCEITO: GENERICS
 * - <T> significa "tipo genérico"
 * - Pode ser usado com qualquer tipo
 *
 * Exemplo:
 * - Filterable<Review> → trabalha com Review
 * - Filterable<String> → trabalha com String
 *
 * @param <T> tipo dos elementos a filtrar
 * @author Melvin Pires
 */
public interface Filterable<T> {

    /**
     * Filtra elementos usando uma condição.
     *
     * CONCEITO: PREDICATE
     * - Predicate = função que retorna boolean
     * - Usado para testar condições
     *
     * Exemplo de uso:
     * filterBy(review -> review.calculateScore() > 8.0)
     *
     * @param condition condição de filtragem (lambda ou método)
     * @return lista filtrada
     */
    List<T> filterBy(Predicate<T> condition);

    /**
     * Retorna todos os elementos (sem filtro).
     *
     * @return lista completa
     */
    List<T> getAll();

    /**
     * Conta quantos elementos passam na condição.
     *
     * @param condition condição de teste
     * @return quantidade de elementos que passam
     */
    long countBy(Predicate<T> condition);
}