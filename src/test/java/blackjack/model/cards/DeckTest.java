package blackjack.model.cards;

import blackjack.model.exceptions.EmptyDeckException;

import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class DeckTest {

    // a shuffler that does nothing, so the order is predictable
    private final Shuffler noShuffle = cards -> { };

    @Test
    void newDeckHas52Cards() {
        Deck deck = new Deck(noShuffle);
        assertEquals(52, deck.size());
    }

    @Test
    void deckHasNoDuplicateCards() throws EmptyDeckException {
        Deck deck = new Deck(noShuffle);
        Set<Card> drawn = new HashSet<>();
        for (int i = 0; i < 52; i++) {
            drawn.add(deck.draw());
        }
        assertEquals(52, drawn.size());
    }

    @Test
    void drawRemovesOneCard() throws EmptyDeckException {
        Deck deck = new Deck(noShuffle);
        deck.draw();
        assertEquals(51, deck.size());
    }

    @Test
    void drawFromEmptyDeckThrowsException() throws EmptyDeckException {
        Deck deck = new Deck(noShuffle);
        for (int i = 0; i < 52; i++) {
            deck.draw();
        }
        assertTrue(deck.isEmpty());
        assertThrows(EmptyDeckException.class, deck::draw);
    }

    @Test
    void resetFillsTheDeckAgain() throws EmptyDeckException {
        Deck deck = new Deck(noShuffle);
        deck.draw();
        deck.draw();
        deck.reset();
        assertEquals(52, deck.size());
    }

    @Test
    void deckUsesTheShuffler() throws EmptyDeckException {
        Deck normal = new Deck(noShuffle);
        Deck reversed = new Deck(cards -> Collections.reverse(cards));
        // the top card is the last card in the list
        assertEquals(new Card(Suit.SPADES, Rank.ACE), normal.draw());
        assertEquals(new Card(Suit.HEARTS, Rank.TWO), reversed.draw());
    }

    @Test
    void randomShufflerKeepsAll52Cards() throws EmptyDeckException {
        Deck deck = new Deck(new RandomShuffler());
        Set<Card> drawn = new HashSet<>();
        for (int i = 0; i < 52; i++) {
            drawn.add(deck.draw());
        }
        assertEquals(52, drawn.size());
    }
}
