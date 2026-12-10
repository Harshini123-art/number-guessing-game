import java.util.Scanner;
import java.util.Random;

class GuessGame {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        int number = r.nextInt(51);
        String choice;

        System.out.println("Welcome to Number Guessing Game!");
        System.out.println("Computer has selected a number between 0 and 50.");
        System.out.println("Guess the number using the clues.");
        System.out.println("Type DROP to reveal the number.");

        while (true) {

            System.out.print("Enter your guess or DROP: ");
            choice = sc.next();

            if (choice.equalsIgnoreCase("DROP")) {
                System.out.println("Computer's number is: " + number);
                break;
            }

            int guess = Integer.parseInt(choice);

            if (guess < number) {
                System.out.println("The number is ABOVE your guess!");
            }
            else if (guess > number) {
                System.out.println("The number is BELOW your guess!");
            }
            else {
                System.out.println("Correct! You found the number!");
                break;
            }
        }

        sc.close();
    }
}