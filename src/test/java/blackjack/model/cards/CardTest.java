package blackjack.model.cards;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CardTest {

    @Test
    void higherRankIsBigger() {
        Card king = new Card(Suit.HEARTS, Rank.KING);
        Card two = new Card(Suit.HEARTS, Rank.TWO);
        assertTrue(king.compareTo(two) > 0);
    }

    @Test
    void sameCardIsZero() {
        Card a = new Card(Suit.HEARTS, Rank.FIVE);
        Card b = new Card(Suit.HEARTS, Rank.FIVE);
        assertEquals(0, a.compareTo(b));
    }

    @Test
    void sameRankIsOrderedBySuit() {
        Card hearts = new Card(Suit.HEARTS, Rank.FIVE);
        Card spades = new Card(Suit.SPADES, Rank.FIVE);
        assertTrue(hearts.compareTo(spades) < 0);
    }

    @Test
    void equalCardsHaveSameHashCode() {
        Card a = new Card(Suit.CLUBS, Rank.ACE);
        Card b = new Card(Suit.CLUBS, Rank.ACE);
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    void faceCardsAreWorthTen() {
        assertEquals(10, new Card(Suit.CLUBS, Rank.QUEEN).getValue());
    }

    @Test
    void aceIsWorthEleven() {
        assertEquals(11, new Card(Suit.CLUBS, Rank.ACE).getValue());
    }

    @Test
    void nullSuitThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new Card(null, Rank.ACE));
    }
}
