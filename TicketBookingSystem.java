import java.util.concurrent.locks.ReentrantLock;

public class TicketBookingSystem {

    private int tickets = 20;
    private final ReentrantLock lock = new ReentrantLock();

    public void bookTicket(String user) {

        lock.lock();

        try {
            if (tickets > 0) {
                int ticketNumber = 21 - tickets;
                tickets--;

                System.out.println(user +
                        " booked IPL Ticket-" + ticketNumber +
                        " | Tickets Left: " + tickets);
            } else {
                System.out.println(user + " - Booking Failed (Sold Out)");
            }
        } finally {
            lock.unlock();
        }
    }

    public int getRemainingTickets() {
        return tickets;
    }
}