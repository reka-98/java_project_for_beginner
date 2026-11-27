import java.util.Scanner;
import java.util.Random;
public class JavaGame {
    static Random random = new Random();
    public static void main(String[] args) {
        boolean like;
        do {
            like = false;
            String[] setup = {"Rock", "Paper", "Scissors"};
            String input;
            while (true) {
                System.out.println("Choose one (Rock,Paper,Scissors)");
                input = new Scanner(System.in).nextLine();

                if (!input.equalsIgnoreCase(setup[0]) && !input.equalsIgnoreCase(setup[1]) &&
                        !input.equalsIgnoreCase(setup[2])) {
                    System.out.println("Invalid choise");

                } else {
                    break;
                }
            }
            String computer = setup[random.nextInt(0, 3)];
            System.out.println("computer: " + computer);

            if (computer.equalsIgnoreCase(input)) {
                System.out.println("Both are winner !!");
            } else if (input.equalsIgnoreCase("paper") && computer.equalsIgnoreCase("rock") ||
                    input.equalsIgnoreCase("rock") && computer.equalsIgnoreCase("scissors") ||
                    input.equalsIgnoreCase("scissors") && computer.equalsIgnoreCase("paper")) {
                System.out.println("User is winner !!");
            } else {
                System.out.println("The computer is winner !!");
            }
            System.out.println("do you want to play again ? (Y/N)");
            String choise = new Scanner(System.in).nextLine();
            if (choise.equalsIgnoreCase("yes")) {
                like = true;
            }

        } while (like);
    }}