import java.util.Scanner;
import java.time.LocalDate;

public class BusSeatBooking {
    private static BookingManager systemController = new BookingManager();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("    WELCOME TO BUS SEAT BOOKING SYSTEM    ");
        System.out.printf("         FOR TODAY - %tF                  ", systemController.getTodayDate());
        System.out.println("\n==========================================");

        int choice = 0;
        while (choice != 5) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Route Search & Seat Inspection");
            System.out.println("2. Reservation & Ticket Generation");
            System.out.println("3. Ticket Cancellation");
            System.out.println("4. Current Data");
            System.out.println("5. Exit \"Warning: All the updated Data will be Cleared when you select this\"");
            System.out.print("\nEnter your choice from above: ");

            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine();
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    handleRouteSearchAndSeatInspection();
                    break;
                case 2:
                    handleReservation();
                    break;
                case 3:
                    handleCancellation();
                    break;
                case 4:
                    printcount();
                    break;
                case 5:
                    System.out.println("\n\"Warning: All the updated Data will be Cleared till from here\"");
                    System.out.print("Are you sure?(e.g.yes/no): ");
                    String confirm = scanner.nextLine();
                    if (confirm.equalsIgnoreCase("yes")) {
                        System.out.println("Thank you for using the Bus Seat Booking System.\nAll the updated data are cleared\nGoodbye!!!!!!!");
                    }else {
                        choice = 0;
                    }
                    break;
                default:
                    System.out.println("Invalid option. Please choose between 1 and 5.");
            }
        }
        scanner.close();
    }


    // Flow 1: Route Search & Seat Inspection
    private static void handleRouteSearchAndSeatInspection() {
        System.out.printf("\n--- Available Routes Today %tF ---", systemController.getTodayDate());
        Bus[] allBuses = systemController.getAllBuses(); //<- 4 bus object
        for (int i = 0; i < allBuses.length; i++) {
            Bus b = allBuses[i]; //one by one object save
            System.out.println("Bus: " + b.getBusNum() + " | " + b.getRoute().getRouteDetails() + " | Available Seats: " + b.getAvSeats());
        }                                           //R01 -> [R01]      Jaffna -> Colombo     | Dep: 08:00 PM | Arr: 04:00 AM | Fare: Rs. 2800.00

        System.out.print("\nEnter Source City (e.g. Colombo): ");
        String source = scanner.nextLine();
        System.out.print("Enter Destination City (e.g. Jaffna): ");
        String dest = scanner.nextLine();

        Bus[] results = systemController.searchBuses(source, dest);//results[0] results[1]
        if (results.length == 0) {
            System.out.println("No buses found.");
            return;
        }

        for (Bus b : results) {
            System.out.println("Bus Number: " + b.getBusNum() + " | Available Seats: " + b.getAvSeats() + "/" + b.getTotalSeats());
        }

        System.out.print("Enter Bus Number to inspect seat layout: ");
        String busNum = scanner.nextLine();
        Bus selectedBus = systemController.getBusByNumber(busNum); //object NG-5171

        if (selectedBus != null) {
            selectedBus.displaySeatLayout();
        } else {
            System.out.println("Bus not found.");
        }
    }

    // Flow 2: Reservation & Ticket Generation
    private static void handleReservation() {
        System.out.print("Enter Bus Number to book: ");
        String busNum = scanner.nextLine();
        Bus selectedBus = systemController.getBusByNumber(busNum);

        if (selectedBus == null) {
            System.out.println("Error: Invalid Bus Number.");
            return;
        }

        selectedBus.displaySeatLayout();

        System.out.print("Select an available Seat Number (e.g. S01): ");
        String seatNum = scanner.nextLine();

        System.out.print("Enter Passenger Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Passenger Age: ");
        int age = scanner.hasNextInt() ? scanner.nextInt() : 18;
        scanner.nextLine();

        System.out.print("Enter Passenger Gender (Male/Female): ");
        String gen = scanner.nextLine();

        System.out.print("Enter 10-digit Contact Number: ");
        String conNum = scanner.nextLine();

        //System.out.print("Enter Travel Date (YYYY-MM-DD): ");
        LocalDate date = systemController.getTodayDate();

        double fare = selectedBus.getRoute().calculateTotalPrice(1);
        System.out.printf("Ticket Fare is Rs. %.2f. Confirm payment? (yes/no): ", fare);
        String confirm = scanner.nextLine();

        if (confirm.equalsIgnoreCase("yes")) {
            Booking booking = systemController.reserveSeat(selectedBus, seatNum, name, age, gen, conNum, date);
            // create a object called booking by returned Booking object from reserveSeat
            if (booking != null) {
                System.out.println("\nPayment Successful! Reservation Confirmed.");

                // method call via abstract class reference type
                Document doc = booking; // runtime polymorphism reference type object
                doc.printReceipt();
            }
        } else {
            System.out.println("Booking is not Successful! ");
        }
    }

    // Flow 3: Ticket Cancellation
    private static void handleCancellation() {
        System.out.print("Enter your Booking ID to cancel (e.g., BKG-1001): ");
        String bookingId = scanner.nextLine();
        systemController.cancelBooking(bookingId);
    }

    // Flow 4: Print current data
    private static void printcount() {
        System.out.println("Current bus count: " + systemController.getBusCount() + "\tCurrent booking count: " + systemController.getBookingCount());
    }
}

