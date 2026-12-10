import java.util.Arrays;
import java.util.ArrayList;

/** 
* ShutBox Game program
* @author E. Yeung
**/ 
public class Game {

    private int player1score;
    private int player2score;
    private Tile[] tiles;
    private int currentRound;
    private int currentPlayer;
    private boolean done;
    
    Game() {
        player1score = 0;
        player2score = 0;
        tiles = new Tile[9];
        currentRound = 1;
        currentPlayer = 1;
        done = false;
        populateTiles();
    }

    /**
    * Determines the winner of the game overall
    * @return an int representing the player's number or 0 if there was a tie
    **/
    public int getWinner() {
        if (player1score > player2score) {
            return 1;
        } 
        else if (player2score > player1score) {
            return 2;
        }
        return 0;
    }

    /**
    * Switches the designated current player at the end of a turn
    * Updates player's score
    * Resets tiles to active and unclicked states
    * @return the player's score
    **/
    public int switchPlayer() {
        if (currentPlayer == 1) {
            player1score += sumScore();
            populateTiles();
            currentPlayer = 2; 
            return player1score;
        }
        else {
            player2score += sumScore();
            currentRound += 1;
            populateTiles();
            currentPlayer = 1;
            return player2score;
        }
    }

    /**
    * Checks activity status of tiles 7, 8, and 9
    * Determines whether one die should be rolled based
    * @return is a boolean representing whether one die should be rolled instead of two
    **/
    public boolean rollOne() {
        if (!tiles[6].getActiveStat() && !tiles[7].getActiveStat() && !tiles[8].getActiveStat()) {
            return true;
        }
        return false;
    }

    /**
    * Finds tiles that have been deactivated to disable corresponding buttons in the GUIDriver
    * @return ArrayList<Integer> contains the value of deactivated tiles
    **/
    public ArrayList<Integer> lockTiles() {
        ArrayList<Integer> btnRef = new ArrayList<>();
        for (Tile tile : tiles) {
            if (tile.getClicked()) {
                tile.setActivity(false);
                btnRef.add(tile.getValue());
            }
        }
        return btnRef;
    }

    /**
    * Checks user input is valid 
    * @param diceVal takes rolled value of the dice
    * @return true if the input is valid
    **/
    public boolean isValidInput(int diceVal) {
        int sum = 0;
        int numClick = 0;
        for (Tile tile : tiles) {
            if (tile.getActiveStat() && tile.getClicked()) {
                sum += tile.getValue();
                numClick += 1;
            }
        }
        if (numClick <= 2 && numClick > 0 && sum == diceVal){
            return true;
        }
        return false;
    }

    /**
    * Changes the status of a tile 
    * @param takes the index of the tile in Tiles[] to be clicked/unclicked
    * @return void
    **/
    public void flipTile(int index) {
        tiles[index].clickClicked();
    }

    /**
    * Provides the current player
    * @return int representing the current player (1 or 2)
    **/
    public int getCurrentPlayer(){
        return currentPlayer;
    }
    
    /**
    * Provides the game status (whether it is in play or done)
    * @return done
    **/
    public boolean getStatus() {
        return done;
    }

    /**
    * Provides the number of rounds that have been played
    * @return currentRound
    **/
    public int getCurrentRound() {
        return currentRound;
    }
    
    /**
    * Provides the score of Player 1
    * @return player1score
    **/
    public int getPlayer1Score() {
        return player1score;
    }

    /**
    * Provides the score of Player 2
    * @return player2score
    **/
    public int getPlayer2Score() {
        return player2score;
    }

    /**
    * Populates the the tiles array with Tile objects
    * Called in the Game() constructor 
    **/
    private void populateTiles() {
        for (int i = 0; i < 9; i++) {
            tiles[i] = new Tile(i+1);
        }
    }

    /**
    * Sums up the tiles with an active status at the end of a player's turn
    * @return an int of the sum of the values of all active tiles 
    **/
    private int sumScore() {
        int sum = 0;
        for (Tile tile : tiles) {
            if (tile.getActiveStat()) {
                sum += tile.getValue();
            }
        }
        return sum;
    }
}