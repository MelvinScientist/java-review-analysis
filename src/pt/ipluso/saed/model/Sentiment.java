package pt.ipluso.saed.model;

/**
 * Representa os tipos de sentimento possíveis de um review.
 *
 * CONCEITO: ENUM - tipo enumerado (valores fixos)
 *
 * @author Melvin Pires
 */
public enum Sentiment {
    /**
     * Review positivo (classificação alta)
     */
    POSITIVE("Positivo"," 😊"),

    /**
     * Review negativo (classificação baixa)
     */
    NEGATIVE("Negativo", "😞"),

    /**
     * Review neutro (classificação média)
     */
    NEUTRAL("Neutro", "😐");

    // Atributos do enum
    private final String descricao;
    private final String emoji;

    // Construtor (sempre PRIVATE em enums)
    Sentiment(String descricao, String emoji) {
        this.descricao = descricao;
        this.emoji = emoji;
    }

    // Getters
    public String getDescricao() {
        return descricao;
    }

    public String getEmoji() {
        return emoji;
    }

    @Override
    public String toString() {
        return descricao + " " + emoji;
    }
}