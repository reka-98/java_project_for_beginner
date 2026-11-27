import java.util.Random;
import java.util.Scanner;

public class GuessNumber {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        int min;
        int max;
        int rand_num;
        int guess;
        int attempt = 0;
        System.out.print("Enter the min number:  ");
        min = sc.nextInt();
        System.out.print("Enter the max number: ");
        max = sc.nextInt();

        rand_num = r.nextInt(min,max); // 0 - infinite +

        System.out.println("you have 15 chance to guess");
        System.out.print("Guess the number: ");
        int a = 1;
        int xp = 1;
        do {
            guess = sc.nextInt();
            attempt++;
            if (guess == rand_num) {
                System.out.println("Winner !!");
                System.out.printf("you have %d attempt\\s", attempt);
                break;
            } else if (xp < 15) {
                if (guess < rand_num) {
                    System.out.println("Higher");
                } else {
                    System.out.println("Lower");

                }
            }
            xp++;         // 16
            if (xp < 16) {
                a++;
            } else {  // 15
                System.out.println("Wrong !");
                System.out.println("the correct answer was: " + rand_num);
                System.out.println("your XP was ened please get subscription to more XP ");
                break;
            }
            System.out.print("Guess " + a + ": ");

        }while(guess != rand_num);






    }
}
