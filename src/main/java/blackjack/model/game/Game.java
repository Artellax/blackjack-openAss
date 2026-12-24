package blackjack.model.game;

import blackjack.model.cards.Card;
import blackjack.model.cards.Deck;
import blackjack.model.cards.Shuffler;
import blackjack.model.exceptions.EmptyDeckException;
import blackjack.model.players.Dealer;
import blackjack.model.players.Player;

import java.util.ArrayList;
import java.util.List;

public class Game {

    // a new round only starts with enough cards, so a round never runs out of cards
    private static final int MIN_CARDS_FOR_ROUND = 20;

    private final Deck deck;
    private final Player player;
    private final Dealer dealer;
    private final List<RoundResult> results = new ArrayList<>();

    private boolean roundInProgress = false;
    private boolean deckReshuffled = false;
    private RoundResult result;

    public Game(Shuffler shuffler) {
        this.deck = new Deck(shuffler);
        this.player = new Player("You");
        this.dealer = new Dealer();
    }

    public void startRound() {
        player.clearHand();
        dealer.clearHand();
        result = null;
        deckReshuffled = false;

        if (deck.size() < MIN_CARDS_FOR_ROUND) {
            deck.reset();
            deckReshuffled = true;
        }

        player.receive(drawCard());
        dealer.receive(drawCard());
        player.receive(drawCard());
        dealer.receive(drawCard());
        roundInProgress = true;

        // a blackjack at the start ends the round right away
        if (player.getHand().isBlackjack() || dealer.getHand().isBlackjack()) {
            finishRound();
        }
    }

    public void hit() {
        if (!roundInProgress || !player.canHit()) {
            return;
        }
        player.receive(drawCard());
        if (player.getHand().isBust()) {
            finishRound();
        } else if (!player.canHit()) {
            // the player reached 21, so there is nothing more to do
            stand();
        }
    }

    public void stand() {
        if (!roundInProgress) {
            return;
        }
        player.stand();
        while (dealer.canHit()) {
            dealer.receive(drawCard());
        }
        finishRound();
    }

    private void finishRound() {
        if (player.getHand().isBust()) {
            result = RoundResult.DEALER_WIN;
        } else if (dealer.getHand().isBust()) {
            result = RoundResult.PLAYER_WIN;
        } else {
            int comparison = player.getHand().compareTo(dealer.getHand());
            if (comparison > 0) {
                result = RoundResult.PLAYER_WIN;
            } else if (comparison < 0) {
                result = RoundResult.DEALER_WIN;
            } else {
                result = RoundResult.PUSH;
            }
        }
        results.add(result);
        roundInProgress = false;
    }

    // if the deck runs out anyway, it is shuffled again and the draw is tried again
    private Card drawCard() {
        try {
            return deck.draw();
        } catch (EmptyDeckException e) {
            deck.reset();
            deckReshuffled = true;
            return drawCard();
        }
    }

    public int countOf(RoundResult wanted) {
        return (int) results.stream()
                .filter(r -> r == wanted)
                .count();
    }

    public Player getPlayer() {
        return player;
    }

    public Dealer getDealer() {
        return dealer;
    }

    public boolean isRoundInProgress() {
        return roundInProgress;
    }

    // null while a round is still running, so check isRoundInProgress() first
    public RoundResult getResult() {
        return result;
    }

    public boolean wasDeckReshuffled() {
        return deckReshuffled;
    }

    public int getCardsLeft() {
        return deck.size();
    }

    public List<RoundResult> getResults() {
        return new ArrayList<>(results);
    }
}
