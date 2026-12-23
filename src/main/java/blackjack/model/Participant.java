package blackjack.model;

public abstract class Participant {

    private final String name;
    private final Hand hand = new Hand();

    protected Participant(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Hand getHand() {
        return hand;
    }

    public void receive(Card card) {
        hand.add(card);
    }

    public void clearHand() {
        hand.clear();
    }

    // each kind of participant decides for itself if it may take another card
    public abstract boolean canHit();
}
