package pt.ipluso.saed.interfaces;

import pt.ipluso.saed.model.Sentiment;
import java.util.Map;

/**
 * Interface para análises estatísticas.
 *
 * Define operações matemáticas que podem ser aplicadas aos dados.
 *
 * @author Melvin Pires
 */
public interface StatisticalAnalysis {

    /**
     * Calcula média aritmética dos scores.
     *
     * Fórmula: soma / quantidade
     *
     * @return média (0.0 se não houver dados)
     */
    double calculateMean();

    /**
     * Encontra o score máximo.
     *
     * @return valor máximo (0.0 se não houver dados)
     */
    double calculateMax();

    /**
     * Encontra o score mínimo.
     *
     * @return valor mínimo (0.0 se não houver dados)
     */
    double calculateMin();

    /**
     * Calcula desvio padrão (dispersão dos valores).
     *
     * Mede o quanto os valores variam em relação à média.
     *
     * @return desvio padrão
     */
    double calculateStandardDeviation();

    /**
     * Distribui reviews por sentimento.
     *
     * @return mapa com contagem por sentimento
     *
     * Exemplo:
     * {
     *   POSITIVE: 150,
     *   NEGATIVE: 80,
     *   NEUTRAL: 70
     * }
     */
    Map<Sentiment, Long> getSentimentDistribution();

    /**
     * Retorna quantidade total de reviews analisados.
     *
     * @return total
     */
    int getTotalCount();
}