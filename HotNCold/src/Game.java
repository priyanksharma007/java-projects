import java.util.*;

public class Game {

    private static int getRandomNumber() {
        return new Random().nextInt(100) + 1;
    }


    private static String giveHint(int secretNumber, int userGuess) {
        if (secretNumber == userGuess) {
            return "Right";
        } else if (Math.abs(secretNumber - userGuess) <= 10) {
            return "Hot";
        } else {
            return "Cold";
        }
    }

    public static void runGuess() {
        int secretNumber = getRandomNumber();
        int userGuess;
        String hint;

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Enter a number between 1 and 100: ");
            userGuess = scanner.nextInt();
            hint = giveHint(secretNumber, userGuess);

            if (hint.equals("Right")) {
                System.out.println("You guessed it right!!!");
                break;
            } else {
                System.out.println(hint);
            }
        }
    }


    public static void main(String[] args) {
        runGuess();
    }
}