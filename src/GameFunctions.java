import java.util.InputMismatchException;
import java.util.Scanner;

public class GameFunctions {

    Integer low;
    Integer high;
    Integer inputtries;
    Integer usertries;
    Scanner input;

    public GameFunctions(Integer low, Integer high, Integer tries, Integer usertries, Scanner input) {
        this.low = low;
        this.high = high;
        this.inputtries = tries;
        this.usertries = usertries;
        this.input = input;
    }

    public int guess() {
        double random = Math.random();
        double rangecompress = (double) low + (random * (double) high + 1);
        return (int) rangecompress;
    }

    Integer takeinput() throws MaximumTriesReached {

        Integer number = null;
        int done = 0;

        while (true) {
            try {
                number = input.nextInt();
            } catch (InputMismatchException e) {

                if (inputtries == done) {
                    System.out.println("Tries Exhausted! Quitting");
                    throw new MaximumTriesReached("Tries Reached");
                }
                System.out.printf("Wrong Input Format! Tires Left: %d", inputtries - done);
                continue;
            }
            return number;
        }
    }

    public int evaluate(int userguess, int realguess) {
        if ((userguess < this.low) || (userguess > this.high)) {
            return 2;
        }

        if (userguess > realguess) {
            return 1;
        } else if (userguess < realguess) {
            return -1;
        } else {
            return 0;
        }
    }

    public boolean playgame(int guess) {

        boolean result = false;
        Integer userguess = null;

        for (int i = 0; i < usertries; i++) {
            System.out.print("Guess the number:");

            try {
                userguess = takeinput();
            } catch (MaximumTriesReached e) {
                System.out.println(e.toString());
                System.exit(1);
            }

            // evalatute (-1, 0, 1)
            // -1 means the guess is low
            // 0 means equal
            // 1 means high
            // guess is not in range
            int evaluation = evaluate(userguess, guess);

            switch (evaluation) {
                case -1:
                    System.out.println("Guess too low!");
                    break;
                case 0:
                    System.out.println("you won!");
                    return true;
                case 1:
                    System.out.println("guess too high!");
                    break;
                case 2:
                    System.out.println("not in range!");
                    break;
            }

        }

        return result;
    }


    public void showresult(boolean result, int win, int lose) {
        System.out.println("-------------------");
        if (result) {
            System.out.println("you won!");
        } else {
            System.out.println("you lose!");
        }

        System.out.printf("WIN: %d | LOSE: %d", win, lose);

        System.out.println("-------------------");
    }

    public boolean shouldcontinue() {
        String decision = input.next();
        if (decision.contains("yes")) {
            return true;
        }
        return false;
    }
}

