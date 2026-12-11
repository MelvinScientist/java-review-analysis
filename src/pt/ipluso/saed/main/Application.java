
package pt.ipluso.saed.main;

import pt.ipluso.saed.view.MainWindow;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Classe principal - Entry Point da aplicação.
 *
 * CONCEITO: MAIN METHOD
 * - Ponto de entrada do programa
 * - Primeira coisa que Java executa
 * - Inicializa a aplicação
 *
 * @author Melvin Pires
 */
public class Application {

    /**
     * Método main - ponto de entrada.
     *
     * ASSINATURA OBRIGATÓRIA:
     * - public: acessível de fora
     * - static: pode ser chamado sem criar objeto
     * - void: não retorna nada
     * - main: nome fixo que Java procura
     * - String[] args: argumentos da linha de comando
     *
     * @param args argumentos (não usados)
     */
    public static void main(String[] args) {
        // THREAD-SAFETY para Swing
        // SwingUtilities.invokeLater garante que a UI é criada na thread correta
        SwingUtilities.invokeLater(() -> {
            try {
                // Usar look and feel do sistema operativo
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());

            } catch (Exception e) {
                // Se falhar, usa look and feel padrão (Metal)
                System.err.println("Não foi possível definir look and feel: " + e.getMessage());
            }

            // CRIAR E MOSTRAR JANELA PRINCIPAL
            MainWindow window = new MainWindow();
            window.setVisible(true);

            // Mensagem de log
            System.out.println("=== APLICAÇÃO INICIADA ===");
            System.out.println("Sistema de Análise de Reviews");
            System.out.println("==========================");
        });
    }
}

