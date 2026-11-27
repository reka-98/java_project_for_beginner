import java.util.Scanner;
public class StudentManagement {
    static String[] students = new String[30];
    static int numStudents = 0;
    static int[] serial = new int[30];
    static int[][] marks = new int[300][300];
    static String[] subjects = {"Calculus", "Physics", "chemistry", "biology", "English", "Kurdish", "Arabic"};
    static int s = 0;

    public static void main(String[] args) {
        byte option;
        boolean exit = true;
        while(exit) {
            System.out.println("===================");
            System.out.println("Student management ");
            System.out.println("===================");
            System.out.println("1.Add student");
            System.out.println("2.Show all students");
            System.out.println("3.Search for student with ID");
            System.out.println("4.Exit");
            System.out.println("===================");
            System.out.print("Choose an option: ");
            option = new Scanner(System.in).nextByte();

            switch(option) {
                case 1 -> addStudent();
                case 2 -> showStudent();
                case 3 -> searchStudent();
                case 4 -> exit = exit();
            }
        }
        System.out.println("Thanks, have a good day !!");
    }
    static void showStudent(){

        for(int j = 0; j<numStudents;j++){
            System.out.print(students[j] + " \n" + serial[j] + " \n");
            for(int k = 0; k<subjects.length; k++) {
                System.out.print( subjects[k] + " " + marks[j][k] + "\n");
            }

        }
    }
    static void addStudent(){
        System.out.println("Enter the number of student: ");
        int numStudent = new Scanner(System.in).nextByte();
        numStudent += s;

        for(s = s; s<numStudent; s++){
            System.out.printf("Enter student " + (s+1) + ": ");
            students[s] = new Scanner(System.in).nextLine();
            System.out.println("Enter the serial number: ");
            serial[s] = new Scanner(System.in).nextInt();
            numStudents++;


            for(int t = 0; t <subjects.length; t++){
                System.out.print("Enter the marks of " + subjects[t] + ": ");
                marks[s][t] = new Scanner(System.in).nextInt();

            }
        }
        System.out.println("===================");
        System.out.println("the student/s added successfully !");

    }
    static boolean exit(){
        return false;
    }
    static void searchStudent(){
        boolean exist = false;
        System.out.println("Enter the serial of student: ");
        int _s = new Scanner(System.in).nextInt();
        for(int i = 0; i<serial.length;i++){
            if(_s == serial[i]){
                System.out.println("the student found: "+ students[i] + " " + serial[i] );
                exist = true;
            }
        }
        if(!exist){
            System.out.println("the student not found !");
        }
    }
}