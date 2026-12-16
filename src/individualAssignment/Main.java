package individualAssignment;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n==================================================");
            System.out.println("       UNIVERSITY COURSE REGISTRATION SYSTEM");
            System.out.println("==================================================");
            System.out.println("\nPlease select a task:");
            System.out.println("1. Task 1 - Concurrent List");
            System.out.println("2. Task 2 - Concurrent Set");
            System.out.println("3. Task 3 - ConcurrentHashMap");
            System.out.println("4. Task 4 - Concurrent Queue");
            System.out.println("5. Task 5 - Parallel Stream Analysis");
            System.out.println("0. Exit");
            System.out.print("\nEnter your choice: ");

            while (!scan.hasNextInt()) {
                System.out.print("Invalid input. Please enter a number: ");
                scan.nextLine();
            }
            choice = scan.nextInt();
            scan.nextLine(); // Clear the newline after the menu choice.

            switch (choice) {
                case 1:
                    individualAssignment.Task1.run(scan);
                    break;
                case 2:
                    individualAssignment.Task2.run(scan);
                    break;
                case 3:
                    individualAssignment.Task3.run(scan);
                    break;
                case 4:
                    individualAssignment.Task4.run(scan);
                    break;
                case 5:
                    individualAssignment.Task5.run(scan);
                    break;
                case 0:
                    System.out.println("\nThank you for using the system!");
                    break;
                default:
                    System.out.println("\nInvalid choice. Please try again.");
            }
        } while (choice != 0);

        scan.close();
    }
}
