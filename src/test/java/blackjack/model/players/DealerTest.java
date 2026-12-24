package blackjack.model.players;

import blackjack.model.cards.Card;
import blackjack.model.cards.Rank;
import blackjack.model.cards.Suit;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DealerTest {

    private void give(Participant participant, Rank... ranks) {
        for (Rank rank : ranks) {
            participant.receive(new Card(Suit.SPADES, rank));
        }
    }

    @Test
    void dealerHasTheNameDealer() {
        assertEquals("Dealer", new Dealer().getName());
    }

    @Test
    void dealerHitsOnSixteen() {
        Dealer dealer = new Dealer();
        give(dealer, Rank.TEN, Rank.SIX);
        assertTrue(dealer.canHit());
    }

    @Test
    void dealerStandsOnSeventeen() {
        Dealer dealer = new Dealer();
        give(dealer, Rank.TEN, Rank.SEVEN);
        assertFalse(dealer.canHit());
    }

    @Test
    void dealerStandsOnSoftSeventeen() {
        Dealer dealer = new Dealer();
        give(dealer, Rank.ACE, Rank.SIX);
        assertFalse(dealer.canHit());
    }

    @Test
    void dealerStopsWhenBust() {
        Dealer dealer = new Dealer();
        give(dealer, Rank.TEN, Rank.SIX, Rank.KING);
        assertFalse(dealer.canHit());
    }

    @Test
    void sameCallGivesDifferentAnswersForPlayerAndDealer() {
        Participant player = new Player("Anna");
        Participant dealer = new Dealer();
        List<Participant> participants = List.of(player, dealer);
        for (Participant participant : participants) {
            give(participant, Rank.TEN, Rank.SEVEN);
        }
        // both hands are worth 17, but each one decides in its own way
        assertTrue(player.canHit());
        assertFalse(dealer.canHit());
    }
}
