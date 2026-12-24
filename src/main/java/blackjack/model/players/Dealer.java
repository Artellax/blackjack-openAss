package blackjack.model.players;

public class Dealer extends Participant {

    public Dealer() {
        super("Dealer");
    }

    // the dealer has a fixed rule: take a card on 16 or less, stop on 17 or more
    @Override
    public boolean canHit() {
        return getHand().getValue() < 17;
    }
}
