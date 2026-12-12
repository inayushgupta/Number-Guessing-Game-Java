package Types;

public class Settings {

    final private int low;
    final private int high;
    final private int MaxInputTries;
    final private int MaxUserGuesses;

    public Settings(int low, int high, int tries, int usertries) {
        this.low = low;
        this.high = high;
        this.MaxInputTries = tries;
        this.MaxUserGuesses = usertries;
    }
    
    public int getLow() {
        return this.low;
    }

    public int getHigh() {
        return high;
    }

    public int getInputtries() {
        return MaxInputTries;
    }

    public int getUsertries() {
        return MaxUserGuesses;
    }
}
