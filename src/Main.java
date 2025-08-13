//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {
    //create variable here, why? to access outside of method
    public static String answer;
    public static String[] guess;

    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        SetupGame();
        AskGuess();
    }

    private static void SetupGame() {
        Scanner input = new Scanner(System.in);
        System.out.println("Type in a 5 letter word for the answer");
        answer = input.nextLine();
        System.out.println("answer variable is storing: " + answer);
        guess = new String[3];
        guess[0] = "test1";
        System.out.println("guess array variable position 1 is storing: " + guess[0]);
        guess[1] = "test2";
        System.out.println("guess array variable position 2 is storing: " + guess[1]);
        guess[2] = "test3";
        System.out.println("guess array variable position 3 is storing: " + guess[2]);
        }


    private static void AskGuess() {
        System.out.println("Now the 2nd player will put in a guess");
        Scanner input = new Scanner(System.in);
        guess[0] = input.nextLine();
        System.out.println("guess array variable position 1 " + guess[0]);
        System.out.println("Now the 2nd player will put in a guess");
        guess[1] = input.nextLine();
        System.out.println("guess array variable position 2: " + guess[1]);
        System.out.println("Now the 2nd player will put in a guess");
        guess[2] = input.nextLine();
        System.out.println("guess array variable position 3: " + guess[2]);
        }
}