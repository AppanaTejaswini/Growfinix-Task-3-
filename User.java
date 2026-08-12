public class User implements Runnable {

    private final String name;
    private final TicketBookingSystem bookingSystem;

    public User(String name, TicketBookingSystem bookingSystem) {
        this.name = name;
        this.bookingSystem = bookingSystem;
    }

    @Override
    public void run() {
        bookingSystem.bookTicket(name);
    }
}