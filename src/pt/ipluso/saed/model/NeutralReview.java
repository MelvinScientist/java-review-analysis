package pt.ipluso.saed.model;

/**
 * Representa um review NEUTRO de filme.
 *
 * @author Melvin Pires
 */
public class NeutralReview extends Review {

    /**
     * Aspetos positivos mencionados
     */
    private String positiveAspects;

    /**
     * Aspetos negativos mencionados
     */
    private String negativeAspects;

    public NeutralReview(String movieTitle, String reviewText) {
        super(movieTitle, reviewText, Sentiment.NEUTRAL);
        this.positiveAspects = "";
        this.negativeAspects = "";
    }

    public NeutralReview(String movieTitle, String reviewText,
                         String positiveAspects, String negativeAspects) {
        super(movieTitle, reviewText, Sentiment.NEUTRAL);
        this.positiveAspects = positiveAspects != null ? positiveAspects : "";
        this.negativeAspects = negativeAspects != null ? negativeAspects : "";
    }

    @Override
    public double calculateScore() {
        // Reviews neutros têm score fixo de 6.5 (meio termo)
        return 6.5;
    }

    @Override
    public String getRecommendation() {
        return "Recomendação moderada. Tem pontos positivos e negativos. 🤷";
    }

    public String getPositiveAspects() {
        return positiveAspects;
    }

    public void setPositiveAspects(String positiveAspects) {
        this.positiveAspects = positiveAspects;
    }

    public String getNegativeAspects() {
        return negativeAspects;
    }

    public void setNegativeAspects(String negativeAspects) {
        this.negativeAspects = negativeAspects;
    }
}