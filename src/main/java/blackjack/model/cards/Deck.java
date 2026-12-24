package blackjack.model.cards;

import blackjack.model.exceptions.EmptyDeckException;

import java.util.ArrayList;
import java.util.List;

public class Deck {

    private final List<Card> cards;
    private final Shuffler shuffler;

    public Deck(Shuffler shuffler) {
        this.shuffler = shuffler;
        this.cards = new ArrayList<>();
        reset();
    }

    public void reset() {
        cards.clear();
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                cards.add(new Card(suit, rank));
            }
        }
        shuffler.shuffle(cards);
    }

    public Card draw() throws EmptyDeckException {
        if (cards.isEmpty()) {
            throw new EmptyDeckException();
        }
        return cards.remove(cards.size() - 1);
    }

    public int size() {
        return cards.size();
    }

    public boolean isEmpty() {
        return cards.isEmpty();
    }
}
