
import java.util.Scanner;

public class MiniATMProject {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double balance = 10000.0;
        int correctPin = 1234;
        int enteredPin;
        int choice;

        System.out.println("===== WELCOME TO MINI ATM =====");

        // PIN Verification
        System.out.print("Enter your ATM PIN: ");
        enteredPin = sc.nextInt();

        if (enteredPin != correctPin) {
            System.out.println("Invalid PIN!");
            System.out.println("Please try again.");
            sc.close();
            return;
        }

        System.out.println("\nLogin Successful!");

        // ATM Menu
        while (true) {

            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nCurrent Balance: Rs." + balance);
                    break;

                case 2:
                    System.out.print("Enter deposit amount: Rs.");
                    double deposit = sc.nextDouble();

                    if (deposit > 0) {
                        balance = balance + deposit;
                        System.out.println("Deposit Successful!");
                        System.out.println("Updated Balance: Rs." + balance);
                    } else {
                        System.out.println("Invalid deposit amount!");
                    }
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: Rs.");
                    double withdraw = sc.nextDouble();

                    if (withdraw <= 0) {
                        System.out.println("Invalid withdrawal amount!");
                    }
                    else if (withdraw > balance) {
                        System.out.println("Insufficient Balance!");
                    }
                    else {
                        balance = balance - withdraw;
                        System.out.println("Withdrawal Successful!");
                        System.out.println("Remaining Balance: Rs." + balance);
                    }
                    break;

                case 4:
                    System.out.println("\nThank you for using Mini ATM!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please select 1 to 4.");
            }
        }
    }
}
