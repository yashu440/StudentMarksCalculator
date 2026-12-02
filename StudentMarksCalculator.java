
import java.util.Scanner;

public class StudentMarksCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== STUDENT MARKS CALCULATOR =====");

        // Student Details
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Student Age: ");
        int age = sc.nextInt();

        // Array to store 5 subject marks
        int[] marks = new int[5];

        String[] subjects = {
            "Java", "Python", "DBMS", "Maths", "English"
        };

        int total = 0;
        boolean pass = true;

        // Get subject marks
        System.out.println("\nEnter Subject Marks:");

        for (int i = 0; i < marks.length; i++) {

            System.out.print(subjects[i] + ": ");
            marks[i] = sc.nextInt();

            if (marks[i] < 0 || marks[i] > 100) {
                System.out.println("Invalid Marks! Enter 0-100.");
                i--;
                continue;
            }

            total = total + marks[i];

            if (marks[i] < 35) {
                pass = false;
            }
        }

        // Calculate Average
        double average = total / 5.0;

        // Display Student Report
        System.out.println("\n===== STUDENT REPORT =====");

        System.out.println("Student Name: " + name);
        System.out.println("Student Age: " + age);

        System.out.println("\nSubject-wise Marks:");

        for (int i = 0; i < marks.length; i++) {
            System.out.println(subjects[i] + ": " + marks[i]);
        }

        System.out.println("\nTotal Marks: " + total);
        System.out.println("Average: " + average);

        // Grade Calculation
        if (!pass) {
            System.out.println("Result: FAIL");
            System.out.println("Grade: F");
        }
        else if (average >= 90) {
            System.out.println("Result: PASS");
            System.out.println("Grade: A+");
        }
        else if (average >= 80) {
            System.out.println("Result: PASS");
            System.out.println("Grade: A");
        }
        else if (average >= 70) {
            System.out.println("Result: PASS");
            System.out.println("Grade: B");
        }
        else if (average >= 60) {
            System.out.println("Result: PASS");
            System.out.println("Grade: C");
        }
        else if (average >= 35) {
            System.out.println("Result: PASS");
            System.out.println("Grade: D");
        }

        System.out.println("\n===== THANK YOU =====");

        sc.close();
    }
}
