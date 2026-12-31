package blackjack.model.cards;

import java.util.List;

@FunctionalInterface
public interface Shuffler {

    void shuffle(List<Card> cards);
}
