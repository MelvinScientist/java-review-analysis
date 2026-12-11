package pt.ipluso.saed.view;

import pt.ipluso.saed.controller.ReviewAnalysisController;
import pt.ipluso.saed.model.Review;
import pt.ipluso.saed.model.Sentiment;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.List;
import java.util.Map;

/**
 * Janela principal da aplicação.
 *
 * CONCEITO: SWING - Framework de GUI do Java
 * - JFrame = janela
 * - JPanel = painéis/containers
 * - JButton = botões
 * - JTable = tabelas
 * - Layout Managers = organizam componentes
 *
 * PADRÃO: SEPARAÇÃO View ↔ Controller
 * - View NÃO tem lógica de negócio
 * - View SÓ chama métodos do Controller
 * - Controller retorna dados prontos
 *
 * @author Melvin Pires
 */
public class MainWindow extends JFrame {

    // ============= ATRIBUTOS (COMPONENTES) =============

    /**
     * Controller (lógica).
     */
    private final ReviewAnalysisController controller;

    /**
     * Tabela para mostrar reviews.
     */
    private JTable reviewsTable;

    /**
     * Modelo da tabela (dados).
     */
    private DefaultTableModel tableModel;

    /**
     * Área de texto para relatórios.
     */
    private JTextArea reportArea;

    /**
     * Label que mostra total de reviews.
     */
    private JLabel statusLabel;

    // ============= CONSTRUTOR =============

    /**
     * Construtor - inicializa a interface.
     */
    public MainWindow() {
        // Criar controller
        this.controller = new ReviewAnalysisController();

        // Configurar janela
        setupFrame();

        // Criar componentes
        initializeComponents();

        // Atualizar status inicial
        updateStatus();
    }

