import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class slotMachine {
    static int payout;
    static int balance = 100;
    static Scanner sc = new Scanner(System.in);
    static String[] show = new String[3];
    public static void main(String[] args) {


        boolean exit = true;
        while (exit) {
            System.out.println("********************************");
            System.out.println("  welcome to Java Slot Machine  ");
            System.out.println("the symbols are 🍒 🍉 🍋 🔔 ⭐ ");
            System.out.println("********************************");
            System.out.println("your balance is: " + balance);
            Deposit();
            Display();
            if (Spin(payout) > payout) {
                balance += Spin(payout);
                System.out.println("you win $" + Spin(payout));
            } else if (Spin(payout) == 0) {
                System.out.println("you loosed " + payout);
            } else {
                System.out.println("same money " + Spin(payout));
            }
            System.out.println("do you want to play again ? (Y/N)");
            String option = new Scanner(System.in).nextLine();
            if (option.equalsIgnoreCase("no")) {
                System.out.println("your current balance is: $" + balance);
                exit = false;
            }
        }
    }
    static void Deposit() {
        while (true) {
            System.out.print("Enter the money to payout: ");
            payout = new Scanner(System.in).nextInt();
            if (payout > balance) {
                System.out.println("NEED MORE MONEY TO PAYOUT !!");

            } else if (payout <= 0) {
                System.out.println("CAN WRITE MINUS OR ZERO !!");

            } else {
                balance = balance - payout;
                break;
            }
        }
    }
    static void Display(){
        String[] Symbols = {"🍒", "🍉", "🍋", "🔔", "⭐"};
        Random random = new Random();
        for (int i = 0; i < show.length; i++) {
            show[i] = Symbols[random.nextInt(Symbols.length)];
        }
        System.out.println("**************");
        System.out.println(Arrays.toString(show));
        System.out.println("**************");
    }
    static int Spin(int bet) {
        if (show[0].equals(show[1]) && show[0].equals(show[2])) {

            return switch (show[1]) {
                case "🍒" -> bet * 3;
                case "🍉" -> bet * 4;
                case "🍋" -> bet * 5;
                case "🔔" -> bet * 10;
                case "⭐" -> bet * 20;
                default -> 0;
            };
        } else if (show[0].equals(show[1]) || show[1].equals(show[2])) {
            return switch (show[1]) {
                case "🍒" -> bet;
                case "🍉" -> bet * 2;
                case "🍋" -> bet * 3;
                case "🔔" -> bet * 4;
                case "⭐" -> bet * 5;
                default -> 0;
            };
        } else {
            return bet *= 0;
        }

    }
}