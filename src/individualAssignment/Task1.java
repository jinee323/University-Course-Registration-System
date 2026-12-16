package individualAssignment;

import java.util.Scanner;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;

public class Task1 {

    public static void run(Scanner scan) {

        // Create concurrent list
        CopyOnWriteArrayList<String> registrations =
                new CopyOnWriteArrayList<>();

        CopyOnWriteArrayList<String> registeredCourseCodes =
                new CopyOnWriteArrayList<>();

        Random random = new Random();

        // Available courses
        String[][] courses = {
                {"STIWK2124", "Web Engineering"},
                {"STIWK3014", "Real-Time Programming"},
                {"STIDK3013", "Research Method in IT"},
                {"STIQK2113", "Discrete Structure"},
                {"STIDK2114", "IT Project Management"}
        };

        // Generate 60 registration records
        for (int i = 0; i < 60; i++) {

            String matricNo = String.valueOf(
                    304450 + random.nextInt(3885)
            );

            int courseIndex = i % courses.length;

            String courseCode = courses[courseIndex][0];
            String courseName = courses[courseIndex][1];

            String record = matricNo + " | "
                    + courseCode + " | " + courseName;

            registrations.add(record);
            registeredCourseCodes.add(courseCode);
        }

        // Display all records
        System.out.println("\n========== COURSE REGISTRATION RECORDS ==========");

        int number = 1;

        for (String record : registrations) {

            System.out.println(number++ + ". " + record);
        }

        // Display total records
        System.out.println("\nTotal Registration Records: "
                + registrations.size());

        // Search course
        System.out.println("\n========== COURSE SEARCH ==========");

        for (int i = 0; i < courses.length; i++) {
            System.out.println((i + 1) + ". "
                    + courses[i][0] + " - " + courses[i][1]);
        }

        System.out.print("\nEnter course choice (1-5): ");

        while (!scan.hasNextInt()) {
            System.out.print("Invalid input. Enter a number (1-5): ");
            scan.nextLine();
        }

        int choice = scan.nextInt();
        scan.nextLine();

        if (choice >= 1 && choice <= 5) {

            String searchCourse = courses[choice - 1][0];

            if (registeredCourseCodes.contains(searchCourse)) {

                System.out.println("\nRegistered Students:");

                int count = 0;

                for (String record : registrations) {

                    String[] details = record.split(" \\| ");

                    if (details[1].equals(searchCourse)) {

                        System.out.println(details[0]);
                        count++;
                    }
                }

                System.out.println("Total Students Registered: " + count);

            } else {
                System.out.println("Course not found.");
            }

        } else {
            System.out.println("Invalid course choice.");
        }

        // Retrieve record at index 10
        System.out.println("\n========== RECORD AT INDEX 10 ==========");

        System.out.println(registrations.get(10));

        System.out.println("\n========== END OF TASK 1 ==========");

        System.out.print("\nPress Enter to return to individualAssignment.Main Menu...");
        scan.nextLine();
    }
}
