import java.util.Scanner;

public class BankSystem {

    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {

        double balance = 0;
        boolean exit = true;
        byte choise;
        login();
        System.out.println("======================");
        while(exit){

            System.out.println("1. Show my balance");
            System.out.println("2. Deposit");
            System.out.println("3. withdraw");
            System.out.println("4. Exit");
            System.out.println("======================");
            System.out.print("Enter your choise: ");
            choise = sc.nextByte();

            switch(choise){
                case 1 : display(balance);
                    break;
                case 2 : balance += deposit(balance);
                    break;
                case 3 : balance -= withdraw(balance);
                    break;
                case 4 : exit = false;
                    break;
                default :
                    System.out.println("Invalid choise");
            }

        }
        System.out.println("thank you for choosing us ");

    }
    static void display(double balance){
        System.out.printf("Your balance is: $%.2f\n", balance);
        System.out.println("======================");
    }
    static double deposit(double money ){
        double amount;
        System.out.print("Enter your amount: ");
        amount = sc.nextDouble();
        if(amount <= 0){
            System.out.println("you can't add minus or zero");
            return 0;
        }
        amount += money;
        System.out.printf("you added $%.2f \n", amount);
        System.out.println("======================");
        return amount;
    }
    static double withdraw(double balance){
        double amount;
        System.out.print("Enter you amount: ");
        amount = sc.nextDouble();

        if(amount > balance){
            System.out.println("you don't have enough money !");
            return 0;
        }else if(amount <= 0 ){
            System.out.println("you can't take minus or zero amount ");
        }
        balance = balance - amount;
        System.out.printf("you just take $%.2f \n", amount);
        System.out.println("======================");
        return amount;
    }
    static void login(){
        while(true) {
            System.out.print("Enter your registered name: ");
            String name = sc.nextLine();

            System.out.print("Enter your password: ");
            int password = sc.nextInt();
            sc.nextLine();

            if (name.equals("rekan12") && password == 801906) {
                System.out.println("WELCOME TO THE BANK !");
                break;
            } else {
                System.out.println("Wrong password or name ! please try again:");

            }
        }
    }
}