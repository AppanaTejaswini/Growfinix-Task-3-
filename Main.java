import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {

    public static void main(String[] args) {

        System.out.println("===== IPL TICKET RUSH =====");

        TicketBookingSystem system = new TicketBookingSystem();

        ExecutorService users = Executors.newFixedThreadPool(5);

        for (int i = 1; i <= 30; i++) {
            users.submit(new User("Fan-" + i, system));
        }

        users.shutdown();

        while (!users.isTerminated()) {
            // Wait for all users to finish
        }

        System.out.println("\n===== BOOKING SUMMARY =====");
        System.out.println("Tickets Remaining: "
                + system.getRemainingTickets());

        System.out.println("Booking Process Completed!");
    }
}