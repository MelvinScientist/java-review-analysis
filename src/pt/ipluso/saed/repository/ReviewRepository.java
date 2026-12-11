package pt.ipluso.saed.repository;

import pt.ipluso.saed.model.Review;
import pt.ipluso.saed.model.Sentiment;
import pt.ipluso.saed.interfaces.Filterable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * Repositório para gestão de Reviews em memória.
 *
 * CONCEITO: REPOSITORY PATTERN
 * - Centraliza acesso aos dados
 * - Abstrai a origem dos dados (memória, BD, ficheiro...)
 * - Fornece operações CRUD (Create, Read, Update, Delete)
 *
 * CONCEITO: IMPLEMENTS INTERFACE
 * - Esta classe IMPLEMENTA Filterable<Review>
 * - Obrigada a ter todos os métodos da interface
 *
 * @author Melvin Pires
 */
public class ReviewRepository implements Filterable<Review> {

    // ============= ATRIBUTOS =============

    /**
     * Cache em memória de todos os reviews.
     *
     * EXPLICAÇÃO: ArrayList é a implementação mais comum de List
     * - Permite duplicados
     * - Mantém ordem de inserção
     * - Acesso rápido por índice
     */
    private final List<Review> reviews;

    // ============= CONSTRUTOR =============

    /**
     * Construtor - inicializa repositório vazio.
     */
    public ReviewRepository() {
        this.reviews = new ArrayList<>();
    }

    // ============= OPERAÇÕES CRUD =============

    /**
     * CREATE - Adiciona novo review.
     *
     * @param review review a adicionar
     * @return true se adicionado com sucesso
     */
    public boolean add(Review review) {
        if (review == null) {
            throw new IllegalArgumentException("Review não pode ser null");
        }
        return reviews.add(review);
    }

    /**
     * CREATE (batch) - Adiciona múltiplos reviews.
     *
     * SOBRECARGA: Mesmo nome 'add', parâmetros diferentes
     *
     * @param reviewList lista de reviews
     */
    public void addAll(List<Review> reviewList) {
        if (reviewList == null || reviewList.isEmpty()) {
            throw new IllegalArgumentException("Lista não pode ser null/vazia");
        }

        reviews.addAll(reviewList);
    }

    /**
     * READ - Encontra review por ID.
     *
     * CONCEITO: OPTIONAL
     * - Container que PODE ou NÃO ter valor
     * - Evita NullPointerException
     * - Força quem chama a verificar se existe
     *
     * USO:
     * Optional<Review> result = repo.findById("123");
     * if (result.isPresent()) {
     *   Review r = result.get();
     * }
     *
     * @param id identificador do review
     * @return Optional com review (ou vazio se não encontrar)
     */
    public Optional<Review> findById(String id) {
        return reviews.stream()
                .filter(r -> r.getId().equals(id))
                .findFirst();
    }

    /**
     * READ - Retorna todos os reviews.
     *
     * ENCAPSULAMENTO: Retorna CÓPIA (não a lista original)
     * - Evita modificações externas acidentais
     *
     * @return nova lista com cópia dos reviews
     */
    @Override
    public List<Review> getAll() {
        return new ArrayList<>(reviews);  // Cópia defensiva
    }

    /**
     * UPDATE - Remove review.
     *
     * @param review review a remover
     * @return true se removido
     */
    public boolean remove(Review review) {
        return reviews.remove(review);
    }

    /**
     * DELETE - Remove por ID.
     *
     * @param id identificador
     * @return true se removido
     */
    public boolean removeById(String id) {
        return reviews.removeIf(r -> r.getId().equals(id));
    }

    /**
     * DELETE ALL - Limpa repositório.
     */
    public void clear() {
        reviews.clear();
    }

    // ============= MÉTODOS DA INTERFACE FILTERABLE =============

    /**
     * IMPLEMENTAÇÃO de Filterable.filterBy()
     *
     * CONCEITO: STREAMS (Java 8+)
     * - Pipeline de operações sobre coleções
     * - Funcional, declarativo, encadeável
     *
     * Exemplo de uso:
     * List<Review> positivos = repo.filterBy(r -> r.getSentiment() == Sentiment.POSITIVE);
     *
     * @param condition predicado (função boolean), se der true continua, se der false é descartado
     * @return lista filtrada
     */
    @Override
    public List<Review> filterBy(Predicate<Review> condition) {
        return reviews.stream()
                .filter(condition)
                .collect(Collectors.toList());
    }


    /**
     * IMPLEMENTAÇÃO de Filterable.countBy()
     *
     * @param condition condição
     * @return quantidade
     */
    @Override
    public long countBy(Predicate<Review> condition) {
        return reviews.stream()
                .filter(condition)
                .count();
    }

    // ============= MÉTODOS DE CONSULTA ESPECÍFICOS =============

    /**
     * Encontra reviews por sentimento.
     *
     * MÉTODO ESPECÍFICO do domínio (não está na interface)
     *
     * @param sentiment tipo de sentimento
     * @return lista de reviews com esse sentimento
     */
    public List<Review> findBySentiment(Sentiment sentiment) {
        return filterBy(r -> r.getSentiment() == sentiment);
    }

    /**
     * Encontra reviews de um filme específico.
     *
     * @param movieTitle título do filme
     * @return reviews desse filme
     */
    public List<Review> findByMovie(String movieTitle) {
        return filterBy(r -> r.getMovieTitle().equalsIgnoreCase(movieTitle));
    }

    /**
     * Encontra reviews com score acima de um valor.
     *
     * @param minScore score mínimo
     * @return reviews com score >= minScore
     */
    public List<Review> findByMinScore(double minScore) {
        return filterBy(r -> r.calculateScore() >= minScore);
    }

    /**
     * Retorna reviews recentes (menos de 30 dias).
     *
     * @return reviews recentes
     */
    public List<Review> findRecentReviews() {
        return filterBy(Review::isRecent);  // Method reference
    }

    /**
     * Retorna quantidade total de reviews.
     *
     * @return tamanho do repositório
     */
    public int size() {
        return reviews.size();
    }

    /**
     * Verifica se repositório está vazio.
     *
     * @return true se vazio
     */
    public boolean isEmpty() {
        return reviews.isEmpty();
    }
}