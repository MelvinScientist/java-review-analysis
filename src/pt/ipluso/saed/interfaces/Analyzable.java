package pt.ipluso.saed.interfaces;

import java.util.Map;

/**
 * Interface que define o contrato para objetos analisáveis.
 *
 * CONCEITO: INTERFACE
 * - Define métodos que as classes DEVEM implementar
 * - Não tem implementação (só assinaturas)
 * - Usado para garantir que diferentes classes têm comportamentos comuns
 *
 * EXEMPLO DE USO:
 * - Review implements Analyzable
 * - Dataset implements Analyzable
 * - Ambos garantem ter analyze() e getMetrics()
 *  @author Melvin Pires
 */
public interface Analyzable {

    /**
     * Realiza análise sobre o objeto.
     *
     * Este método é ABSTRATO (sem corpo).
     * Quem implementar a interface DEVE fornecer a implementação.
     */
    void analyze();

    /**
     * Retorna métricas calculadas da análise.
     *
     * @return mapa com nome da métrica → valor
     *
     * Exemplo de retorno:
     * {
     *   "score": 8.5,
     *   "wordCount": 150,
     *   "sentiment": "POSITIVE"
     * }
     */
    Map<String, Object> getMetrics();

    /**
     * Verifica se a análise já foi executada.
     *
     * @return true se analyze() já foi chamado
     */
    boolean isAnalyzed();
}