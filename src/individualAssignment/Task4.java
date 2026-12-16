package individualAssignment;

import java.util.Scanner;
import java.util.concurrent.ConcurrentLinkedQueue;

public class Task4 {

    public static void run(Scanner scan) {

        ConcurrentLinkedQueue<String> registrationQueue =
                new ConcurrentLinkedQueue<>();

        registrationQueue.offer("304567 | STIWK2124 | Web Engineering");
        registrationQueue.offer("304823 | STIWK3014 | Real-Time Programming");
        registrationQueue.offer("305102 | STIDK3013 | Research Method in IT");
        registrationQueue.offer("305678 | STIQK2113 | Discrete Structure");
        registrationQueue.offer("306215 | STIDK2114 | IT Project Management");

        // Display all waiting requests
        System.out.println("\n========== WAITING REGISTRATION QUEUE ==========");

        for (String request : registrationQueue) {
            System.out.println(request);
        }

        System.out.println("Total Waiting Requests: "
                + registrationQueue.size());

        // Display first request without removing it
        System.out.println("\n========== FIRST WAITING REQUEST ==========");

        System.out.println("First Request: " + registrationQueue.peek());

        // Process requests in FIFO order
        System.out.println("\n========== PROCESS REGISTRATION REQUESTS ==========");

        int count = 0;
        String nextRequest;

        while ((nextRequest = registrationQueue.poll()) != null) {

            System.out.println("Processed: " + nextRequest);
            count++;
        }

        System.out.println("Total Processed Requests: " + count);

        // Check final queue status
        System.out.println("\n========== FINAL QUEUE STATUS ==========");

        if (registrationQueue.isEmpty()) {
            System.out.println("The registration queue is empty.");
        } else {
            System.out.println("Waiting Requests: "
                    + registrationQueue.size());
        }

        System.out.println("\n========== END OF TASK 4 ==========");

        System.out.print("\nPress Enter to return to individualAssignment.Main Menu...");
        scan.nextLine();
    }
}
