
// number will be between 1 to 100 included
// guess a number at the start of program
// give user 5 tries
// at each try tell the user if he is higher or lower
// if user cannot guess it
// end the program
// if the user wins
// sending him winning notice


import java.util.Scanner;

public class Game {
    Scanner input = new Scanner(System.in);
    ProcessSettings processSettings = new ProcessSettings("nameoffile");
    Settings settings = processSettings.returnValues();

    GameFunctions gamefunction = new GameFunctions(
            settings.low,
            settings.high,
            settings.inputtries,
            settings.usertries,
            input
    );

    public int gameloop() {
        int win = 0;
        int lose = 0;

        while (true) {
            int number = gamefunction.guess();
            System.out.println(number);
            boolean decision = gamefunction.playgame(number);

            System.out.printf("this is the decision");
            System.out.println(decision);

            if (decision) {
                win++;
            } else {
                lose++;
            }

            gamefunction.showresult(decision, win, lose);

            System.out.println("Should we countine? yes/type anything");
            if (!gamefunction.shouldcontinue()) {
                System.out.println("bye!");
                System.exit(0);
            };

        }

    }

    public static void main(String args[]) {
        Game game = new Game();
        game.gameloop();
    }

}
