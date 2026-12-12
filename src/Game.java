
// number will be between 1 to 100 included
// guess a number at the start of program
// give user 5 tries
// at each try tell the user if he is higher or lower
// if user cannot guess it
// end the program
// if the user wins
// sending him winning notice


import Types.Settings;
import java.util.Scanner;

public class Game {

    Scanner inputStream;
    Settings settings;

    public Game(Scanner input, Settings settings) {
        this.inputStream = input;
        this.settings = settings;
    }

    public void startGame() {

        int win = 0;
        int lose = 0;

        GameFunctions gamefunction = new GameFunctions(
                settings.getLow(),
                settings.getHigh(),
                settings.getInputtries(),
                settings.getUsertries(),
                inputStream
        );

        while (true) {
            int number = gamefunction.guess();
            System.out.println(number);
            boolean decision = gamefunction.playgame(number);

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

        ProcessSettings processSettings = new ProcessSettings("this_is_some_file");


        Settings gameSettings = processSettings.returnValues();
        Scanner inputStream = new Scanner(System.in);


        Game game = new Game(inputStream, gameSettings);

        game.startGame();

    }

}
