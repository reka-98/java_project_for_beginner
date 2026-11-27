import java.util.Random;
import java.util.Scanner;

public class dice {
    static int roll;
    static Scanner sc = new Scanner(System.in);
    public static void main(){
        Random random = new Random();
        int total = 0;
        int dice;
        int a = Roll();
        for(int i = 0;i<a; i++) {
            dice = random.nextInt(1, 7);
            display(dice);
            total += dice;
        }
        System.out.printf("you have %d point", total);

    }
    static int Roll(){
        int roll;
        System.out.print("Enter a roll: ");
        roll = sc.nextInt();
        if(roll <= 0){
            System.out.println("the roll must be greater than 0 !");
            return 0;
        }else{
            return roll;
        }
    }
    static void display(int dice){
        String dice1 = """
                 _______
                |       |
                |   ●   |
                |       |
                 -------
                """;
        String dice2 = """
                 _______
                |       |
                | ●   ● |
                |       |
                 -------
                 """;
        String dice3 = """
                 _______
                | ●     |
                |   ●   |
                |     ● |
                 -------
                """;
        String dice4 = """
                 _______
                | ●   ● |
                |       |
                | ●   ● |
                 -------
                """;
        String dice5 = """
                 _______
                | ●   ● |
                |   ●   |
                | ●   ● |
                 -------
                """;
        String dice6 = """
                 _______
                | ●   ● |
                | ●   ● |
                | ●   ● |
                 -------
                """;
        switch(dice){
            case 1 -> System.out.println(dice1);
            case 2 -> System.out.println(dice2);
            case 3 -> System.out.println(dice3);
            case 4 -> System.out.println(dice4);
            case 5 -> System.out.println(dice5);
            case 6 -> System.out.println(dice6);
        }
    }
}