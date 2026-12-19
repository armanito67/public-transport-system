public class Commuter {
    private int commuterId;
    private String fullName;
    private String travelCardNumber;
    private double balance;

    public Commuter(int commuterId, String fullName, String travelCardNumber, double balance) {
        this.commuterId = commuterId;
        this.fullName = fullName;
        this.travelCardNumber = travelCardNumber;
        setBalance(balance);
    }

    public int getCommuterId() {
        return commuterId;
    }

    public void setCommuterId(int commuterId) {
        this.commuterId = commuterId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getTravelCardNumber() {
        return travelCardNumber;
    }

    public void setTravelCardNumber(String travelCardNumber) {
        this.travelCardNumber = travelCardNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance < 0) {
            System.out.println("Balance cannot be negative. Value was not changed.");
            return;
        }
        this.balance = balance;
    }

    public void addBalance(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(amount + " KZT added to " + fullName + "'s card.");
        } else {
            System.out.println("The amount must be greater than zero.");
        }
    }

    public void displayInfo() {
        System.out.println("Commuter ID: " + commuterId
                + ", Name: " + fullName
                + ", Travel card: " + travelCardNumber
                + ", Balance: " + balance + " KZT");
    }

    public void compareBalance(Commuter otherCommuter) {
        if (this.balance > otherCommuter.balance) {
            System.out.println(fullName + " has a higher card balance than " + otherCommuter.fullName + ".");
        } else if (this.balance < otherCommuter.balance) {
            System.out.println(otherCommuter.fullName + " has a higher card balance than " + fullName + ".");
        } else {
            System.out.println("Both commuters have the same card balance.");
        }
    }
}
