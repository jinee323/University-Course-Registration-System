package individualAssignment;

import java.util.Scanner;
import java.util.concurrent.CopyOnWriteArraySet;

public class Task2 {

    public static void run(Scanner scan) {

        CopyOnWriteArraySet<String> courseCodes =
                new CopyOnWriteArraySet<>();

        courseCodes.add("STIWK2124");
        courseCodes.add("STIWK3014");
        courseCodes.add("STIDK3013");
        courseCodes.add("STIQK2113");
        courseCodes.add("STIDK2114");

        System.out.println("\n========== COURSE CODE SET ==========");

        for (String code : courseCodes) {
            System.out.println(code);
        }

        System.out.println("\nTotal Unique Courses: " + courseCodes.size());

        System.out.print("\nEnter a course code to add: ");

        String newCode = scan.nextLine().trim().toUpperCase();

        if (newCode.isEmpty()) {
            System.out.println("Course code cannot be empty.");
        } else if (courseCodes.add(newCode)) {
            System.out.println("Course code added successfully.");
        } else {
            System.out.println("Duplicate course code. Cannot add again.");
        }

        System.out.print("\nEnter course code to search: ");

        String searchCode = scan.nextLine().trim().toUpperCase();

        if (courseCodes.contains(searchCode)) {
            System.out.println(searchCode + " exists in the set.");
        } else {
            System.out.println(searchCode + " does not exist in the set.");
        }

        System.out.print("\nEnter course code to remove: ");

        String removeCode = scan.nextLine().trim().toUpperCase();

        if (courseCodes.remove(removeCode)) {
            System.out.println(removeCode + " removed successfully.");
        } else {
            System.out.println(removeCode + " was not found.");
        }

        System.out.println("\n========== FINAL COURSE CODE SET ==========");

        for (String code : courseCodes) {
            System.out.println(code);
        }

        System.out.println("\nTotal Unique Courses: " + courseCodes.size());

        System.out.println("\n========== END OF TASK 2 ==========");

        System.out.print("\nPress Enter to return to individualAssignment.Main Menu...");
        scan.nextLine();
    }
}
