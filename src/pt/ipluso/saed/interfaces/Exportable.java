package pt.ipluso.saed.interfaces;

import pt.ipluso.saed.exceptions.ReportGenerationException;

/**
 * Interface para objetos que podem ser exportados.
 *
 * CONCEITO: Separação de responsabilidades
 * - Qualquer classe que implemente isto pode gerar relatórios
 * - Não importa se é Review, Dataset ou Estatística
 *
 * @author Melvin Pires
 */
public interface Exportable {

    /**
     * Exporta o objeto para um ficheiro.
     *
     * @param filePath caminho completo do ficheiro (ex: "C:/relatorios/output.txt")
     * @throws ReportGenerationException se houver erro na exportação
     */
    void exportToFile(String filePath) throws ReportGenerationException;

    /**
     * Gera conteúdo em formato de texto.
     *
     * @return representação textual pronta para exportar
     */
    String generateTextContent();

    /**
     * Gera conteúdo em formato CSV.
     *
     * @return linhas CSV separadas por vírgula
     */
    String generateCSVContent();
}