import java.util.Scanner;
import java.util.Random;

public class Exercise2A {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        while (true) {

            int player;

            while (true) {
                System.out.print("Enter number of Players (1–11): ");

                if (scanner.hasNextInt()) {
                    player = scanner.nextInt();

                    if (player > 0 && player <= 11) {
                        break;
                    } else {
                        System.out.println(" Enter number between 1 and 11.");
                    }
                } else {
                    System.out.println(" Invalid input! Numbers only.");
                    scanner.next();
                }
            }

            int teamTotal = 0;

            for (int i = 1; i <= player; i++) {
                int totalRun = 0;
                System.out.println("\n=== Player : " + i + " ===");

                for (int j = 1; j <= 6; j++) {
                    System.out.println("\nBall : " + j);

                    int run;

                    while (true) {
                        System.out.print("Run (0–6): ");

                        if (scanner.hasNextInt()) {
                            run = scanner.nextInt();

                            if (run >= 0 && run <= 6) {
                                break;
                            } else {
                                System.out.println(" Enter number between 0 and 6.");
                            }
                        } else {
                            System.out.println(" Invalid input! Numbers only.");
                            scanner.next();
                        }
                    }

                    int com = random.nextInt(7);
                    System.out.println("Player Run : " + run);
                    System.out.println("Computer Run : " + com);

                    if (run == com) {
                        System.out.println(" OUT!");
                        break;
                    }

                    totalRun += run;
                    System.out.println("Player Total : " + totalRun);
                }

                System.out.println("Final Score of Player " + i + " : " + totalRun);
                teamTotal += totalRun;
            }

            System.out.println("\n Team Total Score : " + teamTotal);

            System.out.print("\nDo you want to play again? (yes/no): ");
            String choice = scanner.next();

            if (choice.equalsIgnoreCase("no")) {
                System.out.println("Thanks for playing!");
                break;
            } else if (!choice.equalsIgnoreCase("yes")) {
                System.out.println(" Invalid input! Exiting game.");
                break;
            }
        }

        scanner.close();
    }
}