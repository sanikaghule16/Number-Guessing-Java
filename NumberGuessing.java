import java.util.Scanner;
import java.util.Random;

public class GuessNumber {
    public static void main(String[] args) {

        Random rand = new Random();
        int number = rand.nextInt(100) + 1;

        Scanner sc = new Scanner(System.in);
        int guess;

        do {
            System.out.print("Guess a number (1-100): ");
            guess = sc.nextInt();

            if(guess > number){
                System.out.println("Too high!");
            } else if(guess < number){
                System.out.println("Too low!");
            } else {
                System.out.println("Correct number!");
            }

        } while(guess != number);

    }
}
