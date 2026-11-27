import java.util.Random;
import java.util.Scanner;

public class ComputerGuess {
    public static void main(String[] args) {
        // random

        // computerGuess

        // check for true answer
        //  ask for the number
        //  if myNum is high/low -> origin = computerGuess || bound = computerGuess
        //  ask for the number
        //  if myNum is high/low -> origin = computerGuess || bound = computerGuess
        //  .
        //  .
        //  .
        // print winner

        Random random = new Random();
        int myNum = 80;
        int computerGuess = random.nextInt(1, 101);
        int origin = 1;
        int bound = 101;
        boolean surround = true;
        System.out.println("Your number is " + myNum);
        do {
            System.out.print("is your number " + computerGuess + " ? :");

            String input1 = new Scanner(System.in).nextLine();

            if (input1.equalsIgnoreCase("yes")) {
                System.out.println("WINNER !!");
                surround = false;
            } else {
                System.out.println("is your number greater than " + computerGuess + " ?");
                String input2 = new Scanner(System.in).nextLine();
                if (input2.equalsIgnoreCase("yes")) {
                    origin = computerGuess;
                    computerGuess = random.nextInt(origin+1, bound);
                } else {
                    bound = computerGuess;
                    computerGuess = random.nextInt(origin, bound);
                }
            }
        } while(surround);
    }
}
