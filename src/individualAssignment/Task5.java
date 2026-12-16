package individualAssignment;

import java.util.Map;
import java.util.Scanner;

public class Task5 {

    public static void run(Scanner scan) {

        Map<String, String> registrations = Task3.getRegistrations();

        String[][] courses = {
                {"STIWK2124", "Web Engineering"},
                {"STIWK3014", "Real-Time Programming"},
                {"STIDK3013", "Research Method in IT"},
                {"STIQK2113", "Discrete Structure"},
                {"STIDK2114", "IT Project Management"}
        };

        System.out.println("\n========== TASK 5: PARALLEL STREAM ANALYSIS ==========");

        if (registrations.isEmpty()) {

            System.out.println("No registration records found. Please run Task 3 first.");

        } else {

            System.out.println("Total Registration Records: "
                    + registrations.size());

            // Count students registered for each course
            System.out.println("\n========== STUDENT COUNT BY COURSE ==========");

            long maxCount = 0;
            String popularCourse = "";
            String popularCourseName = "";

            for (String[] course : courses) {

                String courseCode = course[0];

                long count = registrations.values()
                        .parallelStream()
                        .filter(record -> record.endsWith(courseCode))
                        .count();

                System.out.println(courseCode + " - "
                        + course[1] + ": " + count + " registrations");

                if (count > maxCount) {

                    maxCount = count;
                    popularCourse = courseCode;
                    popularCourseName = course[1];
                }
            }

            System.out.println("\n========== MOST POPULAR COURSE ==========");

            if (maxCount > 0) {

                System.out.println("Course Code: " + popularCourse);
                System.out.println("Course Name: " + popularCourseName);
                System.out.println("Total Registrations: " + maxCount);

            } else {

                System.out.println("No course registrations found.");
            }

            long totalCount = registrations.values()
                    .parallelStream()
                    .filter(record -> {
                        for (String[] course : courses) {
                            if (record.endsWith(course[0])) {
                                return true;
                            }
                        }
                        return false;
                    })
                    .count();

            System.out.println("\nTotal Valid Registrations: " + totalCount);

            System.out.println("\n========== PARALLEL STREAM THREAD NAMES ==========");

            registrations.entrySet()
                    .parallelStream()
                    .forEach(entry -> {

                        System.out.println(
                                "Thread: " + Thread.currentThread().getName()
                                        + " | Registration: " + entry.getKey()
                                        + " | Details: " + entry.getValue()
                        );
                    });
        }

        System.out.println("\n========== END OF TASK 5 ==========");

        System.out.print("\nPress Enter to return to individualAssignment.Main Menu...");
        scan.nextLine();
    }
}
