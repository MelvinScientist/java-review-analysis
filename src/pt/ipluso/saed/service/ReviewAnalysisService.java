package pt.ipluso.saed.service;

import pt.ipluso.saed.model.Review;
import pt.ipluso.saed.model.Sentiment;
import pt.ipluso.saed.repository.ReviewRepository;
import pt.ipluso.saed.exceptions.EmptyDatasetException;

import java.util.List;
import java.util.Map;

/**
 * Serviço principal de análise de reviews.
 *
 * CONCEITO: SERVICE LAYER
 * - Camada de lógica de negócio
 * - Coordena Repository + outras classes
 * - NÃO tem lógica de UI
 * - NÃO acede diretamente a ficheiros (usa Utils)
 *
 * ANALOGIA: Gerente de restaurante
 * - Coordena cozinheiros (Repository)
 * - Coordena empregados (Utils)
 * - Toma decisões de negócio
 * - Não serve diretamente clientes (UI)
 *
 * @author Melvin Pires
 */
public class ReviewAnalysisService {

    // ============= ATRIBUTOS =============

    /**
     * Repositório de dados.
     */
    private final ReviewRepository repository;

    /**
     * Calculadora de estatísticas (lazy initialization).
     *
     * EXPLICAÇÃO: Só cria quando precisar
     */
    private StatisticsCalculator statsCalculator;

    // ============= CONSTRUTOR =============

    /**
     * Construtor.
     *
     * @param repository repositório a usar
     */
    public ReviewAnalysisService(ReviewRepository repository) {
        if (repository == null) {
            throw new IllegalArgumentException("Repository não pode ser null");
        }
        this.repository = repository;
    }

    /**
     * Construtor padrão (cria repositório interno).
     *
     * SOBRECARGA: Mesmo nome, sem parâmetros
     */
    public ReviewAnalysisService() {
        this.repository = new ReviewRepository();
    }

    // ============= OPERAÇÕES DE DADOS =============

    /**
     * Adiciona review ao sistema.
     *
     * @param review review a adicionar
     */
    public void addReview(Review review) {
        repository.add(review);
        // Invalidar cache de estatísticas
        statsCalculator = null;
    }

    /**
     * Adiciona múltiplos reviews.
     *
     * @param reviews lista de reviews
     */
    public void addAllReviews(List<Review> reviews) {
        repository.addAll(reviews);
        statsCalculator = null;
    }

    /**
     * Retorna todos os reviews.
     *
     * @return lista completa
     */
    public List<Review> getAllReviews() {
        return repository.getAll();
    }

    /**
     * Limpa todos os dados.
     */
    public void clearAll() {
        repository.clear();
        statsCalculator = null;
    }

    // ============= ANÁLISES =============

    /**
     * Obtém calculadora de estatísticas.
     *
     * PADRÃO: LAZY INITIALIZATION
     * - Só cria quando precisar
     * - Reutiliza se já existir
     *
     * @return calculadora
     * @throws EmptyDatasetException se não houver dados
     */
    private StatisticsCalculator getStatsCalculator() throws EmptyDatasetException {
        if (repository.isEmpty()) {
            throw new EmptyDatasetException("Não há reviews para analisar");
        }

        // Criar novo se necessário
        if (statsCalculator == null) {
            statsCalculator = new StatisticsCalculator(repository.getAll());
        }

        return statsCalculator;
    }

    /**
     * Calcula estatísticas gerais.
     *
     * @return mapa com métricas
     * @throws EmptyDatasetException se vazio
     */
    public Map<String, Object> calculateStatistics() throws EmptyDatasetException {
        StatisticsCalculator calc = getStatsCalculator();

        return Map.of(
                "total", calc.getTotalCount(),
                "mean", calc.calculateMean(),
                "max", calc.calculateMax(),
                "min", calc.calculateMin(),
                "stdDev", calc.calculateStandardDeviation()
        );
    }

    /**
     * Obtém distribuição de sentimentos.
     *
     * @return mapa {POSITIVE: 150, ...}
     * @throws EmptyDatasetException se vazio
     */
    public Map<Sentiment, Long> getSentimentDistribution() throws EmptyDatasetException {
        return getStatsCalculator().getSentimentDistribution();
    }

    /**
     * Gera relatório textual completo.
     *
     * @return texto do relatório
     * @throws EmptyDatasetException se vazio
     */
    public String generateFullReport() throws EmptyDatasetException {
        StatisticsCalculator calc = getStatsCalculator();

        StringBuilder report = new StringBuilder();
        report.append("╔═══════════════════════════════════════╗\n");
        report.append("║   RELATÓRIO DE ANÁLISE DE REVIEWS    ║\n");
        report.append("╚═══════════════════════════════════════╝\n\n");

        // Estatísticas gerais
        report.append(calc.generateSummary());

        // Top 5 melhores
        report.append("\n--- TOP 5 MELHORES REVIEWS ---\n");
        List<Review> top5 = calc.getTopReviews(5);
        for (int i = 0; i < top5.size(); i++) {
            Review r = top5.get(i);
            report.append(String.format("%d. [%.2f] %s - %s\n",
                    i + 1,
                    r.calculateScore(),
                    r.getMovieTitle(),
                    r.getReviewText().substring(0, Math.min(50, r.getReviewText().length())) + "..."
            ));
        }

        // Bottom 5 piores
        report.append("\n--- BOTTOM 5 PIORES REVIEWS ---\n");
        List<Review> bottom5 = calc.getBottomReviews(5);
        for (int i = 0; i < bottom5.size(); i++) {
            Review r = bottom5.get(i);
            report.append(String.format("%d. [%.2f] %s - %s\n",
                    i + 1,
                    r.calculateScore(),
                    r.getMovieTitle(),
                    r.getReviewText().substring(0, Math.min(50, r.getReviewText().length())) + "..."
            ));
        }

        return report.toString();
    }

    // ============= FILTROS =============

    /**
     * Filtra reviews por sentimento.
     *
     * @param sentiment tipo
     * @return lista filtrada
     */
    public List<Review> filterBySentiment(Sentiment sentiment) {
        return repository.findBySentiment(sentiment);
    }

    /**
     * Filtra por filme.
     *
     * @param movieTitle título
     * @return lista filtrada
     */
    public List<Review> filterByMovie(String movieTitle) {
        return repository.findByMovie(movieTitle);
    }

    /**
     * Filtra por score mínimo.
     *
     * @param minScore score mínimo
     * @return lista filtrada
     */
    public List<Review> filterByMinScore(double minScore) {
        return repository.findByMinScore(minScore);
    }

    /**
     * Retorna reviews recentes.
     *
     * @return lista de reviews recentes
     */
    public List<Review> getRecentReviews() {
        return repository.findRecentReviews();
    }

    // ============= INFORMAÇÕES =============

    /**
     * Verifica se há dados carregados.
     *
     * @return true se vazio
     */
    public boolean isEmpty() {
        return repository.isEmpty();
    }

    /**
     * Retorna quantidade de reviews.
     *
     * @return total
     */
    public int getReviewCount() {
        return repository.size();
    }
}