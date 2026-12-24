package blackjack.model.players;

import blackjack.model.cards.Card;
import blackjack.model.cards.Rank;
import blackjack.model.cards.Suit;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ParticipantTest {

    // Participant is abstract, so the test makes a small subclass
    private Participant createParticipant() {
        return new Participant("Test") {
            @Override
            public boolean canHit() {
                return true;
            }
        };
    }

    @Test
    void participantKeepsItsName() {
        assertEquals("Test", createParticipant().getName());
    }

    @Test
    void receivedCardEndsUpInTheHand() {
        Participant participant = createParticipant();
        participant.receive(new Card(Suit.CLUBS, Rank.NINE));
        assertEquals(1, participant.getHand().size());
        assertEquals(9, participant.getHand().getValue());
    }

    @Test
    void clearHandRemovesAllCards() {
        Participant participant = createParticipant();
        participant.receive(new Card(Suit.CLUBS, Rank.NINE));
        participant.clearHand();
        assertEquals(0, participant.getHand().size());
    }
}
