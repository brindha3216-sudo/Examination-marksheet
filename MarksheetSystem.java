
import java.util.Scanner;

public class MarksheetSystem {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        String name, regno;
        int tamil, english, maths, science, social;
        int total;
        double average;
        String result;
        char grade;

        System.out.println("===== STUDENT MARKSHEET =====");

        System.out.print("Enter Student Name : ");
        name = sc.nextLine();

        System.out.print("Enter Register Number : ");
        regno = sc.nextLine();

        System.out.println("\nEnter Subject Marks");

        System.out.print("Tamil : ");
        tamil = sc.nextInt();

        System.out.print("English : ");
        english = sc.nextInt();

        System.out.print("Mathematics : ");
        maths = sc.nextInt();

        System.out.print("Science : ");
        science = sc.nextInt();

        System.out.print("Social Science : ");
        social = sc.nextInt();

        total = tamil + english + maths + science + social;

        average = total / 5.0;

        if (tamil >= 35 && english >= 35 && maths >= 35
                && science >= 35 && social >= 35) {

            result = "PASS";

        } else {

            result = "FAIL";
        }

        if (average >= 90) {
            grade = 'A';
        } else if (average >= 75) {
            grade = 'B';
        } else if (average >= 60) {
            grade = 'C';
        } else if (average >= 50) {
            grade = 'D';
        } else {
            grade = 'F';
        }

        System.out.println("\n===== MARKSHEET =====");

        System.out.println("Student Name : " + name);
        System.out.println("Register No : " + regno);

        System.out.println("\nSubject Marks");

        System.out.println("Tamil : " + tamil);
        System.out.println("English : " + english);
        System.out.println("Mathematics : " + maths);
        System.out.println("Science : " + science);
        System.out.println("Social : " + social);

        System.out.println("\nTotal : " + total);
        System.out.println("Average : " + average);
        System.out.println("Grade : " + grade);
        System.out.println("Result : " + result);

        System.out.println("\n===== END OF MARKSHEET =====");
    }
}
