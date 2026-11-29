class BusRoute {
    private String routeId;
    private String source;
    private String destination;
    private String depTime;
    private String arrTime;
    private double baseFare;

    public BusRoute(String routeId, String source, String destination, String depTime, String arrTime, double baseFare) {
        this.routeId = routeId;
        this.source = source;
        this.destination = destination;
        this.depTime = depTime;
        this.arrTime = arrTime;
        this.baseFare = baseFare;
    }

    public double calculateTotalPrice(int seatCount) {
        return baseFare * seatCount;
    }

    public String getRouteDetails() {
        return String.format("[%s] %11s -> %-11s | Dep: %s | Arr: %s | Fare: Rs. %.2f",
                routeId, source, destination, depTime, arrTime, baseFare); // R01 ,
    }

    public String getRouteId() { return routeId; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
}