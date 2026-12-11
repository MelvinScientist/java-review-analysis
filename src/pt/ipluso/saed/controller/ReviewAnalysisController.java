package pt.ipluso.saed.controller;

import pt.ipluso.saed.model.Review;
import pt.ipluso.saed.model.Sentiment;
import pt.ipluso.saed.service.ReviewAnalysisService;
import pt.ipluso.saed.utils.CSVReader;
import pt.ipluso.saed.exceptions.*;

import javax.swing.JOptionPane;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * Controller principal - coordena View e Service.
 *
 * CONCEITO: MVC - CONTROLLER
 * - Recebe eventos da View (botões clicados, etc)
 * - Chama métodos do Service
 * - Atualiza a View com resultados
 * - NÃO tem lógica de negócio (delega ao Service)
 * - NÃO tem componentes gráficos (delega à View)
 *
 * ANALOGIA: Recepcionista
 * - Cliente pede algo (View)
 * - Recepcionista comunica com o departamento certo (Service)
 * - Devolve resposta ao cliente (View)
 *
 * @author Melvin Pires
 */
public class ReviewAnalysisController {

    // ============= ATRIBUTOS =============

    /**
     * Serviço de análise (lógica de negócio).
     */
    private final ReviewAnalysisService service;

    // ============= CONSTRUTOR =============

    /**
     * Construtor.
     */
    public ReviewAnalysisController() {
        this.service = new ReviewAnalysisService();
    }

    // ============= OPERAÇÕES DE IMPORTAÇÃO =============

    /**
     * Importa dataset CSV.
     *
     * FLUXO:
     * 1. View chama este método com caminho do ficheiro
     * 2. Controller valida e lê CSV (usando Utils)
     * 3. Controller adiciona ao Service
     * 4. Retorna mensagem de sucesso/erro
     *
     * @param filePath caminho do ficheiro CSV
     * @return mensagem de resultado
     */
    public String importCSV(String filePath) {
        // VALIDAÇÃO DE INPUT
        if (filePath == null || filePath.trim().isEmpty()) {
            return "❌ Erro: Caminho do ficheiro inválido.";
        }

        if (!filePath.toLowerCase().endsWith(".csv")) {
            return "❌ Erro: Ficheiro deve ser .csv";
        }

        try {
            // USAR UTILS para ler CSV
            List<Review> reviews = CSVReader.readCSV(filePath);

            // VALIDAR resultado
            if (reviews.isEmpty()) {
                throw new EmptyDatasetException("importação");
            }

            // ADICIONAR AO SERVICE
            service.addAllReviews(reviews);

            // RETORNAR SUCESSO
            return String.format("✅ Sucesso! %d reviews importados.", reviews.size());

        } catch (InvalidDatasetFormatException e) {
            return "❌ Formato inválido: " + e.getMessage();

        } catch (EmptyDatasetException e) {
            return "❌ Dataset vazio: " + e.getMessage();

        } catch (IOException e) {
            return "❌ Erro ao ler ficheiro: " + e.getMessage();

        } catch (Exception e) {
            return "❌ Erro inesperado: " + e.getMessage();
        }
    }

    /**
     * Adiciona review individual manualmente.
     *
     * @param movieTitle título do filme
     * @param reviewText texto do review
     * @param sentiment sentimento (POSITIVE/NEGATIVE/NEUTRAL)
     * @return mensagem de resultado
     */
    public String addReviewManually(String movieTitle, String reviewText, Sentiment sentiment) {
        try {
            // VALIDAÇÕES
            if (movieTitle == null || movieTitle.trim().isEmpty()) {
                return "❌ Título do filme não pode estar vazio.";
            }

            if (reviewText == null || reviewText.trim().isEmpty()) {
                return "❌ Texto do review não pode estar vazio.";
            }

            if (sentiment == null) {
                return "❌ Sentimento deve ser selecionado.";
            }

            // CRIAR REVIEW do tipo correto (POLIMORFISMO)
            Review review = createReviewBySentiment(movieTitle, reviewText, sentiment);

            // ADICIONAR
            service.addReview(review);

            return "✅ Review adicionado com sucesso!";

        } catch (Exception e) {
            return "❌ Erro ao adicionar: " + e.getMessage();
        }
    }

    /**
     * Cria review do tipo correto baseado no sentiment.
     *
     * MÉTODO PRIVADO auxiliar.
     * POLIMORFISMO: Retorna tipo genérico Review.
     *
     * @param movieTitle título
     * @param reviewText texto
     * @param sentiment sentimento
     * @return review criado
     */
    private Review createReviewBySentiment(String movieTitle, String reviewText, Sentiment sentiment) {
        switch (sentiment) {
            case POSITIVE:
                return new pt.ipluso.saed.model.PositiveReview(movieTitle, reviewText);
            case NEGATIVE:
                return new pt.ipluso.saed.model.NegativeReview(movieTitle, reviewText);
            case NEUTRAL:
                return new pt.ipluso.saed.model.NeutralReview(movieTitle, reviewText);
            default:
                throw new IllegalArgumentException("Sentiment desconhecido");
        }
    }

