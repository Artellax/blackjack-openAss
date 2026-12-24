package blackjack.model.players;

import blackjack.model.cards.Card;
import blackjack.model.cards.Rank;
import blackjack.model.cards.Suit;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PlayerTest {

    private void give(Player player, Rank... ranks) {
        for (Rank rank : ranks) {
            player.receive(new Card(Suit.CLUBS, rank));
        }
    }

    @Test
    void playerKeepsItsName() {
        assertEquals("Anna", new Player("Anna").getName());
    }

    @Test
    void playerCanHitAtTheStart() {
        assertTrue(new Player("Anna").canHit());
    }

    @Test
    void playerCannotHitAfterStanding() {
        Player player = new Player("Anna");
        give(player, Rank.TEN, Rank.FIVE);
        player.stand();
        assertTrue(player.isStanding());
        assertFalse(player.canHit());
    }

    @Test
    void playerCannotHitWhenBust() {
        Player player = new Player("Anna");
        give(player, Rank.TEN, Rank.SIX, Rank.KING);
        assertFalse(player.canHit());
    }

    @Test
    void playerCannotHitOnTwentyOne() {
        Player player = new Player("Anna");
        give(player, Rank.ACE, Rank.KING);
        assertFalse(player.canHit());
    }

    @Test
    void clearHandAlsoResetsStanding() {
        Player player = new Player("Anna");
        give(player, Rank.TEN, Rank.FIVE);
        player.stand();
        player.clearHand();
        assertFalse(player.isStanding());
        assertEquals(0, player.getHand().size());
        assertTrue(player.canHit());
    }
}
