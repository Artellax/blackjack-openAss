package blackjack.model.cards;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class HandTest {

    // helper: makes a hand with these ranks (the suit does not matter for the value)
    private Hand handOf(Rank... ranks) {
        Hand hand = new Hand();
        for (Rank rank : ranks) {
            hand.add(new Card(Suit.HEARTS, rank));
        }
        return hand;
    }

    @Test
    void emptyHandIsWorthZero() {
        assertEquals(0, new Hand().getValue());
    }

    @Test
    void numberCardsAreAddedUp() {
        assertEquals(12, handOf(Rank.FIVE, Rank.SEVEN).getValue());
    }

    @Test
    void faceCardsAreWorthTen() {
        assertEquals(20, handOf(Rank.KING, Rank.QUEEN).getValue());
    }

    @Test
    void aceCountsAsElevenWhenPossible() {
        assertEquals(17, handOf(Rank.ACE, Rank.SIX).getValue());
    }

    @Test
    void aceCountsAsOneToAvoidBust() {
        assertEquals(17, handOf(Rank.ACE, Rank.SIX, Rank.KING).getValue());
    }

    @Test
    void twoAcesAreWorthTwelve() {
        assertEquals(12, handOf(Rank.ACE, Rank.ACE).getValue());
    }

    @Test
    void handOver21IsBust() {
        Hand hand = handOf(Rank.KING, Rank.QUEEN, Rank.FIVE);
        assertEquals(25, hand.getValue());
        assertTrue(hand.isBust());
    }

    @Test
    void aceAndKingIsBlackjack() {
        assertTrue(handOf(Rank.ACE, Rank.KING).isBlackjack());
    }

    @Test
    void twentyOneWithThreeCardsIsNotBlackjack() {
        Hand hand = handOf(Rank.SEVEN, Rank.SEVEN, Rank.SEVEN);
        assertEquals(21, hand.getValue());
        assertFalse(hand.isBlackjack());
    }

    @Test
    void higherTotalWins() {
        Hand eighteen = handOf(Rank.TEN, Rank.EIGHT);
        Hand seventeen = handOf(Rank.TEN, Rank.SEVEN);
        assertTrue(eighteen.compareTo(seventeen) > 0);
        assertTrue(seventeen.compareTo(eighteen) < 0);
    }

    @Test
    void sameTotalIsEqual() {
        Hand a = handOf(Rank.TEN, Rank.EIGHT);
        Hand b = handOf(Rank.NINE, Rank.NINE);
        assertEquals(0, a.compareTo(b));
    }

    @Test
    void bustLosesToAnyHandThatIsNotBust() {
        Hand bust = handOf(Rank.KING, Rank.QUEEN, Rank.FIVE);
        Hand low = handOf(Rank.TWO, Rank.THREE);
        assertTrue(bust.compareTo(low) < 0);
    }

    @Test
    void blackjackBeatsTwentyOneWithThreeCards() {
        Hand blackjack = handOf(Rank.ACE, Rank.KING);
        Hand twentyOne = handOf(Rank.SEVEN, Rank.SEVEN, Rank.SEVEN);
        assertTrue(blackjack.compareTo(twentyOne) > 0);
    }

    @Test
    void getCardsReturnsACopy() {
        Hand hand = handOf(Rank.FIVE);
        List<Card> copy = hand.getCards();
        copy.clear();
        assertEquals(1, hand.size());
    }

    @Test
    void addingNullThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new Hand().add(null));
    }
}
