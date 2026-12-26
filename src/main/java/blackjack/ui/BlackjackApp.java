package blackjack.ui;

import blackjack.model.cards.Card;
import blackjack.model.cards.RandomShuffler;
import blackjack.model.game.Game;
import blackjack.model.game.RoundResult;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.List;

public class BlackjackApp extends Application {

    private final Game game = new Game(new RandomShuffler());

    private final HBox dealerCards = new HBox(10);
    private final HBox playerCards = new HBox(10);
    private final Label dealerTotal = new Label();
    private final Label playerTotal = new Label();
    private final Label message = new Label();
    private final Label info = new Label();
    private final Label stats = new Label();
    private final Button hitButton = new Button("Hit");
    private final Button standButton = new Button("Stand");
    private final Button newRoundButton = new Button("New round");

    @Override
    public void start(Stage stage) {
        Scene gameScene = new Scene(createGameScreen(), 700, 650);

        // the start screen only shows a title and a button; the first round is dealt when it is clicked
        Button startButton = new Button("Start");
        startButton.setOnAction(event -> {
            game.startRound();
            refresh();
            stage.setScene(gameScene);
        });
        Scene startScene = new Scene(createStartScreen(startButton), 700, 650);

        stage.setTitle("Blackjack");
        stage.setScene(startScene);
        stage.show();
    }

    private VBox createStartScreen(Button startButton) {
        Label title = new Label("Blackjack");
        title.setStyle("-fx-text-fill: white; -fx-font-size: 48; -fx-font-weight: bold;");

        Label rules = new Label("Get closer to 21 than the dealer, without going over.\n"
                + "Hit takes another card. Stand ends your turn.");
        rules.setStyle("-fx-text-fill: white; -fx-font-size: 16; -fx-text-alignment: center;");

        startButton.setStyle("-fx-font-size: 20;");

        VBox box = new VBox(25, title, rules, startButton);
        box.setAlignment(Pos.CENTER);
        box.setStyle("-fx-background-color: #1e6b3a;");
        return box;
    }

    private VBox createGameScreen() {
        hitButton.setOnAction(event -> {
            game.hit();
            refresh();
        });
        standButton.setOnAction(event -> {
            game.stand();
            refresh();
        });
        newRoundButton.setOnAction(event -> {
            game.startRound();
            refresh();
        });

        dealerCards.setAlignment(Pos.CENTER);
        playerCards.setAlignment(Pos.CENTER);
        HBox buttons = new HBox(10, hitButton, standButton, newRoundButton);
        buttons.setAlignment(Pos.CENTER);

        VBox root = new VBox(12,
                stats,
                whiteLabel("Dealer"), dealerCards, dealerTotal,
                whiteLabel("You"), playerCards, playerTotal,
                message, info,
                buttons);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #1e6b3a;");

        for (Label label : List.of(stats, dealerTotal, playerTotal, info)) {
            label.setStyle("-fx-text-fill: white; -fx-font-size: 16;");
        }
        message.setStyle("-fx-text-fill: yellow; -fx-font-size: 22; -fx-font-weight: bold;");

        return root;
    }

    // draws everything again from the current state of the game
    private void refresh() {
        boolean playing = game.isRoundInProgress();

        showCards(playerCards, game.getPlayer().getHand().getCards(), false);
        // during the round the dealer's second card stays hidden
        showCards(dealerCards, game.getDealer().getHand().getCards(), playing);

        playerTotal.setText("Total: " + game.getPlayer().getHand().getValue());
        if (playing) {
            dealerTotal.setText("Total: ?");
        } else {
            dealerTotal.setText("Total: " + game.getDealer().getHand().getValue());
        }

        message.setText(playing ? "Your turn: Hit or Stand?" : resultText(game.getResult()));
        info.setText(game.wasDeckReshuffled() ? "The deck was shuffled." : "");
        stats.setText("Wins: " + game.countOf(RoundResult.PLAYER_WIN)
                + "   Losses: " + game.countOf(RoundResult.DEALER_WIN)
                + "   Pushes: " + game.countOf(RoundResult.PUSH)
                + "   Cards left: " + game.getCardsLeft());

        hitButton.setDisable(!playing);
        standButton.setDisable(!playing);
        newRoundButton.setDisable(playing);
    }

    private void showCards(HBox box, List<Card> cards, boolean hideSecondCard) {
        box.getChildren().clear();
        for (int i = 0; i < cards.size(); i++) {
            if (hideSecondCard && i == 1) {
                box.getChildren().add(new CardView());
            } else {
                box.getChildren().add(new CardView(cards.get(i)));
            }
        }
    }

    private String resultText(RoundResult result) {
        switch (result) {
            case PLAYER_WIN:
                return "You win!";
            case DEALER_WIN:
                return "The dealer wins.";
            default:
                return "Push: it's a tie.";
        }
    }

    private Label whiteLabel(String text) {
        Label label = new Label(text);
        label.setStyle("-fx-text-fill: white; -fx-font-size: 20; -fx-font-weight: bold;");
        return label;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
