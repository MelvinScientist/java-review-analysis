package pt.ipluso.saed.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa um review NEGATIVO de filme.
 *
 * @author Melvin Pires
 */
public class NegativeReview extends Review {

    /**
     * Principais críticas mencionadas
     */
    private List<String> complaints;

    /**
     * Nível de severidade (1-5, sendo 5 o pior)
     */
    private int severityLevel;

    public NegativeReview(String movieTitle, String reviewText) {
        super(movieTitle, reviewText, Sentiment.NEGATIVE);
        this.complaints = new ArrayList<>();
        this.severityLevel = 4;  // Padrão: muito negativo
    }

    public NegativeReview(String movieTitle, String reviewText, int severityLevel) {
        super(movieTitle, reviewText, Sentiment.NEGATIVE);
        this.complaints = new ArrayList<>();
        if (severityLevel < 1 || severityLevel > 5) {
            throw new IllegalArgumentException("Severidade deve ser 1-5");
        }
        this.severityLevel = severityLevel;
    }

    @Override
    public double calculateScore() {
        // Score base: 4.0
        // Penalização por severidade: até -3.0
        double baseScore = 4.0;
        double penalty = (severityLevel / 5.0) * 3.0;
        return Math.max(1.0, baseScore - penalty);  // Mínimo 1.0
    }

    @Override
    public String getRecommendation() {
        return String.format("Não recomendado. Severidade: %d/5 ⚠️", severityLevel);
    }

    /**
     * Adiciona uma crítica/queixa.
     *
     * @param complaint texto da crítica
     */
    public void addComplaint(String complaint) {
        if (complaint != null && !complaint.trim().isEmpty()) {
            complaints.add(complaint);
        }
    }

    public List<String> getComplaints() {
        return new ArrayList<>(complaints);  // Retorna cópia (encapsulamento)
    }

    public int getSeverityLevel() {
        return severityLevel;
    }
}