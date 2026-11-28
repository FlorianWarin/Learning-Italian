package fr.flashcards;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

import java.time.LocalDate;

/**
 * Une flashcard italien -> français, rangée dans une "boîte" de Leitner (1 à 5).
 * Plus la boîte est haute, plus la carte revient tard.
 */
@Entity
public class Card {

    /** Nombre de jours avant la prochaine révision, indexé par boîte (1..5). */
    private static final int[] INTERVALS_DAYS = {0, 0, 1, 3, 7, 14};
    public static final int MAX_BOX = 5;

    @Id
    @GeneratedValue
    private Long id;
    private String italian;
    private String french;
    private int box = 1;
    private LocalDate nextReview = LocalDate.now();

    protected Card() {
    }

    public Card(String italian, String french) {
        this.italian = italian;
        this.french = french;
    }

    /** Bonne réponse : la carte monte d'une boîte. Mauvaise : retour en boîte 1. */
    public void review(boolean correct) {
        box = correct ? Math.min(box + 1, MAX_BOX) : 1;
        nextReview = LocalDate.now().plusDays(INTERVALS_DAYS[box]);
    }

    public Long getId() { return id; }
    public String getItalian() { return italian; }
    public String getFrench() { return french; }
    public int getBox() { return box; }
    public LocalDate getNextReview() { return nextReview; }
}
