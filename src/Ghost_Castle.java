import java.util.Random;
import java.util.Scanner;

public class Ghost_Castle {
    static int a = 0;
    static int b = 0;
    static int c;
    static int d;
    static int e;
    static int f;
    static boolean isFound = false;
    static String move;
    static Random random = new Random();

    public static void main(String[] args) {
        do {
            e = random.nextInt(0, 5);
            f = random.nextInt(0, 5);
        } while (e == 4 && f == 4 || e == 0 && f == 0);
        do {
            c = random.nextInt(0, 5);
            d = random.nextInt(0, 5);
        } while (c == 4 && d == 4 || c == 0 && d == 0 || c == e && d == f);
        System.out.println("**********************************");
        System.out.println("Welcome to ===Ghost Castle===");
        System.out.println("you should get the key and escape");
        System.out.println("use your keyboard to move (w,d,s,a)");
        System.out.println("**********************************");
        String[][] map = {{"p", ".", ".", ".", "."},
                {".", ".", ".", ".", "."},
                {".", ".", "g", ".", "."},
                {".", ".", ".", "k", "."},
                {".", ".", ".", ".", "d"}};
        for (String[] row : map) {
            for (String ele : row) {
                System.out.print(ele + " ");
            }
            System.out.println();
        }
        System.out.println("**********************************");
        map();
        while (true) {
            warningMessage();
            System.out.print("Enter your movement: ");
            move = new Scanner(System.in).nextLine().toLowerCase();
            movement();
            if (checkout()) {
                continue;
            }   // monitor of player !!
            if (a == c && b == d) {
                System.out.println("Oh NOOOO ");
                System.out.println("YOU'RE DIED");
                return;
            }  // if ghost catch you the program will dead !!
            if (a == 4 & b == 4) {
                if (isFound) {
                    System.out.println("WELL DONE, YOU ESCAPED !!");
                    return;
                } else {
                    System.out.println("you don't have the key, find it !!");
                }
            }   // check for winning
            map();
            if (a == e & b == f) {
                isFound = true;
                System.out.println("you got the key ,go to the door");
            } // finding key
        }
    }
    static void map() {
        String[][] map = new String[5][5];
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[i].length; j++) {
                map[i][j] = ".";
            }
        }
        map[a][b] = "p";
        map[4][4] = "d";

        for (String[] row : map) {
            for (String ele : row) {
                System.out.print(ele + " ");
            }
            System.out.println();
        }
    }
    static void movement() {
        switch (move) {
            case "w" -> --a;
            case "d" -> ++b;
            case "s" -> ++a;
            case "a" -> --b;
            default -> System.out.println("you didn't move");
        }

        String[] optionGhost = {"w", "s", "d", "a"};
        int ghost;

        do {
            ghost = random.nextInt(optionGhost.length);
        } while (c == 4 && d == 3 && ghost == 2 || c == 3 && d == 4 && ghost == 1 ||
                c == 4 && ghost == 1 || c == 0 && ghost == 0 || d == 4 && ghost == 2 || d == 0 && ghost == 3);

        switch (ghost) {
            case 0 -> --c;
            case 2 -> ++d;
            case 1 -> ++c;
            case 3 -> --d;
            default -> System.out.println("not valid");
        }

    }
    static boolean checkout() {
        if (a < 0) {
            System.out.println("you can't go outside");
            ++a;
            return true;
        } else if (a > 4) {
            System.out.println("you can't go outside");
            --a;
            return true;
        } else if (b < 0) {
            System.out.println("you can't go outside");
            ++b;
            return true;
        } else if (b > 4) {
            System.out.println("you can't go outside");
            --b;
            return true;
        }
        return false;
    }
    static void warningMessage() {
        if ((d == b + 2 || d == b + 1 || b == d + 2 || b == d + 1) && a == c ||
                (a == c + 2 || a == c + 1 || c == a + 2 || c == a + 1) && b == d ||
                (c - a == 1 && (d - b == -1 || d - b == 1) || a - c == 1 && (b - d == -1) || b - d == 1)) {
            System.out.println("==== you are cold, the ghost is near !! ====");
        }
    }
}