public class Bus {
    private int busId;
    private String routeNumber;
    private int capacity;
    private String driverName;

    public Bus(int busId, String routeNumber, int capacity, String driverName) {
        this.busId = busId;
        this.routeNumber = routeNumber;
        setCapacity(capacity);
        this.driverName = driverName;
    }

    public int getBusId() {
        return busId;
    }

    public void setBusId(int busId) {
        this.busId = busId;
    }

    public String getRouteNumber() {
        return routeNumber;
    }

    public void setRouteNumber(String routeNumber) {
        this.routeNumber = routeNumber;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        if (capacity <= 0) {
            System.out.println("Capacity must be greater than zero. Value was not changed.");
            return;
        }
        this.capacity = capacity;
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    public void displayInfo() {
        System.out.println("Bus ID: " + busId
                + ", Route: " + routeNumber
                + ", Capacity: " + capacity
                + ", Driver: " + driverName);
    }

    public void compareCapacity(Bus otherBus) {
        if (this.capacity > otherBus.capacity) {
            System.out.println("Bus " + this.busId + " has more seats than Bus " + otherBus.busId + ".");
        } else if (this.capacity < otherBus.capacity) {
            System.out.println("Bus " + otherBus.busId + " has more seats than Bus " + this.busId + ".");
        } else {
            System.out.println("Both buses have the same capacity.");
        }
    }
}