    /**
     * Configuração básica da janela.
     */
    private void setupFrame() {
        setTitle("Sistema de Análise de Reviews de Filmes - POO");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);  // Centrar na tela
        setLayout(new BorderLayout(10, 10));
    }

    /**
     * Inicializa todos os componentes.
     *
     * ORGANIZAÇÃO:
     * - Top: Barra de ferramentas (botões)
     * - Center: Tabela de reviews
     * - Right: Painel de análise
     * - Bottom: Status bar
     */
    private void initializeComponents() {
        // TOP: Barra de ferramentas
        add(createToolbar(), BorderLayout.NORTH);

        // CENTER: Tabela
        add(createTablePanel(), BorderLayout.CENTER);

        // RIGHT: Painel de análise
        add(createAnalysisPanel(), BorderLayout.EAST);

        // BOTTOM: Status
        add(createStatusBar(), BorderLayout.SOUTH);
    }

    // ============= CRIAÇÃO DE COMPONENTES =============

    /**
     * Cria barra de ferramentas com botões principais.
     *
     * CONCEITO: EVENT LISTENERS
     * - ActionListener = responde a cliques
     * - Lambda expression = função anónima
     *
     * @return painel com botões
     */
    private JPanel createToolbar() {
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        toolbar.setBorder(new EmptyBorder(5, 5, 5, 5));
        toolbar.setBackground(new Color(240, 240, 240));

        // BOTÃO: Importar CSV
        JButton btnImport = new JButton("📁 Importar CSV");
        btnImport.setToolTipText("Importar dataset de reviews");
        btnImport.addActionListener(e -> handleImport());

        // BOTÃO: Adicionar review
        JButton btnAdd = new JButton("➕ Adicionar Review");
        btnAdd.setToolTipText("Adicionar review manualmente");
        btnAdd.addActionListener(e -> handleAddReview());

        // BOTÃO: Gerar relatório
        JButton btnReport = new JButton("📊 Gerar Relatório");
        btnReport.setToolTipText("Gerar relatório estatístico");
        btnReport.addActionListener(e -> handleGenerateReport());

        // BOTÃO: Exportar
        JButton btnExport = new JButton("💾 Exportar");
        btnExport.setToolTipText("Exportar relatório para ficheiro");
        btnExport.addActionListener(e -> handleExport());

        // BOTÃO: Limpar dados
        JButton btnClear = new JButton("🗑️ Limpar");
        btnClear.setToolTipText("Limpar todos os dados");
        btnClear.addActionListener(e -> handleClear());

        // Adicionar botões
        toolbar.add(btnImport);
        toolbar.add(btnAdd);
        toolbar.add(new JSeparator(SwingConstants.VERTICAL));
        toolbar.add(btnReport);
        toolbar.add(btnExport);
        toolbar.add(new JSeparator(SwingConstants.VERTICAL));
        toolbar.add(btnClear);

        return toolbar;
    }

    /**
     * Cria painel com tabela de reviews.
     *
     * @return painel com scroll
     */
    private JScrollPane createTablePanel() {
        // Modelo da tabela (colunas)
        String[] columns = {"Filme", "Sentimento", "Score", "Preview"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;  // Não editável
            }
        };

        // Criar tabela
        reviewsTable = new JTable(tableModel);
        reviewsTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        reviewsTable.setRowHeight(25);

        // Larguras das colunas
        reviewsTable.getColumnModel().getColumn(0).setPreferredWidth(150);
        reviewsTable.getColumnModel().getColumn(1).setPreferredWidth(100);
        reviewsTable.getColumnModel().getColumn(2).setPreferredWidth(80);
        reviewsTable.getColumnModel().getColumn(3).setPreferredWidth(300);

        // Scroll pane
        JScrollPane scrollPane = new JScrollPane(reviewsTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Reviews Carregados"));

        return scrollPane;
    }

    /**
     * Cria painel de análise (direita).
     *
     * @return painel com filtros e estatísticas
     */
    private JPanel createAnalysisPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setPreferredSize(new Dimension(300, 0));
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));

        // SECÇÃO: Filtros
        panel.add(createFilterSection());
        panel.add(Box.createVerticalStrut(20));

        // SECÇÃO: Estatísticas
        panel.add(createStatsSection());

        return panel;
    }

    /**
     * Cria secção de filtros.
     *
     * @return painel
     */
    private JPanel createFilterSection() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createTitledBorder("Filtros"));

        // ComboBox de sentimentos
        JComboBox<String> sentimentCombo = new JComboBox<>(
                new String[]{"Todos", "Positivos", "Negativos", "Neutros"}
        );

        JButton btnFilter = new JButton("Aplicar Filtro");
        btnFilter.addActionListener(e -> {
            String selected = (String) sentimentCombo.getSelectedItem();
            handleFilter(selected);
        });

        panel.add(new JLabel("Filtrar por sentimento:"));
        panel.add(Box.createVerticalStrut(5));
        panel.add(sentimentCombo);
        panel.add(Box.createVerticalStrut(10));
        panel.add(btnFilter);

        return panel;
    }

    /**
     * Cria secção de estatísticas.
     *
     * @return painel
     */
    private JPanel createStatsSection() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createTitledBorder("Relatório"));

        // Área de texto para relatório
        reportArea = new JTextArea(20, 25);
        reportArea.setEditable(false);
        reportArea.setFont(new Font("Monospaced", Font.PLAIN, 11));

        JScrollPane scrollPane = new JScrollPane(reportArea);

        panel.add(scrollPane);

        return panel;
    }

    /**
     * Cria barra de status (rodapé).
     *
     * @return painel
     */
    private JPanel createStatusBar() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panel.setBackground(new Color(230, 230, 230));

        statusLabel = new JLabel("Pronto | 0 reviews carregados");
        panel.add(statusLabel);

        return panel;
    }

    // ============= EVENT HANDLERS =============

    /**
     * Handler: Importar CSV.
     */
    private void handleImport() {
        // File chooser
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter(
                "CSV Files", "csv"
        ));

        int result = fileChooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();

            // CHAMAR CONTROLLER
            String message = controller.importCSV(selectedFile.getAbsolutePath());

            // Mostrar resultado
            JOptionPane.showMessageDialog(this, message);

            // Atualizar view se sucesso
            if (message.startsWith("✅")) {
                refreshTable();
                updateStatus();
            }
        }
    }

    /**
     * Handler: Adicionar review manual.
     */
    private void handleAddReview() {
        // Diálogo com campos
        JTextField movieField = new JTextField(20);
        JTextArea reviewArea = new JTextArea(5, 20);
        JComboBox<Sentiment> sentimentCombo = new JComboBox<>(Sentiment.values());

        JPanel panel = new JPanel(new GridLayout(3, 2, 5, 5));
        panel.add(new JLabel("Filme:"));
        panel.add(movieField);
        panel.add(new JLabel("Review:"));
        panel.add(new JScrollPane(reviewArea));
        panel.add(new JLabel("Sentimento:"));
        panel.add(sentimentCombo);

        int result = JOptionPane.showConfirmDialog(
                this, panel, "Adicionar Review", JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {
            String movie = movieField.getText();
            String review = reviewArea.getText();
            Sentiment sentiment = (Sentiment) sentimentCombo.getSelectedItem();

            // CHAMAR CONTROLLER
            String message = controller.addReviewManually(movie, review, sentiment);

            JOptionPane.showMessageDialog(this, message);

            if (message.startsWith("✅")) {
                refreshTable();
                updateStatus();
            }
        }
    }

    /**
     * Handler: Gerar relatório.
     */
    private void handleGenerateReport() {
        if (!controller.hasData()) {
            JOptionPane.showMessageDialog(this, "Não há dados para analisar.");
            return;
        }

        // CHAMAR CONTROLLER
        String report = controller.generateReport();

        // Mostrar na área de texto
        reportArea.setText(report);
    }

    /**
     * Handler: Exportar relatório.
     */
    private void handleExport() {
        if (!controller.hasData()) {
            JOptionPane.showMessageDialog(this, "Não há dados para exportar.");
            return;
        }

        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Exportar Relatório");

        int result = fileChooser.showSaveDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            String path = file.getAbsolutePath();

            // Garantir extensão .txt
            if (!path.endsWith(".txt")) {
                path += ".txt";
            }

            // CHAMAR CONTROLLER
            String message = controller.exportReport(path);
            JOptionPane.showMessageDialog(this, message);
        }
    }

    /**
     * Handler: Limpar dados.
     */
    private void handleClear() {
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Tem certeza? Todos os dados serão perdidos.",
                "Confirmar",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            controller.clearAllData();
            refreshTable();
            reportArea.setText("");
            updateStatus();
            JOptionPane.showMessageDialog(this, "Dados limpos!");
        }
    }

    /**
     * Handler: Aplicar filtro.
     */
    private void handleFilter(String filterType) {
        List<Review> filtered;

        switch (filterType) {
            case "Positivos":
                filtered = controller.filterBySentiment(Sentiment.POSITIVE);
                break;
            case "Negativos":
                filtered = controller.filterBySentiment(Sentiment.NEGATIVE);
                break;
            case "Neutros":
                filtered = controller.filterBySentiment(Sentiment.NEUTRAL);
                break;
            default:
                filtered = controller.getAllReviews();
        }

        updateTable(filtered);
    }

    // ============= ATUALIZAÇÃO DA VIEW =============

    /**
     * Atualiza tabela com todos os reviews.
     */
    private void refreshTable() {
        List<Review> reviews = controller.getAllReviews();
        updateTable(reviews);
    }

    /**
     * Atualiza tabela com lista específica.
     *
     * @param reviews lista a mostrar
     */
    private void updateTable(List<Review> reviews) {
        // Limpar tabela
        tableModel.setRowCount(0);

        // Adicionar linhas
        for (Review r : reviews) {
            String preview = r.getReviewText();
            if (preview.length() > 50) {
                preview = preview.substring(0, 50) + "...";
            }

            tableModel.addRow(new Object[]{
                    r.getMovieTitle(),
                    r.getSentiment(),
                    String.format("%.2f", r.calculateScore()),
                    preview
            });
        }
    }

    /**
     * Atualiza barra de status.
     */
    private void updateStatus() {
        int count = controller.getReviewCount();
        statusLabel.setText(String.format("Pronto | %d reviews carregados", count));
    }
}