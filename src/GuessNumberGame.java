import java.util.Random;
import java.util.Scanner;

 public class GuessNumberGame {
     public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         Random ran = new Random();
         boolean playAgain = true;
         while (playAgain) {
             System.out.println("\n======== GUESS THE NUMBER GAME ========");
             System.out.println("1.Easy");
             System.out.println("2.Medium");
             System.out.println("3.Hard");
             System.out.println("Choose your difficulty: ");
             int choice = sc.nextInt();
             int maxNumber;
             int maxAttempts;
             if (choice == 1) {
                 maxNumber = 50;
                 maxAttempts = 10;
             }
             else if (choice == 2) {
                 maxNumber = 100;
                 maxAttempts = 5;
             }
             else if (choice == 3) {
                 maxNumber = 200;
                 maxAttempts = 3;
             }
             else
             {
                 System.out.println("Wrong choice. Try again.");
                 continue;
             }
             int numberToGuess = ran.nextInt(maxNumber) + 1;
             int attempts = 0;
             boolean guessed = false;
             System.out.println("\n I have selected a number between 1 and " + maxNumber);
             System.out.println("You have " + maxAttempts + " attempts to guess.");
             while(attempts < maxAttempts) {
                 System.out.println("Enter your guess:");
                 int guess = sc.nextInt();
                 attempts++;
                 if (guess == numberToGuess) {
                     int score = (maxAttempts - attempts + 1) * 10;
                     System.out.println("\n Congratulations!");
                     System.out.println("You guessed the correct number!");
                     System.out.println("Number: " + numberToGuess);
                     System.out.println("Attempts used: " + attempts);
                     System.out.println("Your score: " + score);
                     guessed = true;
                     break;
                 }
                 else if (guess < numberToGuess) {
                     System.out.println("Too low!");
                 }
                 else if (guess > numberToGuess) {
                     System.out.println("Too high!");
                 }
                 System.out.println("Attempts remaining: " + (maxAttempts - attempts));
             }
             if (!guessed) {
                 System.out.println("\n Game Over!");
                 System.out.println("The correct number was: " + numberToGuess);
             }
             System.out.println("\n Do you want to play again? (yes/no):");
             String answer = sc.next();
             if (answer.equalsIgnoreCase("yes")) {
                 playAgain = false;
             }
         }
         System.out.println("\n Thanks for playing!");
         sc.close();
     }
}
