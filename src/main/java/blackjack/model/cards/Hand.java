package blackjack.model.cards;

import java.util.ArrayList;
import java.util.List;

public class Hand implements Comparable<Hand> {

    private final List<Card> cards = new ArrayList<>();

    public void add(Card card) {
        if (card == null) {
            throw new IllegalArgumentException("Card cannot be null");
        }
        cards.add(card);
    }

    public void clear() {
        cards.clear();
    }

    public int size() {
        return cards.size();
    }

    // returns a copy, so outside code cannot change the real list
    public List<Card> getCards() {
        return new ArrayList<>(cards);
    }

    public int getValue() {
        int total = cards.stream()
                .mapToInt(Card::getValue)
                .sum();
        long aces = cards.stream()
                .filter(card -> card.getRank() == Rank.ACE)
                .count();

        // an ace counts as 11, but changes to 1 if the hand would go over 21
        while (total > 21 && aces > 0) {
            total -= 10;
            aces--;
        }
        return total;
    }

    public boolean isBust() {
        return getValue() > 21;
    }

    public boolean isBlackjack() {
        return cards.size() == 2 && getValue() == 21;
    }

    // bust is the weakest, then the totals, and a blackjack is the strongest
    private int strength() {
        if (isBust()) {
            return -1;
        }
        if (isBlackjack()) {
            return 22;
        }
        return getValue();
    }

    // Only compares the strength of the hands. Two different hands can give 0,
    // so compareTo is not consistent with equals (equals is not overridden).
    @Override
    public int compareTo(Hand other) {
        return Integer.compare(this.strength(), other.strength());
    }

    @Override
    public String toString() {
        return cards + " = " + getValue();
    }
}
