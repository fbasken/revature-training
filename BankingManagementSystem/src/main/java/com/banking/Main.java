
package com.banking;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int choice = 0;

        do {
            System.out.println("====================================");
            System.out.println("       BANKING MANAGEMENT SYSTEM");
            System.out.println("====================================");

            System.out.println("1. Create Customer");
            System.out.println("2. Create Bank Account");
            System.out.println("3. View Customer Details");
            System.out.println("4. Deposit Money");
            System.out.println("5. Withdraw Money");
            System.out.println("6. Check Account Balance");
            System.out.println("7. Transfer Money");
            System.out.println("8. View Transaction History");
            System.out.println("9. Exit");

            System.out.println();
            System.out.print("Enter your choice: ");
            
            try {
				choice = scanner.nextInt();
			} catch (Exception e) {
				System.out.println("Invalid input. Please enter a number between 1 and 9.");
				scanner.next(); // Clear the invalid input
				continue; // Skip to the next iteration of the loop
			}
            
            switch (choice) {

                case 1:
                    System.out.println("Create Customer selected.");
                    break;

                case 2:
                    System.out.println("Create Bank Account selected.");
                    break;

                case 3:
                    System.out.println("View Customer Details selected.");
                    break;

                case 4:
                    System.out.println("Deposit Money selected.");
                    break;

                case 5:
                    System.out.println("Withdraw Money selected.");
                    break;

                case 6:
                    System.out.println("Check Account Balance selected.");
                    break;

                case 7:
                    System.out.println("Transfer Money selected.");
                    break;

                case 8:
                    System.out.println("View Transaction History selected.");
                    break;

                case 9:
                    System.out.println("Thank you for using our Banking System!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

            System.out.println();

        } while (choice != 9);

        scanner.close();
    }
}
