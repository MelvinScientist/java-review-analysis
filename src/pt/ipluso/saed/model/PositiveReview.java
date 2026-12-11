package pt.ipluso.saed.model;

/**
 * Representa um review POSITIVO de filme.
 *
 * CONCEITOS DEMONSTRADOS:
 * - HERANÇA: extends Review (herda atributos e métodos)
 * - POLIMORFISMO: implementa métodos abstratos de forma específica
 * - OVERRIDE: redefine comportamento do pai
 *
 * @author Melvin Pires
 */
public class PositiveReview extends Review {

    // ============= ATRIBUTOS ESPECÍFICOS =============

    /**
     * Nível de entusiasmo (1-5 estrelas)
     */
    private int enthusiasmLevel;

    // ============= CONSTRUTOR =============

    /**
     * Construtor.
     *
     * EXPLICAÇÃO: Chama o construtor do PAI (super) primeiro,
     * depois inicializa atributos próprios.
     *
     * @param movieTitle título do filme
     * @param reviewText texto do review
     */
    public PositiveReview(String movieTitle, String reviewText) {
        super(movieTitle, reviewText, Sentiment.POSITIVE);  // Chama construtor do pai
        this.enthusiasmLevel = 5;  // Máximo entusiasmo
    }

    /**
     * Construtor com entusiasmo customizado.
     *
     * DEMONSTRA: SOBRECARGA (overload) - mesmo nome, parâmetros diferentes
     */
    public PositiveReview(String movieTitle, String reviewText, int enthusiasmLevel) {
        super(movieTitle, reviewText, Sentiment.POSITIVE);
        if (enthusiasmLevel < 1 || enthusiasmLevel > 5) {
            throw new IllegalArgumentException("Entusiasmo deve ser 1-5");
        }
        this.enthusiasmLevel = enthusiasmLevel;
    }

    // ============= IMPLEMENTAÇÃO DOS MÉTODOS ABSTRATOS =============

    /**
     * OVERRIDE: Implementa cálculo de score para reviews positivos.
     *
     * Reviews positivos têm score entre 8.0 e 10.0.
     *
     * @return score calculado (8.0 - 10.0)
     */
    @Override
    public double calculateScore() {
        // Score base: 8.0
        // Bônus por entusiasmo: até +2.0
        double baseScore = 8.0;
        double bonus = (enthusiasmLevel / 5.0) * 2.0;
        return baseScore + bonus;
    }

    /**
     * OVERRIDE: Gera recomendação positiva.
     *
     * @return mensagem de recomendação
     */
    @Override
    public String getRecommendation() {
        String stars = "⭐".repeat(enthusiasmLevel);
        return String.format("Altamente recomendado! %s (%d/5 estrelas)",
                stars, enthusiasmLevel);
    }

    // ============= MÉTODOS ESPECÍFICOS =============

    /**
     * Aumenta o nível de entusiasmo.
     */
    public void boostEnthusiasm() {
        if (enthusiasmLevel < 5) {
            enthusiasmLevel++;
        }
    }

    public int getEnthusiasmLevel() {
        return enthusiasmLevel;
    }
}