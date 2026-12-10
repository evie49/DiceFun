import javafx.application.Application;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.geometry.Pos;
import javafx.scene.text.Font;
import javafx.scene.layout.StackPane;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox; 
import javafx.scene.text.Text;
import java.util.ArrayList;
import javafx.scene.control.Alert;

/** 
* Graphic user interface for ShutBox Game
* @author E. Yeung
**/

public class GUIDriver extends Application {

    public static void main() {
        launch();
    }

    Game game = new Game();
    Die dieOne = new Die();
    Die dieTwo = new Die();
    boolean lastTurnComplete = true;
    boolean rollTwoDie = true;
    int diceValue = 0;
    boolean popupOne = true;

    Button[] buttons = new Button[9];

    @Override
    public void start(Stage stage) {

        // Layout setup
        StackPane root = new StackPane();
        VBox layout = new VBox(12);
        VBox info = new VBox(4);
        layout.setAlignment(Pos.CENTER);
        info.setAlignment(Pos.CENTER);

        // Font setup
        Font bigFont = Font.font("Arial", 28);
        Font roundFont = Font.font("Arial", 22);
        Font medFont = Font.font("Arial", 19);
        Font btnFont = Font.font("Arial", 17);

        // Text setup
        Label title = new Label("ShutBox Game");
        title.setFont(bigFont);
        Text player1score = new Text("Player 1: " + game.getPlayer1Score());
        Text player2score = new Text("Player 2: " + game.getPlayer2Score());
        player1score.setFont(medFont);
        player2score.setFont(medFont);
        Text round = new Text("Round " + game.getCurrentRound());
        round.setFont(roundFont);
        Text rollInfo = new Text("Player "+game.getCurrentPlayer()+" starts");
        rollInfo.setFont(roundFont);

        // Creating buttons 
        HBox allbtns = new HBox(); 
        allbtns.setAlignment(Pos.CENTER);
        for (int i = 0; i < buttons.length; i++) {
            buttons[i] = new Button(Integer.toString(i+1));
            buttons[i].setFont(btnFont); 
            buttons[i].setStyle("-fx-background-color:#c5fae3");
            allbtns.getChildren().add(buttons[i]);
        }

        // Game control buttons
        HBox gameControls = new HBox();
        gameControls.setAlignment(Pos.CENTER);
        Button lockIn = new Button("Lock In");
        Button endGame = new Button("End Game");
        Button rollDice = new Button("Roll Dice");
        Button switchPlayer = new Button("Switch Player");
        lockIn.setFont(btnFont);
        endGame.setFont(btnFont);
        rollDice.setFont(btnFont);
        switchPlayer.setFont(btnFont);
        gameControls.getChildren().addAll(rollDice,lockIn,switchPlayer,endGame);

        // Alert setup
        Alert badInput = new Alert(Alert.AlertType.WARNING);
        badInput.setContentText("Your input is invalid. Double check your numbers.");
        badInput.setTitle("Invalid Input");
        Alert turnNotComplete = new Alert(Alert.AlertType.WARNING);
        turnNotComplete.setContentText("You need to lock in your guesses and complete your turn before re-rolling the die");
        turnNotComplete.setTitle("Turn Incomplete");
        Alert notifyOneDie = new Alert(Alert.AlertType.INFORMATION);
        notifyOneDie.setContentText("Since 7,8 and 9 are closed you are now only rolling 1 die.");
        notifyOneDie.setTitle("Game change");

        // Ends the game 
        endGame.setOnAction(e -> {
            gameOver(new Stage());
        });

        // Switches player and adds score to leaderboard
        // updates round number if player 2 has completed turn
        switchPlayer.setOnAction(e -> {
            game.switchPlayer();
            player1score.setText("Player 1: " + game.getPlayer1Score());
            player2score.setText("Player 2: " + game.getPlayer2Score());
            round.setText("Round " + game.getCurrentRound());
            lastTurnComplete = true;
            rollTwoDie = true;
            popupOne = true;
            for (Button button : buttons) {
                button.setStyle("-fx-background-color:#c5fae3");
                button.setDisable(false);
            }
            if (game.getCurrentRound() > 5) {
            gameOver(new Stage());
            }
            rollInfo.setText("It is Player "+game.getCurrentPlayer()+"'s turn!");
        });
        
        // Dice rolling
        rollDice.setOnAction(e -> {
            if (rollTwoDie && lastTurnComplete) {
                diceValue = dieOne.roll()+dieTwo.roll();
                rollInfo.setText("You rolled "+ diceValue);
                lastTurnComplete = false;
            }
            else if (lastTurnComplete) {
                diceValue = dieOne.roll();
                rollInfo.setText("You rolled "+ diceValue);
                lastTurnComplete = false;
            }
            else {
                turnNotComplete.showAndWait(); 
            }
        });

        // Buttons interacting with tiles
        buttons[0].setOnAction(e -> {
            game.flipTile(0);
            if (buttons[0].getStyle().contains("-fx-background-color:#c5fae3")) {
                buttons[0].setStyle("-fx-background-color:#9bc7e8");
            }
            else {
                buttons[0].setStyle("-fx-background-color:#c5fae3");
            }
        });

         buttons[1].setOnAction(e -> {
            game.flipTile(1);
            if (buttons[1].getStyle().contains("-fx-background-color:#c5fae3")) {
                buttons[1].setStyle("-fx-background-color:#9bc7e8");
            }
            else {
                buttons[1].setStyle("-fx-background-color:#c5fae3");
            }
        });

         buttons[2].setOnAction(e -> {
            game.flipTile(2);
            if (buttons[2].getStyle().contains("-fx-background-color:#c5fae3")) {
                buttons[2].setStyle("-fx-background-color:#9bc7e8");
            }
            else {
                buttons[2].setStyle("-fx-background-color:#c5fae3");
            }
        });

         buttons[3].setOnAction(e -> {
            game.flipTile(3);
            if (buttons[3].getStyle().contains("-fx-background-color:#c5fae3")) {
                buttons[3].setStyle("-fx-background-color:#9bc7e8");
            }
            else {
                buttons[3].setStyle("-fx-background-color:#c5fae3");
            }
        });

         buttons[4].setOnAction(e -> {
            game.flipTile(4);
            if (buttons[4].getStyle().contains("-fx-background-color:#c5fae3")) {
                buttons[4].setStyle("-fx-background-color:#9bc7e8");
            }
            else {
                buttons[4].setStyle("-fx-background-color:#c5fae3");
            }
        });

         buttons[5].setOnAction(e -> {
            game.flipTile(5);
            if (buttons[5].getStyle().contains("-fx-background-color:#c5fae3")) {
                buttons[5].setStyle("-fx-background-color:#9bc7e8");
            }
            else {
                buttons[5].setStyle("-fx-background-color:#c5fae3");
            }
        });

         buttons[6].setOnAction(e -> {
            game.flipTile(6);
            if (buttons[6].getStyle().contains("-fx-background-color:#c5fae3")) {
                buttons[6].setStyle("-fx-background-color:#9bc7e8");
            }
            else {
                buttons[6].setStyle("-fx-background-color:#c5fae3");
            }
        });

         buttons[7].setOnAction(e -> {
            game.flipTile(7);
            if (buttons[7].getStyle().contains("-fx-background-color:#c5fae3")) {
                buttons[7].setStyle("-fx-background-color:#9bc7e8");
            }
            else {
                buttons[7].setStyle("-fx-background-color:#c5fae3");
            }
        });

         buttons[8].setOnAction(e -> {
            game.flipTile(8);
            if (buttons[8].getStyle().contains("-fx-background-color:#c5fae3")) {
                buttons[8].setStyle("-fx-background-color:#9bc7e8");
            }
            else {
                buttons[8].setStyle("-fx-background-color:#c5fae3");
            }
        });

        lockIn.setOnAction(e -> {

            if (game.isValidInput(diceValue)) {
                ArrayList<Integer> btnToLock = game.lockTiles();
                for (Integer index : btnToLock) {
                    buttons[index.intValue()-1].setStyle("-fx-background-color:#827e7e");
                    buttons[index.intValue()-1].setDisable(true); 
                }
                if (game.rollOne()&& popupOne) {
                    popupOne = false;
                    rollTwoDie = false;
                    notifyOneDie.showAndWait();
                }
                lastTurnComplete = true; 
                rollInfo.setText("Turn Complete. Roll Again!");
            }
            else {
                badInput.showAndWait(); 
            }
        });

        // display
        info.getChildren().addAll(round,player1score,player2score);
        layout.getChildren().addAll(title,info,allbtns,gameControls,rollInfo);
        root.getChildren().addAll(layout); 
        Scene scene = new Scene(root, 640, 480);
        stage.setScene(scene);
        stage.show();
    }

