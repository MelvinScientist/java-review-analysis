package pt.ipluso.saed.service;

import pt.ipluso.saed.model.Review;
import pt.ipluso.saed.model.Sentiment;
import pt.ipluso.saed.interfaces.StatisticalAnalysis;
import pt.ipluso.saed.exceptions.EmptyDatasetException;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Calculadora de estatísticas sobre reviews.
 *
 * CONCEITOS DEMONSTRADOS:
 * - IMPLEMENTS interface (StatisticalAnalysis)
 * - STREAMS API (Java 8+) para operações funcionais
 * - MÉTODOS PRIVADOS auxiliares
 * - VALIDAÇÃO de dados
 *
 * @author Melvin Pires
 */
public class StatisticsCalculator implements StatisticalAnalysis {

    // ============= ATRIBUTOS =============

    /**
     * Lista de reviews a analisar.
     */
    private final List<Review> reviews;

    // ============= CONSTRUTOR =============

    /**
     * Construtor.
     *
     * @param reviews lista de reviews
     * @throws IllegalArgumentException se lista for null
     */
    public StatisticsCalculator(List<Review> reviews) {
        if (reviews == null) {
            throw new IllegalArgumentException("Lista de reviews não pode ser null");
        }
        this.reviews = reviews;
    }

    // ============= IMPLEMENTAÇÃO DA INTERFACE =============

    /**
     * Calcula média dos scores.
     *
     * CONCEITO: STREAMS
     * reviews.stream() → transforma lista em "pipeline"
     * .mapToDouble() → extrai scores como números
     * .average() → calcula média
     * .orElse(0.0) → retorna 0 se lista vazia
     *
     * @return média aritmética
     */
    @Override
    public double calculateMean() {
        if (reviews.isEmpty()) {
            return 0.0;
        }

        return reviews.stream()
                .mapToDouble(Review::calculateScore)  // Method reference
                .average()
                .orElse(0.0);
    }

    /**
     * Encontra score máximo.
     *
     * @return valor máximo
     */
    @Override
    public double calculateMax() {
        if (reviews.isEmpty()) {
            return 0.0;
        }

        return reviews.stream()
                .mapToDouble(Review::calculateScore)
                .max()
                .orElse(0.0);
    }

    /**
     * Encontra score mínimo.
     *
     * @return valor mínimo
     */
    @Override
    public double calculateMin() {
        if (reviews.isEmpty()) {
            return 0.0;
        }

        return reviews.stream()
                .mapToDouble(Review::calculateScore)
                .min()
                .orElse(0.0);
    }

    /**
     * Calcula desvio padrão.
     *
     * FÓRMULA: √(Σ(x - média)² / n)
     *
     * EXPLICAÇÃO SIMPLES:
     * - Mede o "espalhamento" dos valores
     * - Quanto maior, mais dispersos os dados
     * - Quanto menor, mais concentrados à volta da média
     *
     * @return desvio padrão
     */
    @Override
    public double calculateStandardDeviation() {
        if (reviews.isEmpty()) {
            return 0.0;
        }

        double mean = calculateMean();

        // Soma dos quadrados das diferenças
        double sumSquaredDifferences = reviews.stream()
                .mapToDouble(Review::calculateScore)
                .map(score -> Math.pow(score - mean, 2))  // (x - média)²
                .sum();

        // Raiz quadrada da variância
        double variance = sumSquaredDifferences / reviews.size();
        return Math.sqrt(variance);
    }

    /**
     * Distribui reviews por sentimento.
     *
     * CONCEITO: GROUPING
     * Collectors.groupingBy() agrupa elementos
     * Collectors.counting() conta elementos em cada grupo
     *
     * @return mapa {POSITIVE: 150, NEGATIVE: 80, NEUTRAL: 70}
     */
    @Override
    public Map<Sentiment, Long> getSentimentDistribution() {
        return reviews.stream()
                .collect(Collectors.groupingBy(
                        Review::getSentiment,      // Agrupar por sentimento
                        Collectors.counting()      // Contar em cada grupo
                ));
    }

    /**
     * Retorna total de reviews.
     *
     * @return quantidade
     */
    @Override
    public int getTotalCount() {
        return reviews.size();
    }

    // ============= MÉTODOS ADICIONAIS (SOBRECARGA) =============

    /**
     * Calcula média de um sentimento específico.
     *
     * SOBRECARGA: mesmo conceito de calculateMean, mas com filtro
     *
     * @param sentiment tipo de sentimento
     * @return média desse sentimento
     * Em vez de colocar for e ifs, faço um stream, ele verifica se o sentimento do review é igual ao que pedí
     */
    public double calculateMean(Sentiment sentiment) {
        return reviews.stream()
                .filter(r -> r.getSentiment() == sentiment)
                .mapToDouble(Review::calculateScore)
                .average()
                .orElse(0.0);
    }

    /**
     * Calcula percentagem de cada sentimento.
     *
     * @return mapa {POSITIVE: 50.0, NEGATIVE: 30.0, NEUTRAL: 20.0}
     */
    public Map<Sentiment, Double> getSentimentPercentage() {
        int total = getTotalCount();
        if (total == 0) {
            return Map.of();
        }

        Map<Sentiment, Long> distribution = getSentimentDistribution();

        // Converter contagens em percentagens
        return distribution.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> (entry.getValue() * 100.0) / total
                ));
    }

    /**
     * Retorna top N reviews com maior score.
     *
     * CONCEITO: SORTING + LIMIT
     *
     * @param n quantidade de reviews
     * @return lista ordenada (maiores scores primeiro)
     */
    public List<Review> getTopReviews(int n) {
        return reviews.stream()
                .sorted((r1, r2) -> Double.compare(r2.calculateScore(), r1.calculateScore()))
                .limit(n)
                .collect(Collectors.toList());
    }

    /**
     * Retorna bottom N reviews com menor score.
     *
     * @param n quantidade de reviews
     * @return lista ordenada (menores scores primeiro)
     */
    public List<Review> getBottomReviews(int n) {
        return reviews.stream()
                .sorted((r1, r2) -> Double.compare(r1.calculateScore(), r2.calculateScore()))
                .limit(n)
                .collect(Collectors.toList());
    }

    /**
     * Gera resumo estatístico completo.
     *
     * @return texto formatado com todas as estatísticas
     */
    public String generateSummary() {
        StringBuilder summary = new StringBuilder();
        summary.append("===== RESUMO ESTATÍSTICO =====\n\n");
        summary.append(String.format("Total de Reviews: %d\n", getTotalCount()));
        summary.append(String.format("Média Geral: %.2f\n", calculateMean()));
        summary.append(String.format("Score Máximo: %.2f\n", calculateMax()));
        summary.append(String.format("Score Mínimo: %.2f\n", calculateMin()));
        summary.append(String.format("Desvio Padrão: %.2f\n\n", calculateStandardDeviation()));

        summary.append("--- Distribuição por Sentimento ---\n");
        Map<Sentiment, Long> dist = getSentimentDistribution();
        Map<Sentiment, Double> perc = getSentimentPercentage();

        for (Sentiment s : Sentiment.values()) {
            long count = dist.getOrDefault(s, 0L);
            double percentage = perc.getOrDefault(s, 0.0);
            summary.append(String.format("%s: %d reviews (%.1f%%)\n", s, count, percentage));
        }

        return summary.toString();
    }
}