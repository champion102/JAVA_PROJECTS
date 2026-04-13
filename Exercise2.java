import java.util.Random;
import java.util.Scanner;

public class Exercise2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        System.out.println("Let's Play With Computer Rock Paper Scissor Game.");

        while (true) {
            System.out.print("\nEnter number of rounds Like 5 : ");
            int rounds = scanner.nextInt();
            int uwin = 0;
            int cwin = 0;
            int draw = 0;
            int i = 1;
            while (i <= rounds) {
                System.out.println("\nRound " + i);
                System.out.println("1. Rock\n2. Paper\n3. Scissor");
                System.out.print("Enter your choice: ");
                int user = scanner.nextInt();
                // Input validation
                if (user < 1 || user > 3) {
                    System.out.println("Invalid choice! Try again.");
                    continue;
                }
                int com = random.nextInt(3) + 1;
                String[] choices = {"", "Rock", "Paper", "Scissor"};
                System.out.println("User: " + choices[user]);
                System.out.println("Computer: " + choices[com]);
                // Game logic
                if ((user == 1 && com == 3) || (user == 2 && com == 1) || (user == 3 && com == 2)) {
                    System.out.println("You Win!");
                    uwin++;
                } else if (user == com) {
                    System.out.println("Draw!");
                    draw++;
                } else {
                    System.out.println("Computer Wins!");
                    cwin++;
                }
                i++;
            }
            // Final result
            System.out.println("\n=== Result ===");
            System.out.println("User: " + uwin + " | Computer: " + cwin + " | Draw: " + draw);
            if (uwin > cwin) {
                System.out.println("You won the game!");
            } else if (cwin > uwin) {
                System.out.println("Computer won the game!");
            } else {
                System.out.println("Game Draw!");
            }
            //  Play again option
            System.out.print("\nDo you want to play again? (yes/no): ");
            String again = scanner.next();

            if (!again.equalsIgnoreCase("yes")) {
                System.out.println("Thanks for playing!");
                break;
            }
        }
        scanner.close();
    }
}