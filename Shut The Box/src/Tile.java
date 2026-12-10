/** 
* Represents tile objects in the game
* @author E. Yeung
**/

public class Tile {

    private boolean active;
    private boolean clicked;
    private int value;

    Tile(int value) {
        active = true;
        clicked = false; 
        this.value = value; 
    }

    /**
    * Flips the clicked status of the tile
    * @return void
    **/
    public void clickClicked() {
        if (active) {
            clicked = !clicked;
        }
    }

    /**
    * Provides the value of the tile
    * @return an int representing the value of the tile
    **/
    public int getValue() {
        return value;
    }

    /**
    * Provides the activity status of the tile
    * @return a boolean representing activity status
    **/
    public boolean getActiveStat() {
        return active;
    }

    /**
    * Provides the state of a tile (clicked or unclicked)
    * @return a boolean tile state
    **/
    public boolean getClicked() {
        return clicked;
    }

    /**
    * Sets activity status to a user specified state
    * @param takes a boolean representing activity state 
    * @return void
    **/
    public void setActivity(boolean status) {
        active = status;
    }

    /**
    * Return the value of the tile as a String
    * @return String
    **/
    @Override
    public String toString() {
        return value + "";
    }

}