    public void gameOver(Stage estage) {
        // Text setup for Game Over screen
        StackPane finale = new StackPane();
        VBox layout = new VBox(10);
        Text gameDone = new Text("THE GAME IS OVER");
        gameDone.setFont(Font.font("Arial", 58));
        Text winner = new Text("");
        Text loser = new Text("");
        winner.setFont(Font.font("Arial", 28));
        loser.setFont(Font.font("Arial", 28));
        layout.setAlignment(Pos.CENTER);

        // Displays which player won or whether players tied
        if (game.getWinner()==1) {
            winner.setText("Player 1 won with a score of "+ game.getPlayer1Score());
            loser.setText("Player 2 is a loser with a score of "+game.getPlayer2Score());
        }
        else if (game.getWinner()==2) {
            winner.setText("Player 2 won with a score of "+ game.getPlayer2Score());
            loser.setText("Player 1 is a loser with a score of "+game.getPlayer1Score());
        }
        else {
            winner.setText("Player 1 and Player 2 Tied!");
            loser.setText("The score was "+game.getPlayer1Score());
        }

        // Display
        layout.getChildren().addAll(gameDone, winner, loser);
        finale.getChildren().addAll(layout);
        Scene ending = new Scene(finale,640,480);
        estage.setScene(ending);
        estage.show();
    }

}