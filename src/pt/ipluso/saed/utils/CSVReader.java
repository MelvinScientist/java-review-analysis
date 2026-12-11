package pt.ipluso.saed.utils;

import pt.ipluso.saed.model.*;
import pt.ipluso.saed.exceptions.InvalidDatasetFormatException;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Utilitário para ler ficheiros CSV e converter em Reviews.
 *
 * CONCEITO: UTILITY CLASS
 * - Métodos estáticos (static)
 * - Não precisa criar objeto
 * - Funções auxiliares reutilizáveis
 *
 * FORMATO ESPERADO DO CSV:
 * review,sentiment
 * "Great movie!",positive
 * "Terrible film",negative
 *
 * @author Melvin Pires
 */
public class CSVReader {

    /**
     * Construtor privado - classe utilitária não deve ser instanciada.
     *
     * CONCEITO: UTILITY PATTERN
     */
    private CSVReader() {
        throw new UnsupportedOperationException("Classe utilitária não pode ser instanciada");
    }

    /**
     * Lê ficheiro CSV e converte em lista de Reviews.
     *
     * CONCEITO: TRY-WITH-RESOURCES
     * - Fecha automaticamente recursos (ficheiros)
     * - Mesmo se houver exceção
     *
     * @param filePath caminho do ficheiro
     * @return lista de reviews
     * @throws InvalidDatasetFormatException se formato inválido
     * @throws IOException se erro ao ler ficheiro
     */
    public static List<Review> readCSV(String filePath)
            throws InvalidDatasetFormatException, IOException {

        List<Review> reviews = new ArrayList<>();
        int lineNumber = 0;

        // TRY-WITH-RESOURCES: fecha automaticamente
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {

            String line = reader.readLine();  // Primeira linha (cabeçalhos)
            lineNumber++;

            // Validar cabeçalhos
            if (line == null || !line.toLowerCase().contains("review")) {
                throw new InvalidDatasetFormatException(
                        "Ficheiro inválido: falta cabeçalho 'review'",
                        lineNumber
                );
            }

            // Ler linhas de dados
            while ((line = reader.readLine()) != null) {
                lineNumber++;

                // Ignorar linhas vazias
                if (line.trim().isEmpty()) {
                    continue;
                }

                try {
                    Review review = parseCSVLine(line, lineNumber);
                    reviews.add(review);

                } catch (Exception e) {
                    // Log do erro, mas continua a ler
                    System.err.println("Erro na linha " + lineNumber + ": " + e.getMessage());
                }
            }
        }

        return reviews;
    }

    /**
     * Converte uma linha CSV num objeto Review.
     *
     * MÉTODO PRIVADO auxiliar
     *
     * @param line linha CSV
     * @param lineNumber número da linha (para erro)
     * @return review criado
     * @throws InvalidDatasetFormatException se formato inválido
     */
    private static Review parseCSVLine(String line, int lineNumber)
            throws InvalidDatasetFormatException {

        // Dividir por vírgula (fora de aspas)
        String[] parts = splitCSV(line);

        if (parts.length < 2) {
            throw new InvalidDatasetFormatException(
                    "Linha deve ter pelo menos 2 colunas (review, sentiment)",
                    lineNumber
            );
        }

        String reviewText = parts[0].trim();
        String sentimentText = parts[1].trim().toLowerCase();

        // Validar review text
        if (reviewText.isEmpty()) {
            throw new InvalidDatasetFormatException(
                    "Texto do review não pode estar vazio",
                    lineNumber
            );
        }

        // Determinar sentiment
        Sentiment sentiment = parseSentiment(sentimentText);

        // Criar review apropriado
        String movieTitle = "Unknown Movie";  // Padrão se não especificado
        if (parts.length >= 3) {
            movieTitle = parts[2].trim();
        }

        return createReview(movieTitle, reviewText, sentiment);
    }

    /**
     * Converte texto em Sentiment.
     *
     * @param sentimentText texto (positive/negative/neutral)
     * @return enum Sentiment
     */
    private static Sentiment parseSentiment(String sentimentText) {
        if (sentimentText.contains("pos")) {
            return Sentiment.POSITIVE;
        } else if (sentimentText.contains("neg")) {
            return Sentiment.NEGATIVE;
        } else {
            return Sentiment.NEUTRAL;
        }
    }

    /**
     * Cria review do tipo correto baseado no sentiment.
     *
     * POLIMORFISMO: Retorna tipo Review, mas cria subclasses
     *
     * @param movieTitle título
     * @param reviewText texto
     * @param sentiment sentimento
     * @return review (PositiveReview, NegativeReview ou NeutralReview)
     */
    private static Review createReview(String movieTitle, String reviewText, Sentiment sentiment) {
        switch (sentiment) {
            case POSITIVE:
                return new PositiveReview(movieTitle, reviewText);
            case NEGATIVE:
                return new NegativeReview(movieTitle, reviewText);
            case NEUTRAL:
                return new NeutralReview(movieTitle, reviewText);
            default:
                throw new IllegalStateException("Sentimento desconhecido: " + sentiment);
        }
    }

    /**
     * Divide linha CSV respeitando aspas.
     *
     * EXPLICAÇÃO SIMPLIFICADA:
     * "texto com, vírgula",valor → 2 partes, não 3
     *
     * @param line linha
     * @return partes divididas
     */
    private static String[] splitCSV(String line) {
        List<String> result = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean inQuotes = false;

        for (char c : line.toCharArray()) {
            if (c == '"') {
                inQuotes = !inQuotes;
            } else if (c == ',' && !inQuotes) {
                result.add(current.toString());
                current = new StringBuilder();
            } else {
                current.append(c);
            }
        }

        result.add(current.toString());
        return result.toArray(new String[0]);
    }
}