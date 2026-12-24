package blackjack.model.players;

public class Player extends Participant {

    private boolean standing = false;

    public Player(String name) {
        super(name);
    }

    public void stand() {
        standing = true;
    }

    public boolean isStanding() {
        return standing;
    }

    // the player may keep taking cards until they stand, bust or reach 21
    @Override
    public boolean canHit() {
        return !standing && getHand().getValue() < 21;
    }

    @Override
    public void clearHand() {
        super.clearHand();
        standing = false;
    }
}
