class Bus {
    private String busNum;
    private BusRoute route;
    private int totalSeats;
    private int avSeats;
    private Seat[] seats;

    public Bus(String busNum, BusRoute route, int totalSeats) {
        this.busNum = busNum;
        this.route = route;
        this.totalSeats = Math.max(totalSeats, 9); //atleast 9 seats will be created
        this.avSeats = this.totalSeats;
        this.seats = new Seat[this.totalSeats];
        generateSeats();
    }

    public void updateAvailableSeats(int change) {
        this.avSeats += change;
    }

    public Seat getSeatByNumber(String seatNum) {
        for (Seat s : seats) {
            if (s.getSeatNum().equalsIgnoreCase(seatNum.trim())) {
                return s;
            }
        }
        return null;
    }

    //generate one seat cell by method called only within this class
    private void generateSeats() {
        for (int i = 0; i < totalSeats; i++) {
            seats[i] = new Seat(String.format("S%02d", i + 1));
        }
    }

    private String formatSeatCell(Seat s) {
        if (s.isBooked()) {
            char g = s.getOccupantGender().charAt(0); //char at 0 means always M / F / U
            return String.format("[%s:X(%c)]", s.getSeatNum(), g);
        } else {
            return String.format("[%s:Open]", s.getSeatNum());
        }
    }

    public void displaySeatLayout() {
        System.out.println("\n========================================================");
        System.out.println("          BUS SEAT LAYOUT - BUS: " + busNum);
        System.out.println("========================================================");
        System.out.println(" [ FRONT DOOR ]                       [   DRIVER   ]");
        System.out.println("--------------------------------------------------------");

        int regularSeatCount = totalSeats - 5; //preserving 5 seats for back side ,total seat 53
        int index = 0;

        while (index < regularSeatCount) {
            String left1 = (index < regularSeatCount) ? formatSeatCell(seats[index++]) : "          ";
            String left2 = (index < regularSeatCount) ? formatSeatCell(seats[index++]) : "          ";
            String right1 = (index < regularSeatCount) ? formatSeatCell(seats[index++]) : "          ";
            String right2 = (index < regularSeatCount) ? formatSeatCell(seats[index++]) : "          ";
            //if regularSeat exist that will be printed with format or if not leave spaces on there

            System.out.printf(" %-10s %-10s  ||||||||  %-10s %-10s\n", left1, left2, right1, right2);
            //print one row of regular seats with formated spacing
        }

        //here i creating 5 rear seats with formation and spacing this will generate for every buses
        System.out.println("--------------------------------------------------------");
        for (int i = regularSeatCount; i < totalSeats; i++) { //48-53 (5)
            System.out.printf(" %-10s", formatSeatCell(seats[i]));
        }
        System.out.println("\n                    [ REAR BENCH ]                     ");
        System.out.println("========================================================");
    }

    public String getBusNum() { return this.busNum; }
    public BusRoute getRoute() { return route; }
    public int getTotalSeats() { return totalSeats; }
    public int getAvSeats() { return avSeats; }
}