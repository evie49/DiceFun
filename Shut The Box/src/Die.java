/** 
* Represents a die object
* @author E. Yeung
**/ 

public class Die {

    private int value;

    Die() {
        value = 2;
    }

    /**
    * Generates a number between 1 and 6 inclusive 
    * @return int representing the number rolled
    **/
    public int roll(){
        value = (int)(Math.random()*6+1);
        return value;
    }
}