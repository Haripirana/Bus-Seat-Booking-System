class Seat {
    private String seatNum;
    private boolean isBooked;
    private String occupantGender;

    public Seat(String seatNum) {
        this.seatNum = seatNum;
        this.isBooked = false;
        this.occupantGender = "None";
    }

    public void reserveSeat(String gender) {
        this.isBooked = true;
        this.occupantGender = gender;
    }

    public void releaseSeat() {
        this.isBooked = false;
        this.occupantGender = "None";
    }

    public boolean isBooked() { return isBooked; }
    public String getSeatNum() { return seatNum; }
    public String getOccupantGender() { return occupantGender; }
}