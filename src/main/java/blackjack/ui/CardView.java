package blackjack.ui;

import blackjack.model.cards.Card;
import blackjack.model.cards.Suit;
import javafx.geometry.Pos;
import javafx.scene.control.Label;

// how one card looks on the screen
public class CardView extends Label {

    private static final String BASE_STYLE =
            "-fx-font-size: 28; -fx-font-weight: bold; -fx-min-width: 80; -fx-min-height: 110; "
                    + "-fx-border-color: black; -fx-border-radius: 6; -fx-background-radius: 6; ";

    // a card that is face up
    public CardView(Card card) {
        super(card.getRank().getSymbol() + symbolOf(card.getSuit()));
        setAlignment(Pos.CENTER);
        boolean red = card.getSuit() == Suit.HEARTS || card.getSuit() == Suit.DIAMONDS;
        setStyle(BASE_STYLE + "-fx-background-color: white; -fx-text-fill: " + (red ? "red" : "black") + ";");
    }

    // a card that is face down
    public CardView() {
        super("?");
        setAlignment(Pos.CENTER);
        setStyle(BASE_STYLE + "-fx-background-color: #3b5bdb; -fx-text-fill: white;");
    }

    private static String symbolOf(Suit suit) {
        switch (suit) {
            case HEARTS:
                return "\u2665";
            case DIAMONDS:
                return "\u2666";
            case CLUBS:
                return "\u2663";
            case SPADES:
                return "\u2660";
            default:
                return "?";
        }
    }
}
