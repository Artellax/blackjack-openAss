package blackjack.model.game;

import blackjack.model.cards.Card;
import blackjack.model.cards.Rank;
import blackjack.model.cards.Shuffler;
import blackjack.model.cards.Suit;
import blackjack.model.players.Dealer;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GameTest {

    private Card card(Rank rank) {
        return new Card(Suit.HEARTS, rank);
    }

    private Card card(Rank rank, Suit suit) {
        return new Card(suit, rank);
    }

    // a shuffler that puts the given cards on top, in the order they will be drawn
    private Shuffler stacked(Card... drawOrder) {
        return cards -> {
            List<Card> top = Arrays.asList(drawOrder);
            cards.removeAll(top);
            for (int i = drawOrder.length - 1; i >= 0; i--) {
                cards.add(drawOrder[i]);
            }
        };
    }

    // the cards are dealt in this order: player, dealer, player, dealer
    private Game gameWith(Card... drawOrder) {
        Game game = new Game(stacked(drawOrder));
        game.startRound();
        return game;
    }

    @Test
    void startRoundDealsTwoCardsToEach() {
        Game game = gameWith(card(Rank.TEN), card(Rank.NINE), card(Rank.FIVE), card(Rank.SEVEN));
        assertEquals(2, game.getPlayer().getHand().size());
        assertEquals(2, game.getDealer().getHand().size());
        assertTrue(game.isRoundInProgress());
        assertNull(game.getResult());
    }

    @Test
    void playerBlackjackWinsAtOnce() {
        Game game = gameWith(card(Rank.ACE), card(Rank.NINE), card(Rank.KING), card(Rank.EIGHT));
        assertFalse(game.isRoundInProgress());
        assertEquals(RoundResult.PLAYER_WIN, game.getResult());
    }

    @Test
    void dealerBlackjackBeatsThePlayer() {
        Game game = gameWith(card(Rank.TEN), card(Rank.ACE), card(Rank.NINE), card(Rank.KING));
        assertFalse(game.isRoundInProgress());
        assertEquals(RoundResult.DEALER_WIN, game.getResult());
    }

    @Test
    void twoBlackjacksArePush() {
        Game game = gameWith(card(Rank.ACE), card(Rank.ACE, Suit.SPADES),
                card(Rank.KING), card(Rank.KING, Suit.SPADES));
        assertEquals(RoundResult.PUSH, game.getResult());
    }

    @Test
    void hitGivesThePlayerAnotherCard() {
        Game game = gameWith(card(Rank.TEN), card(Rank.NINE), card(Rank.FIVE), card(Rank.SEVEN),
                card(Rank.TWO));
        game.hit();
        assertEquals(3, game.getPlayer().getHand().size());
        assertEquals(17, game.getPlayer().getHand().getValue());
        assertTrue(game.isRoundInProgress());
    }

    @Test
    void bustingEndsTheRoundAndDealerDoesNotDraw() {
        Game game = gameWith(card(Rank.TEN), card(Rank.NINE), card(Rank.SIX), card(Rank.SEVEN),
                card(Rank.KING));
        game.hit();
        assertTrue(game.getPlayer().getHand().isBust());
        assertFalse(game.isRoundInProgress());
        assertEquals(RoundResult.DEALER_WIN, game.getResult());
        assertEquals(2, game.getDealer().getHand().size());
    }

    @Test
    void standMakesTheDealerDrawUntilSeventeen() {
        // player 18, dealer 6 + 5 = 11, then draws 2 (13) and 4 (17)
        Game game = gameWith(card(Rank.TEN), card(Rank.SIX), card(Rank.EIGHT), card(Rank.FIVE),
                card(Rank.TWO), card(Rank.FOUR));
        game.stand();
        assertEquals(17, game.getDealer().getHand().getValue());
        assertEquals(RoundResult.PLAYER_WIN, game.getResult());
    }

    @Test
    void playerWinsWhenTheDealerBusts() {
        Game game = gameWith(card(Rank.TEN), card(Rank.TEN, Suit.SPADES), card(Rank.EIGHT), card(Rank.SIX),
                card(Rank.KING));
        game.stand();
        assertTrue(game.getDealer().getHand().isBust());
        assertEquals(RoundResult.PLAYER_WIN, game.getResult());
    }

    @Test
    void sameTotalIsPush() {
        Game game = gameWith(card(Rank.TEN), card(Rank.TEN, Suit.SPADES), card(Rank.EIGHT),
                card(Rank.EIGHT, Suit.SPADES));
        game.stand();
        assertEquals(RoundResult.PUSH, game.getResult());
    }

    @Test
    void dealerWinsWithTheHigherTotal() {
        Game game = gameWith(card(Rank.TEN), card(Rank.TEN, Suit.SPADES), card(Rank.SEVEN),
                card(Rank.NINE));
        game.stand();
        assertEquals(RoundResult.DEALER_WIN, game.getResult());
    }

    @Test
    void hitAfterTheRoundIsFinishedDoesNothing() {
        Game game = gameWith(card(Rank.TEN), card(Rank.NINE), card(Rank.SIX), card(Rank.SEVEN),
                card(Rank.KING), card(Rank.TWO));
        game.hit();
        game.hit();
        assertEquals(3, game.getPlayer().getHand().size());
    }

    @Test
    void hitBeforeTheFirstRoundDoesNothing() {
        Game game = new Game(cards -> { });
        game.hit();
        game.stand();
        assertEquals(0, game.getPlayer().getHand().size());
        assertTrue(game.getResults().isEmpty());
    }

    @Test
    void dealerIsStillADealerAndPlayerIsNotDealer() {
        Game game = new Game(cards -> { });
        assertTrue(game.getDealer() instanceof Dealer);
        assertEquals("You", game.getPlayer().getName());
    }

    @Test
    void resultsAreCounted() {
        Game game = gameWith(card(Rank.ACE), card(Rank.NINE), card(Rank.KING), card(Rank.EIGHT));
        assertEquals(1, game.getResults().size());
        assertEquals(1, game.countOf(RoundResult.PLAYER_WIN));
        assertEquals(0, game.countOf(RoundResult.DEALER_WIN));
        assertEquals(0, game.countOf(RoundResult.PUSH));
    }

    @Test
    void deckIsShuffledAgainWhenFewCardsAreLeft() {
        Game game = new Game(cards -> { });
        boolean reshuffled = false;
        for (int round = 0; round < 30 && !reshuffled; round++) {
            game.startRound();
            reshuffled = game.wasDeckReshuffled();
            game.stand();
        }
        assertTrue(reshuffled);
    }
}