    // ============= OPERAÇÕES DE ANÁLISE =============

    /**
     * Obtém estatísticas gerais.
     *
     * @return mapa com métricas (ou null se erro)
     */
    public Map<String, Object> getStatistics() {
        try {
            return service.calculateStatistics();
        } catch (EmptyDatasetException e) {
            showError("Não há dados para analisar.");
            return null;
        }
    }

    /**
     * Obtém distribuição de sentimentos.
     *
     * @return mapa {POSITIVE: 100, ...} (ou null se erro)
     */
    public Map<Sentiment, Long> getSentimentDistribution() {
        try {
            return service.getSentimentDistribution();
        } catch (EmptyDatasetException e) {
            showError("Não há dados para analisar.");
            return null;
        }
    }

    /**
     * Gera relatório completo.
     *
     * @return texto do relatório (ou mensagem de erro)
     */
    public String generateReport() {
        try {
            return service.generateFullReport();
        } catch (EmptyDatasetException e) {
            return "❌ Não há dados para gerar relatório.";
        }
    }

    // ============= OPERAÇÕES DE FILTRO =============

    /**
     * Filtra reviews por sentimento.
     *
     * @param sentiment tipo
     * @return lista filtrada
     */
    public List<Review> filterBySentiment(Sentiment sentiment) {
        return service.filterBySentiment(sentiment);
    }

    /**
     * Filtra por filme.
     *
     * @param movieTitle título
     * @return lista filtrada
     */
    public List<Review> filterByMovie(String movieTitle) {
        return service.filterByMovie(movieTitle);
    }

    /**
     * Filtra por score mínimo.
     *
     * @param minScore score mínimo
     * @return lista filtrada
     */
    public List<Review> filterByMinScore(double minScore) {
        return service.filterByMinScore(minScore);
    }

    /**
     * Obtém todos os reviews.
     *
     * @return lista completa
     */
    public List<Review> getAllReviews() {
        return service.getAllReviews();
    }

    // ============= OPERAÇÕES DE EXPORTAÇÃO =============

    /**
     * Exporta relatório para ficheiro de texto.
     *
     * @param filePath caminho de destino
     * @return mensagem de resultado
     */
    public String exportReport(String filePath) {
        try {
            // GERAR CONTEÚDO
            String content = service.generateFullReport();

            // ESCREVER FICHEIRO (TRY-WITH-RESOURCES)
            try (FileWriter writer = new FileWriter(filePath)) {
                writer.write(content);
            }

            return "✅ Relatório exportado com sucesso!";

        } catch (EmptyDatasetException e) {
            return "❌ Não há dados para exportar.";

        } catch (IOException e) {
            return "❌ Erro ao escrever ficheiro: " + e.getMessage();
        }
    }

    /**
     * Exporta reviews para CSV.
     *
     * @param filePath caminho de destino
     * @return mensagem de resultado
     */
    public String exportToCSV(String filePath) {
        try {
            List<Review> reviews = service.getAllReviews();

            if (reviews.isEmpty()) {
                return "❌ Não há dados para exportar.";
            }

            // ESCREVER CSV
            try (FileWriter writer = new FileWriter(filePath)) {
                // Cabeçalhos
                writer.write("Movie,Review,Sentiment,Score\n");

                // Dados
                for (Review r : reviews) {
                    writer.write(String.format("\"%s\",\"%s\",%s,%.2f\n",
                            r.getMovieTitle(),
                            r.getReviewText().replace("\"", "\"\""),  // Escapar aspas
                            r.getSentiment(),
                            r.calculateScore()
                    ));
                }
            }

            return "✅ CSV exportado com sucesso!";

        } catch (IOException e) {
            return "❌ Erro ao escrever CSV: " + e.getMessage();
        }
    }

    // ============= OPERAÇÕES DE GESTÃO =============

    /**
     * Limpa todos os dados.
     */
    public void clearAllData() {
        service.clearAll();
    }

    /**
     * Verifica se há dados carregados.
     *
     * @return true se vazio
     */
    public boolean hasData() {
        return !service.isEmpty();
    }

    /**
     * Obtém quantidade de reviews.
     *
     * @return total
     */
    public int getReviewCount() {
        return service.getReviewCount();
    }

    // ============= UTILITÁRIOS =============

    /**
     * Mostra mensagem de erro em popup.
     *
     * INTERAÇÃO COM VIEW (via JOptionPane)
     *
     * @param message mensagem
     */
    private void showError(String message) {
        JOptionPane.showMessageDialog(
                null,
                message,
                "Erro",
                JOptionPane.ERROR_MESSAGE
        );
    }

    /**
     * Mostra mensagem de sucesso.
     *
     * @param message mensagem
     */
    public void showSuccess(String message) {
        JOptionPane.showMessageDialog(
                null,
                message,
                "Sucesso",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    /**
     * Valida caminho de ficheiro.
     *
     * @param filePath caminho
     * @return true se válido
     */
    public boolean isValidFilePath(String filePath) {
        return filePath != null && !filePath.trim().isEmpty();
    }
}