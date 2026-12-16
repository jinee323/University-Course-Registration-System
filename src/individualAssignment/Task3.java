package individualAssignment;

import java.util.Scanner;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public class Task3 {

    private static final ConcurrentHashMap<String, String> registrations =
            new ConcurrentHashMap<>();

    public static void run(Scanner scan) {

        if (registrations.isEmpty()) {

            Random random = new Random();

            String[] courses = {
                    "STIWK2124",
                    "STIWK3014",
                    "STIDK3013",
                    "STIQK2113",
                    "STIDK2114"
            };

            for (int i = 0; i < 60; i++) {

                String matricNo = String.valueOf(
                        304450 + random.nextInt(3885)
                );

                String courseCode = courses[i % courses.length];

                // Use unique registration ID as map key
                String registrationID = "REG" + (i + 1);

                registrations.put(registrationID,
                        matricNo + " | " + courseCode);
            }
        }

        System.out.println("\n========== STUDENT REGISTRATIONS ==========");

        for (Map.Entry<String, String> entry : registrations.entrySet()) {

            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        System.out.println("\nTotal Registration Records: "
                + registrations.size());

        // Retrieve registration
        System.out.print("\nEnter Registration ID to search (e.g. REG1): ");

        String searchID = scan.nextLine().trim().toUpperCase();

        if (registrations.containsKey(searchID)) {

            System.out.println("Registration Found: "
                    + registrations.get(searchID));

        } else {
            System.out.println("Registration ID not found.");
        }

        // Update registration
        System.out.print("\nEnter Registration ID to update: ");

        String updateID = scan.nextLine().trim().toUpperCase();

        if (registrations.containsKey(updateID)) {

            System.out.print("Enter new matric number: ");
            String newMatric = scan.nextLine().trim();

            System.out.print("Enter new course code: ");
            String newCourse = scan.nextLine().trim().toUpperCase();

            if (newMatric.matches("\\d{6}")
                    && newCourse.matches("STI[A-Z]{1,2}\\d{4}")) {

                String oldRecord = registrations.get(updateID);

                String newRecord = newMatric + " | " + newCourse;

                registrations.replace(updateID, oldRecord, newRecord);

                System.out.println("Registration updated successfully.");

            } else {
                System.out.println("Invalid matric number or course code.");
            }

        } else {
            System.out.println("Registration ID not found.");
        }

        System.out.print("\nEnter Registration ID to check: ");

        String checkID = scan.nextLine().trim().toUpperCase();

        System.out.println("Registration exists: "
                + registrations.containsKey(checkID));

        System.out.print("\nEnter Registration ID to remove: ");

        String removeID = scan.nextLine().trim().toUpperCase();

        if (registrations.remove(removeID) != null) {
            System.out.println("Registration removed successfully.");
        } else {
            System.out.println("Registration ID not found.");
        }

        System.out.println("\n========== FINAL REGISTRATIONS ==========");

        for (Map.Entry<String, String> entry : registrations.entrySet()) {

            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        System.out.println("\nTotal Registration Records: "
                + registrations.size());

        System.out.println("\n========== END OF TASK 3 ==========");

        System.out.print("\nPress Enter to return to individualAssignment.Main Menu...");
        scan.nextLine();
    }

    public static Map<String, String> getRegistrations() {
        return registrations;
    }
}
