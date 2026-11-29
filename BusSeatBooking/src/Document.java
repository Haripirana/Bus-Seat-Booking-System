import java.time.LocalDate;

abstract class Document {
    public abstract void printReceipt();
}

class Booking extends Document {
    private String bookingId;
    private Customer customer;
    private Bus bus;
    private Seat seat;
    private LocalDate bookingDate;
    private double amountPaid;

    public Booking(String bookingId, Customer customer, Bus bus, Seat seat, LocalDate bookingDate, double amountPaid) {
        this.bookingId = bookingId;
        this.customer = customer;
        this.bus = bus;
        this.seat = seat;
        this.bookingDate = bookingDate;
        this.amountPaid = amountPaid;
    }

    // abstract print method override by Booking subclass
    @Override
    public void printReceipt() {
        System.out.println("\n==========================================");
        System.out.println("          DIGITAL BOOKING RECEIPT         ");
        System.out.println("==========================================");
        System.out.println("Booking ID   : " + bookingId);
        System.out.println("Travel Date  : " + bookingDate);
        System.out.println("Passenger    : " + customer.getName() + " (" + customer.getGen() + ", Age: " + customer.getAge() + ")");
        System.out.println("Contact No   : " + customer.getCon_num());
        System.out.println("Bus Number   : " + bus.getBusNum());
        System.out.println("Route        : " + bus.getRoute().getRouteDetails());
        System.out.println("Seat Number  : " + seat.getSeatNum());
        System.out.printf("Total Paid   : Rs. %.2f\n", amountPaid);
        System.out.println("==========================================\n");
    }


    public String getBookingId() { return bookingId; }
    public Bus getBus() { return bus; }
    public Seat getSeat() { return seat; }
}