class BookingManager {
    private Bus[] busList; //Bus array
    private int busCount;
    private Booking[] bookingList; //Booking array
    private int bookingCount;

    private int bookingCounter = 1001;
    private int customerCounter = 501; // CUS-501 CUS-502

    public BookingManager() {
        this.busList = new Bus[20]; //array thats hold 20 empty objects privately
        this.busCount = 0;
        this.bookingList = new Booking[500]; //array thats hold 500 empty objects privately
        this.bookingCount = 0;
        seedSampleData();//access a private method inside this class to load data
    }

    private void seedSampleData() {
        BusRoute r1 = new BusRoute("R01", "Jaffna", "Colombo", "08:00 PM", "04:00 AM", 2800.00);
        BusRoute r2 = new BusRoute("R02", "Colombo", "Jaffna", "09:30 AM", "05:00 AM", 2800.00);
        BusRoute r3 = new BusRoute("R03", "Jaffna", "Batticaloa", "08:00 PM", "04:30 AM", 3300.00);
        BusRoute r4 = new BusRoute("R03", "Batticaloa", "Jaffna", "08:00 PM", "05:00 AM", 3300.00);

        addBus(new Bus("NG-5171", r1, 53)); //access a private method inside this class
        addBus(new Bus("NG-1616", r2, 53));
        addBus(new Bus("ND-9818", r3, 33));
        addBus(new Bus("ND-5446", r4, 33));
    }//only use with in this class

    private void addBus(Bus bus) {
        if (busCount < busList.length) {
            busList[busCount++] = bus;
        }
    }//only use with in this class

    public Bus[] searchBuses(String source, String destination) {
        int matchCount = 0;
        for (int i = 0; i < busCount; i++) {
            if (busList[i].getRoute().getSource().equalsIgnoreCase(source.trim()) &&
                    busList[i].getRoute().getDestination().equalsIgnoreCase(destination.trim())) {
                matchCount++;
            }
        }

        Bus[] matched = new Bus[matchCount]; //object array
        int index = 0;
        for (int i = 0; i < busCount; i++) {
            if (busList[i].getRoute().getSource().equalsIgnoreCase(source.trim()) &&
                    busList[i].getRoute().getDestination().equalsIgnoreCase(destination.trim())) {
                matched[index++] = busList[i];
            }
        }
        return matched; //return type Bus object matched[0-19]
    }//can be access by other classes

    public Bus getBusByNumber(String busNum) {
        for (int i = 0; i < busCount; i++) {
            if (busList[i].getBusNum().equalsIgnoreCase(busNum.trim())) {
                return busList[i];
            }
        }
        return null;
    }

    public Booking reserveSeat(Bus bus, String seatNum, String name, int age, String gen, String conNum, LocalDate date) {
        if (bookingCount >= bookingList.length) {
            System.out.println("Error: System booking storage is full");
            return null;
        }

        if (!(conNum.matches("07[01567]\\d{7}"))) {
            System.out.println("Error: Entered Contact No is in valid");
            return null;
            //check phone number is in 10 digit by "\\d{10}" or we can use "07\\d{8}" or "\\+947[01567]\\d{7}" also
        }

        Seat seat = bus.getSeatByNumber(seatNum);
        if (seat == null || seat.isBooked()) {
            System.out.println("Error: Seat is invalid or reserved");
            return null;
        }


        String cusId = "CUS-" + (customerCounter++); //now CUS-501 next will CUS-502
        Customer customer = new Customer(cusId, name, age, gen, conNum);

        double totalFare = bus.getRoute().calculateTotalPrice(1);
        seat.reserveSeat(customer.getGen());
        bus.updateAvailableSeats(-1);

        String bookingId = "BKG-" + (bookingCounter++); //now BKG-1001 next will BKG-1002
        Booking newBooking = new Booking(bookingId, customer, bus, seat, date, totalFare);
        bookingList[bookingCount++] = newBooking; //starts from bookingList[0]

        return newBooking; //return type Booking object booking = newBooking
    }

    public boolean cancelBooking(String bookingId) {
        int targetIndex = -1;
        for (int i = 0; i < bookingCount; i++) {
            if (bookingList[i].getBookingId().equalsIgnoreCase(bookingId.trim())) {
                targetIndex = i;
                break;
            }
        }

        if (targetIndex != -1) {
            Booking target = bookingList[targetIndex];
            target.getSeat().releaseSeat();
            target.getBus().updateAvailableSeats(1);

            for (int i = targetIndex; i < bookingCount - 1; i++) {
                bookingList[i] = bookingList[i + 1];
            }
            bookingList[--bookingCount] = null;

            System.out.println("Success: Booking " + bookingId + " cancelled.");
            return true;
        }
        System.out.println("Error: Booking ID not found.");
        return false;
    }

    public Bus[] getAllBuses() {
        Bus[] activeBuses = new Bus[busCount]; //object array 20 bus null -> 4 object
        System.arraycopy(busList, 0, activeBuses, 0, busCount);
        return activeBuses;
    }

    public int getBusCount(){
        return this.busCount;
    }

    public int getBookingCount(){
        return this.bookingCount;
    }

    public LocalDate getTodayDate() {
        return LocalDate.now();
    }

}

