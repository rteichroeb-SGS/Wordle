//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {
    //create variable here, why? to access outside of method
    public static String answer;
    public static String guess1;
    public static String guess2;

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
        guess1 = "...";
        System.out.println("guess1 variable is storing: " + guess1);
        guess2 = "...";
        System.out.println("guess2 variable is storing: " + guess2);
        }


    private static void AskGuess() {
        System.out.println("Now the 2nd player will put in a guess");
        Scanner input = new Scanner(System.in);
        guess1 = input.nextLine();
        System.out.println("guess1 is storing: " + guess1);
        guess2 = input.nextLine();
        System.out.println("guess2 is storing: " + guess2);
        }
}