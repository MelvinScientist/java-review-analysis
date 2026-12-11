package pt.ipluso.saed.model;

import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

/**
 * Classe ABSTRATA que representa um review de filme.
 *
 * CONCEITOS DEMONSTRADOS:
 * - ABSTRAÇÃO: classe abstrata com métodos abstratos
 * - ENCAPSULAMENTO: atributos private, getters/setters
 * - POLIMORFISMO: método abstrato implementado diferente em cada subclasse
 *
 * Esta classe NÃO pode ser instanciada diretamente.
 * Só pode criar objetos das subclasses (PositiveReview, NegativeReview, etc.)
 *
 * @author Melvin Pires
 */
public abstract class Review {

    // ============= ATRIBUTOS (ENCAPSULAMENTO - todos PRIVATE) =============

    /**
     * Identificador único do review
     */
    private String id;

    /**
     * Título do filme
     */
    private String movieTitle;

    /**
     * Texto completo do review
     */
    private String reviewText;

    /**
     * Tipo de sentimento (POSITIVE, NEGATIVE, NEUTRAL)
     */
    private Sentiment sentiment;

    /**
     * Data de criação do review
     */
    private LocalDate createdDate;

    // ============= CONSTRUTOR =============

    /**
     * Construtor completo.
     *
     * EXPLICAÇÃO: O construtor é chamado quando fazemos "new Review(...)"
     * Ele inicializa os atributos do objeto.
     *
     * @param movieTitle Título do filme
     * @param reviewText Texto do review
     * @param sentiment Tipo de sentimento
     * @throws IllegalArgumentException se algum parâmetro for inválido
     */
    protected Review(String movieTitle, String reviewText, Sentiment sentiment) {
        // Validações (IMPORTANTE!)
        if (movieTitle == null || movieTitle.trim().isEmpty()) {
            throw new IllegalArgumentException("Título do filme não pode ser vazio");
        }
        if (reviewText == null || reviewText.trim().isEmpty()) {
            throw new IllegalArgumentException("Texto do review não pode ser vazio");
        }
        if (sentiment == null) {
            throw new IllegalArgumentException("Sentiment não pode ser null");
        }

        // Atribuir valores
        this.id = UUID.randomUUID().toString();  // Gera ID único automático
        this.movieTitle = movieTitle;
        this.reviewText = reviewText;
        this.sentiment = sentiment;
        this.createdDate = LocalDate.now();  // Data de hoje
    }

    // ============= MÉTODOS ABSTRATOS (POLIMORFISMO) =============

    /**
     * Calcula a pontuação do review.
     *
     * MÉTODO ABSTRATO - cada subclasse implementa de forma diferente:
     * - PositiveReview: retorna valor entre 8-10
     * - NegativeReview: retorna valor entre 1-4
     * - NeutralReview: retorna valor entre 5-7
     *
     * @return pontuação calculada
     */
    public abstract double calculateScore();

    /**
     * Gera uma recomendação baseada no review.
     *
     * MÉTODO ABSTRATO - cada subclasse tem mensagem diferente.
     *
     * @return texto da recomendação
     */
    public abstract String getRecommendation();

    // ============= MÉTODOS CONCRETOS =============

    /**
     * Calcula quantos dias passaram desde a criação.
     *
     * @return número de dias
     */
    public long getDaysOld() {
        return java.time.temporal.ChronoUnit.DAYS.between(createdDate, LocalDate.now());
    }

    /**
     * Verifica se o review é recente (menos de 30 dias).
     *
     * @return true se recente
     */
    public boolean isRecent() {
        return getDaysOld() <= 30;
    }

    /**
     * Conta número de palavras no texto.
     *
     * @return quantidade de palavras
     */
    public int getWordCount() {
        return reviewText.split("\\s+").length;
    }

    // ============= GETTERS E SETTERS (ENCAPSULAMENTO) =============

    public String getId() {
        return id;
    }

    public String getMovieTitle() {
        return movieTitle;
    }

    public void setMovieTitle(String movieTitle) {
        if (movieTitle == null || movieTitle.trim().isEmpty()) {
            throw new IllegalArgumentException("Título não pode ser vazio");
        }
        this.movieTitle = movieTitle;
    }

    public String getReviewText() {
        return reviewText;
    }

    public void setReviewText(String reviewText) {
        if (reviewText == null || reviewText.trim().isEmpty()) {
            throw new IllegalArgumentException("Texto não pode ser vazio");
        }
        this.reviewText = reviewText;
    }

    public Sentiment getSentiment() {
        return sentiment;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    // ============= MÉTODOS OBJECT (OVERRIDE) =============

    /**
     * OVERRIDE do método toString() da classe Object.
     *
     * EXPLICAÇÃO: Toda classe em Java herda de Object.
     * toString() define como o objeto é representado como String.
     *
     * @return representação em texto do review
     */
    @Override
    public String toString() {
        return String.format("[%s] %s - %s (Score: %.2f)",
                sentiment,
                movieTitle,
                reviewText.substring(0, Math.min(50, reviewText.length())) + "...",
                calculateScore()
        );
    }

    /**
     * OVERRIDE do equals() para comparar reviews pelo ID.
     *
     * @param obj objeto a comparar
     * @return true se tiverem o mesmo ID
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Review review = (Review) obj;
        return Objects.equals(id, review.id);
    }

    /**
     * OVERRIDE do hashCode() (necessário quando override equals).
     *
     * @return hash code baseado no ID
     */
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}