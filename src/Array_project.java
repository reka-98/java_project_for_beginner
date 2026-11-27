import java.util.Scanner;
import java.util.Arrays;
public class Array_project {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args){
        String[] foods;
        foods = new String[]{"pizza", "taco", "hamburger", "hotdog"};
        String[] copyfoods = Arrays.copyOf(foods, 4);
        String New_food;
        String[] new_foods = new String[4];


        for(int i = 0; i<foods.length; i++){
            System.out.print("Write another food: ");
            New_food = sc.nextLine();
            foods[i] = New_food;
            new_foods[i] = foods[i];
        }

        System.out.println("******************");
        System.out.println("the previous of foods");
        for(String food : copyfoods){
            System.out.println(food);
        }
        System.out.println("******************");
        System.out.println("the override foods ->");
        for(String food : foods){
            System.out.println(food);
        }

        System.out.println("******************");
        System.out.println("the new_foods ->");
        for(String food : new_foods){
            System.out.println(food);
        }
    }
}
