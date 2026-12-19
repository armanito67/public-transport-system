public class TransportService {
    private int serviceId;
    private String serviceName;
    private String operatingHours;
    private double ticketPrice;

    public TransportService(int serviceId, String serviceName, String operatingHours, double ticketPrice) {
        this.serviceId = serviceId;
        this.serviceName = serviceName;
        this.operatingHours = operatingHours;
        setTicketPrice(ticketPrice);
    }

    public int getServiceId() {
        return serviceId;
    }

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getOperatingHours() {
        return operatingHours;
    }

    public void setOperatingHours(String operatingHours) {
        this.operatingHours = operatingHours;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(double ticketPrice) {
        if (ticketPrice < 0) {
            System.out.println("Ticket price cannot be negative. Value was not changed.");
            return;
        }
        this.ticketPrice = ticketPrice;
    }

    public void displayInfo() {
        System.out.println("Service ID: " + serviceId
                + ", Service: " + serviceName
                + ", Operating hours: " + operatingHours
                + ", Ticket price: " + ticketPrice + " KZT");
    }

    public void compareTicketPrice(TransportService otherService) {
        if (this.ticketPrice < otherService.ticketPrice) {
            System.out.println(serviceName + " has a lower ticket price than " + otherService.serviceName + ".");
        } else if (this.ticketPrice > otherService.ticketPrice) {
            System.out.println(otherService.serviceName + " has a lower ticket price than " + serviceName + ".");
        } else {
            System.out.println("Both services have the same ticket price.");
        }
    }
}
